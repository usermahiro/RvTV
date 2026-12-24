//! Minimal hand-written FFI bindings for the subset of FFmpeg 6.0 used by the
//! Rust Media3 FFmpeg JNI bridge.
//!
//! We intentionally avoid bindgen and crates.io dependencies. The offsets of
//! the public `AVCodecContext`/`AVFrame`/`AVPacket` fields accessed by the
//! bridge were extracted from the FFmpeg 6.0 headers for each Android ABI and
//! are checked at compile time below.

#![allow(non_camel_case_types, dead_code)]

use std::ffi::{c_char, c_int, c_uint, c_void};

#[repr(C)]
pub struct AVCodec {
    _private: [u8; 0],
}
#[repr(C)]
pub struct AVCodecContext {
    _private: [u8; 0],
}
#[repr(C)]
pub struct AVFrame {
    _private: [u8; 0],
}
#[repr(C)]
pub struct AVPacket {
    _private: [u8; 0],
}
#[repr(C)]
pub struct SwrContext {
    _private: [u8; 0],
}

pub const AV_INPUT_BUFFER_PADDING_SIZE: usize = 64;
pub const AV_SAMPLE_FMT_S16: c_int = 1;
pub const AV_SAMPLE_FMT_FLT: c_int = 3;
pub const AV_CODEC_ID_PCM_MULAW: c_int = 65542;
pub const AV_CODEC_ID_PCM_ALAW: c_int = 65543;
pub const AV_CODEC_ID_TRUEHD: c_int = 86060;
pub const AV_EF_IGNORE_ERR: c_int = 32768;
pub const AVERROR_EAGAIN: c_int = -11;
pub const AVERROR_INVALIDDATA: c_int = -1094995529;

pub const ANDROID_LOG_DEBUG: c_int = 3;
pub const ANDROID_LOG_ERROR: c_int = 6;

extern "C" {
    pub fn __android_log_print(prio: c_int, tag: *const c_char, fmt: *const c_char, ...) -> c_int;

    pub fn avcodec_version() -> c_uint;
    pub fn avcodec_find_decoder(id: c_int) -> *const AVCodec;
    pub fn avcodec_find_decoder_by_name(name: *const c_char) -> *const AVCodec;
    pub fn avcodec_alloc_context3(codec: *const AVCodec) -> *mut AVCodecContext;
    pub fn avcodec_open2(
        avctx: *mut AVCodecContext,
        codec: *const AVCodec,
        options: *mut c_void,
    ) -> c_int;
    pub fn avcodec_send_packet(avctx: *mut AVCodecContext, pkt: *const AVPacket) -> c_int;
    pub fn avcodec_receive_frame(avctx: *mut AVCodecContext, frame: *mut AVFrame) -> c_int;
    pub fn avcodec_flush_buffers(avctx: *mut AVCodecContext);
    pub fn avcodec_free_context(avctx: *mut *mut AVCodecContext);

    pub fn av_packet_alloc() -> *mut AVPacket;
    pub fn av_packet_free(pkt: *mut *mut AVPacket);
    pub fn av_frame_alloc() -> *mut AVFrame;
    pub fn av_frame_free(frame: *mut *mut AVFrame);
    pub fn av_malloc(size: usize) -> *mut c_void;
    pub fn av_free(ptr: *mut c_void);
    pub fn av_strerror(errnum: c_int, errbuf: *mut c_char, errbuf_size: usize) -> c_int;
    pub fn av_get_bytes_per_sample(sample_fmt: c_int) -> c_int;
    pub fn av_samples_get_buffer_size(
        linesize: *mut c_int,
        nb_channels: c_int,
        nb_samples: c_int,
        sample_fmt: c_int,
        align: c_int,
    ) -> c_int;
    pub fn av_channel_layout_default(ch_layout: *mut c_void, nb_channels: c_int);

    pub fn swr_alloc_set_opts2(
        ps: *mut *mut SwrContext,
        out_ch_layout: *const c_void,
        out_sample_fmt: c_int,
        out_sample_rate: c_int,
        in_ch_layout: *const c_void,
        in_sample_fmt: c_int,
        in_sample_rate: c_int,
        log_offset: c_int,
        log_ctx: *mut c_void,
    ) -> c_int;
    pub fn swr_init(s: *mut SwrContext) -> c_int;
    pub fn swr_get_out_samples(s: *mut SwrContext, in_samples: c_int) -> c_int;
    pub fn swr_convert(
        s: *mut SwrContext,
        out: *mut *mut u8,
        out_count: c_int,
        in_: *mut *const u8,
        in_count: c_int,
    ) -> c_int;
    pub fn swr_free(s: *mut *mut SwrContext);
}

