use std::env;
use std::path::PathBuf;

fn main() {
    println!("cargo:rerun-if-env-changed=FFMPEG_LIB_DIR");
    println!("cargo:rerun-if-changed=build.rs");

    let target = env::var("TARGET").unwrap_or_default();
    let abi = match target.as_str() {
        "aarch64-linux-android" => "arm64-v8a",
        "armv7-linux-androideabi" => "armeabi-v7a",
        "i686-linux-android" => "x86",
        "x86_64-linux-android" => "x86_64",
        other => panic!("ffmpeg-jni: unsupported target {other:?}; expected an Android target"),
    };

    let lib_dir = if let Ok(dir) = env::var("FFMPEG_LIB_DIR") {
        PathBuf::from(dir)
    } else {
        // Convenience fallback used by scripts/build-ffmpeg.sh:
        // native/ffmpeg-libs/<abi>/lib next to the workspace.
        let manifest = PathBuf::from(env::var("CARGO_MANIFEST_DIR").unwrap());
        let workspace_native = manifest.parent().unwrap_or_else(|| manifest.as_path());
        let candidate = workspace_native.join("ffmpeg-libs").join(abi).join("lib");
        if candidate.join("libavcodec.a").exists() {
            candidate
        } else {
            panic!(
                "ffmpeg-jni: FFmpeg 6.0 static libraries not found for {abi}.\n\
                 Build them first (scripts/build-ffmpeg.sh) and set\n\
                 FFMPEG_LIB_DIR=/path/to/ffmpeg-libs/{abi}/lib, or place them in\n\
                 native/ffmpeg-libs/{abi}/lib."
            );
        }
    };

    if !lib_dir.join("libavcodec.a").exists() {
        panic!(
            "ffmpeg-jni: libavcodec.a not found in {} (FFMPEG_LIB_DIR)",
            lib_dir.display()
        );
    }

    println!("cargo:rustc-link-search=native={}", lib_dir.display());
    // Keep FFmpeg's documented static link order: avcodec -> swresample -> avutil.
    println!("cargo:rustc-link-lib=static=avcodec");
    println!("cargo:rustc-link-lib=static=swresample");
    println!("cargo:rustc-link-lib=static=avutil");
    println!("cargo:rustc-link-lib=log");
    println!("cargo:rustc-link-lib=m");
}
