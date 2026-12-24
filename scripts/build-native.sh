#!/usr/bin/env bash
# Builds the Rust replacements for librvtv_secure.so and libffmpegJNI.so and
# copies them into app/src/main/jniLibs/<abi>/.
#
# Usage:
#   scripts/build-native.sh [abi ...]
#   ABI names: arm64-v8a armeabi-v7a x86 x86_64 (default: all four)
#
# Requirements:
#   - Rust toolchain for the target:
#       * arm64-v8a: rustup target add aarch64-linux-android (or Termux rust)
#       * other ABIs: target std installed; on Termux the packaged target std
#         lacks .rmeta files, so the script automatically uses
#         `RUSTC_BOOTSTRAP=1 cargo -Z build-std=std,panic_abort` when a
#         full .rmeta for the target is not available.
#   - Android linker: ANDROID_NDK_HOME/ANDROID_NDK_ROOT, or clang + Termux
#     ndk-multilib. Linker wrappers are generated automatically.
#   - FFmpeg 6.0 static libs in native/ffmpeg-libs/<abi>/lib (build them with
#     scripts/build-ffmpeg.sh) unless FFMPEG_LIB_DIR is set for a single ABI.
#
# Environment overrides:
#   ANDROID_API    target API level (default: 24)
#   JOBS           cargo build parallelism
#   FFMPEG_OUTDIR  default root containing <abi>/lib (default: native/ffmpeg-libs)

set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
NATIVE_DIR="${ROOT}/native"
JNILIBS_DIR="${ROOT}/app/src/main/jniLibs"
ANDROID_API="${ANDROID_API:-24}"
FFMPEG_OUTDIR="${FFMPEG_OUTDIR:-${NATIVE_DIR}/ffmpeg-libs}"
WORKDIR="${NATIVE_DIR}/.cache"

if [ "$#" -gt 0 ]; then
    ABIS=("$@")
else
    ABIS=(arm64-v8a armeabi-v7a x86 x86_64)
fi

for abi in "${ABIS[@]}"; do
    case "$abi" in
        arm64-v8a) target="aarch64-linux-android"; clang_target="aarch64-linux-android${ANDROID_API}"; ndk_tuple="aarch64-linux-android" ;;
        armeabi-v7a) target="armv7-linux-androideabi"; clang_target="armv7a-linux-androideabi${ANDROID_API}"; ndk_tuple="arm-linux-androideabi" ;;
        x86) target="i686-linux-android"; clang_target="i686-linux-android${ANDROID_API}"; ndk_tuple="i686-linux-android" ;;
        x86_64) target="x86_64-linux-android"; clang_target="x86_64-linux-android${ANDROID_API}"; ndk_tuple="x86_64-linux-android" ;;
        *) echo "error: unknown ABI '$abi'" >&2; exit 2 ;;
    esac
done

if ! command -v cargo >/dev/null 2>&1; then
    echo "error: cargo not found" >&2
    exit 1
fi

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
else
    PREFIX="${PREFIX:-/data/data/com.termux/files/usr}"
    BASE_CLANG="$(command -v clang || true)"
    if [ -z "$BASE_CLANG" ]; then
        echo "error: clang not found; set ANDROID_NDK_HOME or install clang" >&2
        exit 1
    fi
fi

# Target-specific environment variables use the Cargo target triple in
# SCREAMING_SNAKE_CASE with '-' replaced by '_'.
cargo_target_env() {
    local triple="$1" suffix="$2"
    local upper="${triple^^}"
    echo "CARGO_TARGET_${upper//-/_}_${suffix}"
}

