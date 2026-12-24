#!/usr/bin/env bash
# Builds the FFmpeg 6.0 static libraries used by the Rust libffmpegJNI.so.
#
# The configuration mirrors the upstream AndroidX Media3 FFmpeg build:
#   - static libraries only
#   - only the decoders enabled in the original RvTV APK
#   - swresample enabled, all unneeded components disabled
#   - armv7: -march=armv7-a -mfloat-abi=softfp, --fix-cortex-a8
#   - x86/x86_64: assembly disabled
#
# Usage:
#   scripts/build-ffmpeg.sh [abi ...]
#   ABI names: arm64-v8a armeabi-v7a x86 x86_64 (default: all four)
#
# Toolchain selection:
#   - If ANDROID_NDK_HOME (or ANDROID_NDK_ROOT) is set, the NDK LLVM
#     toolchain is used.
#   - Otherwise the script looks for clang + Termux ndk-multilib and creates
#     small target wrapper scripts. This is how the libraries in the repository
#     were produced on-device.
#
# Environment overrides:
#   FFMPEG_TARBALL   path to ffmpeg-6.0.tar.xz (downloaded if missing)
#   FFMPEG_WORKDIR   build scratch directory (default: native/.cache/ffmpeg)
#   FFMPEG_OUTDIR    output root (default: native/ffmpeg-libs)
#   ANDROID_API      target API level (default: 24, matching minSdk)
#   JOBS             parallel make jobs

set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
FFMPEG_VERSION="6.0"
FFMPEG_URL="https://ffmpeg.org/releases/ffmpeg-${FFMPEG_VERSION}.tar.xz"
ANDROID_API="${ANDROID_API:-24}"
WORKDIR="${FFMPEG_WORKDIR:-${ROOT}/native/.cache/ffmpeg}"
OUTDIR="${FFMPEG_OUTDIR:-${ROOT}/native/ffmpeg-libs}"
TARBALL="${FFMPEG_TARBALL:-${WORKDIR}/ffmpeg-${FFMPEG_VERSION}.tar.xz}"
JOBS="${JOBS:-$(nproc 2>/dev/null || echo 4)}"
ENABLED_DECODERS="aac,mp3,ac3,eac3,dca,truehd,mlp,flac,alac,pcm_mulaw,pcm_alaw"

if [ "$#" -gt 0 ]; then
    ABIS=("$@")
else
    ABIS=(arm64-v8a armeabi-v7a x86 x86_64)
fi

for abi in "${ABIS[@]}"; do
    case "$abi" in
        arm64-v8a|armeabi-v7a|x86|x86_64) ;;
        *) echo "error: unknown ABI '$abi'" >&2; exit 2 ;;
    esac
done

mkdir -p "$WORKDIR" "$OUTDIR"

if [ ! -f "$TARBALL" ]; then
    echo "Downloading FFmpeg ${FFMPEG_VERSION}..."
    if command -v curl >/dev/null 2>&1; then
        curl -fL --retry 3 -o "$TARBALL.part" "$FFMPEG_URL"
    elif command -v wget >/dev/null 2>&1; then
        wget -O "$TARBALL.part" "$FFMPEG_URL"
    else
        echo "error: neither curl nor wget is available to download FFmpeg" >&2
        exit 1
    fi
    mv "$TARBALL.part" "$TARBALL"
fi

# Locate the LLVM toolchain used for AR/NM/RANLIB/STRIP and clang.
NDK_ROOT="${ANDROID_NDK_HOME:-${ANDROID_NDK_ROOT:-}}"
if [ -n "$NDK_ROOT" ]; then
    HOST_TAG="linux-x86_64"
    case "$(uname -s)-$(uname -m)" in
        Darwin-arm64) HOST_TAG="darwin-arm64" ;;
        Darwin-x86_64) HOST_TAG="darwin-x86_64" ;;
    esac
    TC_BIN="${NDK_ROOT}/toolchains/llvm/prebuilt/${HOST_TAG}/bin"
    if [ ! -d "$TC_BIN" ]; then
        echo "error: NDK LLVM toolchain not found at $TC_BIN" >&2
        exit 1
    fi
    AR_BIN="${TC_BIN}/llvm-ar"
    NM_BIN="${TC_BIN}/llvm-nm"
    RANLIB_BIN="${TC_BIN}/llvm-ranlib"
    STRIP_BIN="${TC_BIN}/llvm-strip"
else
    PREFIX="${PREFIX:-/data/data/com.termux/files/usr}"
    BASE_CLANG="$(command -v clang || true)"
    if [ -z "$BASE_CLANG" ]; then
        echo "error: clang not found; set ANDROID_NDK_HOME or install clang" >&2
        exit 1
    fi
    AR_BIN="$(command -v llvm-ar || echo "${PREFIX}/bin/llvm-ar")"
    NM_BIN="$(command -v llvm-nm || echo "${PREFIX}/bin/llvm-nm")"
    RANLIB_BIN="$(command -v llvm-ranlib || echo "${PREFIX}/bin/llvm-ranlib")"
    STRIP_BIN="$(command -v llvm-strip || echo "${PREFIX}/bin/llvm-strip")"
    for tool in "$AR_BIN" "$NM_BIN" "$RANLIB_BIN" "$STRIP_BIN"; do
        if [ ! -x "$tool" ]; then
            echo "error: required LLVM tool not found: $tool" >&2
            exit 1
        fi
    done
fi