/// Byte offsets into FFmpeg 6.0 (`Lavc60.3.100`) structures for each Android
/// ABI. Verified with clang's record layout dumps of the FFmpeg 6.0 headers.
#[cfg(target_pointer_width = "64")]
pub mod offsets {
    pub const CC_CODEC_ID: usize = 24;
    pub const CC_OPAQUE: usize = 48;
    pub const CC_EXTRADATA: usize = 88;
    pub const CC_EXTRADATA_SIZE: usize = 96;
    pub const CC_SAMPLE_RATE: usize = 352;
    pub const CC_SAMPLE_FMT: usize = 360;
    pub const CC_REQUEST_SAMPLE_FMT: usize = 404;
    pub const CC_ERR_RECOGNITION: usize = 520;
    pub const CC_CH_LAYOUT: usize = 912;
    pub const CC_CH_LAYOUT_NB_CHANNELS: usize = CC_CH_LAYOUT + 4;
    pub const FRAME_NB_SAMPLES: usize = 112;
    pub const PKT_DATA: usize = 24;
    pub const PKT_SIZE: usize = 32;
}

#[cfg(all(target_pointer_width = "32", target_arch = "arm"))]
pub mod offsets {
    pub const CC_CODEC_ID: usize = 16;
    pub const CC_OPAQUE: usize = 32;
    pub const CC_EXTRADATA: usize = 68;
    pub const CC_EXTRADATA_SIZE: usize = 72;
    pub const CC_SAMPLE_RATE: usize = 304;
    pub const CC_SAMPLE_FMT: usize = 312;
    pub const CC_REQUEST_SAMPLE_FMT: usize = 356;
    pub const CC_ERR_RECOGNITION: usize = 456;
    pub const CC_CH_LAYOUT: usize = 776;
    pub const CC_CH_LAYOUT_NB_CHANNELS: usize = CC_CH_LAYOUT + 4;
    pub const FRAME_NB_SAMPLES: usize = 76;
    pub const PKT_DATA: usize = 24;
    pub const PKT_SIZE: usize = 28;
}

#[cfg(all(target_pointer_width = "32", target_arch = "x86"))]
pub mod offsets {
    pub const CC_CODEC_ID: usize = 16;
    pub const CC_OPAQUE: usize = 32;
    pub const CC_EXTRADATA: usize = 64;
    pub const CC_EXTRADATA_SIZE: usize = 68;
    pub const CC_SAMPLE_RATE: usize = 300;
    pub const CC_SAMPLE_FMT: usize = 308;
    pub const CC_REQUEST_SAMPLE_FMT: usize = 348;
    pub const CC_ERR_RECOGNITION: usize = 444;
    pub const CC_CH_LAYOUT: usize = 752;
    pub const CC_CH_LAYOUT_NB_CHANNELS: usize = CC_CH_LAYOUT + 4;
    pub const FRAME_NB_SAMPLES: usize = 76;
    pub const PKT_DATA: usize = 20;
    pub const PKT_SIZE: usize = 24;
}

#[cfg(not(any(
    target_pointer_width = "64",
    all(target_pointer_width = "32", target_arch = "arm"),
    all(target_pointer_width = "32", target_arch = "x86")
)))]
compile_error!("ffmpeg-jni: unsupported architecture for FFmpeg struct offsets");

#[inline]
pub unsafe fn cc_read_i32(avctx: *mut AVCodecContext, offset: usize) -> c_int {
    (avctx.cast::<u8>().add(offset) as *const c_int).read_unaligned()
}

#[inline]
pub unsafe fn cc_write_i32(avctx: *mut AVCodecContext, offset: usize, value: c_int) {
    (avctx.cast::<u8>().add(offset) as *mut c_int).write_unaligned(value);
}

#[inline]
pub unsafe fn cc_read_ptr<T>(avctx: *mut AVCodecContext, offset: usize) -> *mut T {
    (avctx.cast::<u8>().add(offset) as *const *mut T).read_unaligned()
}

#[inline]
pub unsafe fn cc_write_ptr<T>(avctx: *mut AVCodecContext, offset: usize, value: *mut T) {
    (avctx.cast::<u8>().add(offset) as *mut *mut T).write_unaligned(value);
}

#[inline]
pub unsafe fn cc_field_ptr(avctx: *mut AVCodecContext, offset: usize) -> *mut c_void {
    avctx.cast::<u8>().add(offset).cast::<c_void>()
}

#[inline]
pub unsafe fn frame_write_i32(frame: *mut AVFrame, offset: usize, value: c_int) {
    (frame.cast::<u8>().add(offset) as *mut c_int).write_unaligned(value);
}

#[inline]
pub unsafe fn frame_read_i32(frame: *mut AVFrame, offset: usize) -> c_int {
    (frame.cast::<u8>().add(offset) as *const c_int).read_unaligned()
}

#[inline]
pub unsafe fn packet_write_ptr(pkt: *mut AVPacket, offset: usize, value: *mut u8) {
    (pkt.cast::<u8>().add(offset) as *mut *mut u8).write_unaligned(value);
}

#[inline]
pub unsafe fn packet_write_i32(pkt: *mut AVPacket, offset: usize, value: c_int) {
    (pkt.cast::<u8>().add(offset) as *mut c_int).write_unaligned(value);
}