for abi in "${ABIS[@]}"; do
    case "$abi" in
        arm64-v8a) target="aarch64-linux-android"; clang_target="aarch64-linux-android${ANDROID_API}"; ndk_tuple="aarch64-linux-android" ;;
        armeabi-v7a) target="armv7-linux-androideabi"; clang_target="armv7a-linux-androideabi${ANDROID_API}"; ndk_tuple="arm-linux-androideabi" ;;
        x86) target="i686-linux-android"; clang_target="i686-linux-android${ANDROID_API}"; ndk_tuple="i686-linux-android" ;;
        x86_64) target="x86_64-linux-android"; clang_target="x86_64-linux-android${ANDROID_API}"; ndk_tuple="x86_64-linux-android" ;;
    esac

    if [ -n "$NDK_ROOT" ]; then
        linker="${TC_BIN}/${clang_target}-clang"
        if [ ! -x "$linker" ]; then
            echo "error: NDK linker wrapper missing: $linker" >&2
            exit 1
        fi
    else
        wrapdir="${WORKDIR}/wrappers/${abi}"
        mkdir -p "$wrapdir"
        ndk_lib="${PREFIX}/opt/ndk-multilib/${ndk_tuple}/lib"
        if [ ! -d "$ndk_lib" ]; then
            echo "error: Termux ndk-multilib libraries not found at $ndk_lib" >&2
            echo "       install the ndk-multilib package or set ANDROID_NDK_HOME" >&2
            exit 1
        fi
        linker="${wrapdir}/${clang_target}-clang"
        bash_bin="$(command -v bash || echo /bin/bash)"
        {
            echo "#!${bash_bin}"
            printf 'exec %q --target=%q -L%q "$@"\n' \
                "$BASE_CLANG" "$clang_target" "$ndk_lib"
        } >"$linker"
        chmod +x "$linker"
    fi

    ffmpeg_lib_dir="${FFMPEG_LIB_DIR:-${FFMPEG_OUTDIR}/${abi}/lib}"
    if [ ! -f "${ffmpeg_lib_dir}/libavcodec.a" ]; then
        echo "error: FFmpeg static libraries not found for ${abi}: ${ffmpeg_lib_dir}" >&2
        echo "       run scripts/build-ffmpeg.sh ${abi} first" >&2
        exit 1
    fi

    linker_var="$(cargo_target_env "$target" LINKER)"
    export "${linker_var}=${linker}"

    # Prefer the target std installed in the Rust sysroot. If its full metadata
    # is missing (Termux rust-std packages ship metadata stubs only), rebuild
    # std from the installed rust-src component.
    libdir="$(rustc --print target-libdir --target "$target")"
    std_rmeta="$(ls "${libdir}"/libstd-*.rmeta 2>/dev/null | head -n 1 || true)"
    build_std_flags=()
    if [ -z "$std_rmeta" ]; then
        rust_src="$(rustc --print sysroot)/lib/rustlib/src/rust/library"
        if [ -d "$rust_src" ]; then
            export RUSTC_BOOTSTRAP=1
            build_std_flags=(-Z build-std=std,panic_abort)
        else
            echo "error: target std metadata missing for ${target}." >&2
            echo "       Install the rust-src component or a complete rust-std target." >&2
            exit 1
        fi
    fi

    echo "=== Building Rust native libraries for ${abi} (${target}) ==="
    (
        cd "$NATIVE_DIR"
        export FFMPEG_LIB_DIR="${ffmpeg_lib_dir}"
        if [ "${#build_std_flags[@]}" -gt 0 ]; then
            cargo build --release --target "$target" "${build_std_flags[@]}"
        else
            cargo build --release --target "$target"
        fi
    )

    mkdir -p "${JNILIBS_DIR}/${abi}"
    cp -f "${NATIVE_DIR}/target/${target}/release/librvtv_secure.so" \
          "${JNILIBS_DIR}/${abi}/librvtv_secure.so"
    cp -f "${NATIVE_DIR}/target/${target}/release/libffmpegJNI.so" \
          "${JNILIBS_DIR}/${abi}/libffmpegJNI.so"
    echo "=== Installed ${abi} libraries in ${JNILIBS_DIR}/${abi} ==="
done

echo "Rust native libraries built successfully."
