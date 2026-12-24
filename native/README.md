# Native Rust Rewrite

Folder ini berisi Cargo workspace pengganti dua library native dari APK asli (yang di-rebrand menjadi **RvTV** 1.1.11). Maintainer: [@usermahiro](https://github.com/usermahiro).

| Library asli | Pengganti Rust | Catatan |
|---|---|---|
| `libiontv_secure.so` | `native/rvtv-secure` (`librvtv_secure.so`) | Implementasi ulang penuh di Rust, tanpa dependensi eksternal. |
| `libffmpegJNI.so` | `native/ffmpeg-jni` | Bridge JNI Rust; decoding audio memakai FFmpeg 6.0 C yang di-link statis. |

`native/rvtv-jni` adalah crate kecil berisi binding ABI JNI minimal (tanpa dependensi crates.io) yang dipakai kedua library.

## Mengapa FFmpeg tetap C?

`libffmpegJNI.so` asli adalah extension AndroidX Media3 yang membungkus FFmpeg. Menulis ulang seluruh decoder audio (AAC, AC-3, DTS, TrueHD, FLAC, ALAC, PCM, dst.) di Rust akan mengubah perilaku decoding dan bukan bagian dari "JNI bridge" yang dianalisis. Karena itu:

- Semua kode JNI, validasi argumen, cache method `growOutputBuffer`, pengelolaan `AVCodecContext`, dan alur resampling ditulis ulang dalam Rust.
- `libavcodec`, `libavutil`, dan `libswresample` dari FFmpeg 6.0 di-link statis ke dalam `libffmpegJNI.so`.

## Struktur

```text
native/
├── Cargo.toml                 # workspace + profil release (LTO, strip, panic=abort)
├── rvtv-jni/src/lib.rs         # tabel JNI (JNINativeInterface/JNIInvokeInterface)
├── rvtv-secure/src/lib.rs      # export Java_com_rvtv_NativeBridge_*
└── ffmpeg-jni/
    ├── build.rs               # link FFmpeg statis + liblog/libm
    ├── src/ffi.rs             # FFI minimal + offset struct per ABI
    └── src/lib.rs             # export Java_androidx_media3_decoder_ffmpeg_*
```

## Perilaku yang dipertahankan

### `librvtv_secure.so`

- `getKeyPartA()`: `Y_y7G1R078LcGo1kIVGd2IFP3LGna1MI` jika tidak ada tracer, `""` jika `TracerPid != 0`.
- `verifyCertHash(String)`: `1` untuk SHA-256 penanda tangan asli, `2` untuk pin sekunder, `0` untuk lainnya/`null`/debugger.
- `getCertHashHex(int)`: indeks `1`/`2` mengembalikan hash terkait; indeks lain atau debugger mengembalikan `""`.
- Anti-debug membaca `/proc/self/status` sebagai byte (bukan `read_to_string`), sehingga byte non-UTF-8 tidak mematikan pengecekan.

### `libffmpegJNI.so`

Mengikuti `ffmpeg_jni.cc` Media3 1.5.1, termasuk:

- `JNI_OnLoad` mengambil `JNIEnv` versi 1.6, mencari `FfmpegAudioDecoder`, dan menyimpan method `growOutputBuffer`.
- `ffmpegGetVersion` melaporkan versi `libavcodec` (`Lavc60.3.100` untuk FFmpeg 6.0), padding buffer 64 byte, dan `ffmpegHasDecoder` via `avcodec_find_decoder_by_name`.
- `ffmpegInitialize`, `ffmpegDecode`, `ffmpegGetChannelCount`, `ffmpegGetSampleRate`, `ffmpegReset`, dan `ffmpegRelease` memakai layout `AVCodecContext`, `AVFrame`, dan `AVPacket` FFmpeg 6.0 per ABI.
- Decoder yang diaktifkan sama seperti APK asli: `aac,mp3,ac3,eac3,dca,truehd,mlp,flac,alac,pcm_mulaw,pcm_alaw`.

> Catatan: source upstream Media3 memiliki bug use-after-free pada reset TrueHD (`context->request_sample_fmt` dibaca setelah `releaseContext`). Implementasi Rust membaca nilai tersebut sebelum context dibebaskan.

## Build

Binary `.so` tidak disimpan di repo; `app/src/main/jniLibs/` di-ignore dan diisi ulang oleh script/CI.

Prasyarat:

- Rust (stable) dengan target Android.
- Android NDK, **atau** Termux dengan `clang`, `ndk-multilib`, dan `rust-src`.
- `curl`/`wget` bila FFmpeg perlu diunduh.

```bash
# Dari root repo:
bash scripts/build-ffmpeg.sh          # semua ABI; atau: ... armeabi-v7a
bash scripts/build-native.sh         # semua ABI; hasil ke app/src/main/jniLibs/<abi>/
```

Variabel lingkungan yang didukung: `ANDROID_NDK_HOME`, `ANDROID_API` (default `24`), `FFMPEG_TARBALL`, `FFMPEG_OUTDIR`, `JOBS`.

Di Termux, paket `rust-std-*` untuk ABI non-host hanya membawa stub metadata. `scripts/build-native.sh` mendeteksinya dan memakai:

```bash
RUSTC_BOOTSTRAP=1 cargo build -Z build-std=std,panic_abort --release --target <triple>
```

## Verifikasi

```bash
# Unit test logika murni dan mock JNI (host):
cd native
cargo test -p rvtv-jni -p rvtv-secure
FFMPEG_LIB_DIR=$PWD/ffmpeg-libs/arm64-v8a/lib cargo test -p ffmpeg-jni

# Cek export dan dependency library hasil build:
nm -D --defined-only app/src/main/jniLibs/arm64-v8a/librvtv_secure.so
readelf -d app/src/main/jniLibs/arm64-v8a/libffmpegJNI.so | grep NEEDED
```

`libffmpegJNI.so` yang dihasilkan tidak lagi membutuhkan `libandroid.so` seperti binary asli; dependency yang tersisa adalah `liblog`, `libm`, `libdl`, dan `libc`.