make_wrapper() {
    # Creates a target-pinned clang/clang++ wrapper around the host clang.
    local path="$1" target="$2" extra="${3:-}"
    local bash_bin
    bash_bin="$(command -v bash || echo /bin/bash)"
    {
        echo "#!${bash_bin}"
        printf 'exec %q --target=%q' "$BASE_CLANG" "$target"
        if [ -n "$extra" ]; then
            printf ' %s' "$extra"
        fi
        printf ' "$@"\n'
    } >"$path"
    chmod +x "$path"
}

case "$(uname -s)" in
    Darwin) HOST_TAG="darwin-x86_64" ;;
    *) HOST_TAG="linux-x86_64" ;;
esac

build_abi() {
    local abi="$1"
    local ff_arch ff_cpu clang_target ndk_tuple extra_cflags extra_ldflags extra_opts
    case "$abi" in
        arm64-v8a)
            ff_arch="aarch64"; ff_cpu="armv8-a"
            clang_target="aarch64-linux-android${ANDROID_API}"
            ndk_tuple="aarch64-linux-android"
            extra_cflags=""; extra_ldflags=""; extra_opts=""
            ;;
        armeabi-v7a)
            ff_arch="arm"; ff_cpu="armv7-a"
            clang_target="armv7a-linux-androideabi${ANDROID_API}"
            ndk_tuple="arm-linux-androideabi"
            extra_cflags="-march=armv7-a -mfloat-abi=softfp"
            extra_ldflags="-Wl,--fix-cortex-a8"
            extra_opts=""
            ;;
        x86)
            ff_arch="x86"; ff_cpu="i686"
            clang_target="i686-linux-android${ANDROID_API}"
            ndk_tuple="i686-linux-android"
            extra_cflags=""; extra_ldflags=""; extra_opts="--disable-asm"
            ;;
        x86_64)
            ff_arch="x86_64"; ff_cpu="x86-64"
            clang_target="x86_64-linux-android${ANDROID_API}"
            ndk_tuple="x86_64-linux-android"
            extra_cflags=""; extra_ldflags=""; extra_opts="--disable-asm"
            ;;
    esac

    local cc cxx
    if [ -n "$NDK_ROOT" ]; then
        cc="${TC_BIN}/${clang_target}-clang"
        cxx="${TC_BIN}/${clang_target}-clang++"
        if [ ! -x "$cc" ] || [ ! -x "$cxx" ]; then
            echo "error: NDK compiler wrappers missing for $clang_target in $TC_BIN" >&2
            exit 1
        fi
    else
        local wrapdir="${WORKDIR}/wrappers/${abi}"
        mkdir -p "$wrapdir"
        local ndk_lib="${PREFIX}/opt/ndk-multilib/${ndk_tuple}/lib"
        if [ ! -d "$ndk_lib" ]; then
            echo "error: Termux ndk-multilib libraries not found at $ndk_lib" >&2
            echo "       install the ndk-multilib package or set ANDROID_NDK_HOME" >&2
            exit 1
        fi
        cc="${wrapdir}/${clang_target}-clang"
        cxx="${wrapdir}/${clang_target}-clang++"
        make_wrapper "$cc" "$clang_target" "-L${ndk_lib}"
        make_wrapper "$cxx" "$clang_target" "-L${ndk_lib}"
    fi

    local build_root="${WORKDIR}/build-${abi}"
    local prefix="${OUTDIR}/${abi}"
    rm -rf "$build_root" "$prefix"
    mkdir -p "$build_root" "$prefix"
    tar -xf "$TARBALL" -C "$build_root"
    local src="${build_root}/ffmpeg-${FFMPEG_VERSION}"
    cd "$src"

    local configure_args=(
        "--prefix=${prefix}"
        "--target-os=android"
        "--enable-cross-compile"
        "--arch=${ff_arch}"
        "--cpu=${ff_cpu}"
        "--cc=${cc}"
        "--cxx=${cxx}"
        "--ar=${AR_BIN}"
        "--nm=${NM_BIN}"
        "--ranlib=${RANLIB_BIN}"
        "--strip=${STRIP_BIN}"
        "--enable-static"
        "--disable-shared"
        "--disable-doc"
        "--disable-programs"
        "--disable-everything"
        "--disable-avdevice"
        "--disable-avformat"
        "--disable-swscale"
        "--disable-postproc"
        "--disable-avfilter"
        "--disable-symver"
        "--enable-swresample"
        "--disable-iconv"
        "--disable-zlib"
        "--disable-bzlib"
        "--disable-lzma"
        "--extra-ldexeflags=-pie"
        "--disable-v4l2-m2m"
        "--disable-vulkan"
        "--enable-decoder=${ENABLED_DECODERS}"
    )
    if [ -n "$extra_cflags" ]; then
        configure_args+=("--extra-cflags=${extra_cflags}")
    fi
    if [ -n "$extra_ldflags" ]; then
        configure_args+=("--extra-ldflags=${extra_ldflags}")
    fi
    if [ -n "$extra_opts" ]; then
        configure_args+=("${extra_opts}")
    fi

    echo "=== Building FFmpeg ${FFMPEG_VERSION} static libraries for ${abi} ==="
    ./configure "${configure_args[@]}"
    make -j"$JOBS"
    make install-libs
    echo "=== Done: ${abi} -> ${prefix}/lib ==="
}

for abi in "${ABIS[@]}"; do
    build_abi "$abi"
done

echo "FFmpeg static libraries built in ${OUTDIR}"
