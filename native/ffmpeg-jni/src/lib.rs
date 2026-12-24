//! Rust JNI bridge replacing the Media3 `libffmpegJNI.so` extension.
//!
//! The exported JNI entry points and their behavior mirror the upstream
//! `androidx.media3:media3-decoder-ffmpeg` native module (`ffmpeg_jni.cc`,
//! Media3 1.5.1). The bridge itself is fully Rust; audio decoding is performed
//! by FFmpeg 6.0 static libraries (`libavcodec`, `libswresample`, `libavutil`)
//! linked into the resulting shared object.
//!
//! Enabled FFmpeg decoders match the original APK: AAC, MP1/MP2/MP3, AC-3,
//! E-AC-3, DTS, TrueHD/MLP, FLAC, ALAC, PCM mu-law and PCM A-law.

#![allow(clippy::missing_safety_doc, non_snake_case)]

mod ffi;

use std::ffi::{c_char, c_int, c_void, CStr, CString};
use std::ptr::{null, null_mut};
use std::sync::atomic::{AtomicPtr, Ordering};

use rvtv_jni::{
    call_object_method_a, exception_check, exception_describe, find_class, get_array_length,
    get_byte_array_region, get_direct_buffer_address, get_method_id, get_string_utf_chars,
    new_string_utf, release_string_utf_chars, JBoolean, JByte, JByteArray, JInt, JLong, JObject,
    JString, JValue, JavaVm, JniEnv, JNI_VERSION_1_6,
};

use ffi::offsets::*;
use ffi::*;

const TAG: &CStr = c"ffmpeg_jni";
const ERROR_STRING_BUFFER_LENGTH: usize = 256;

/// Output format corresponding to `AudioFormat.ENCODING_PCM_16BIT`.
const OUTPUT_FORMAT_PCM_16BIT: c_int = AV_SAMPLE_FMT_S16;
/// Output format corresponding to `AudioFormat.ENCODING_PCM_FLOAT`.
const OUTPUT_FORMAT_PCM_FLOAT: c_int = AV_SAMPLE_FMT_FLT;

const AUDIO_DECODER_ERROR_INVALID_DATA: JInt = -1;
const AUDIO_DECODER_ERROR_OTHER: JInt = -2;

/// `growOutputBuffer` method captured once by `JNI_OnLoad`.
static GROW_OUTPUT_BUFFER_METHOD: AtomicPtr<c_void> = AtomicPtr::new(null_mut());

#[inline]
unsafe fn log_e(message: &CStr) {
    __android_log_print(
        ANDROID_LOG_ERROR,
        TAG.as_ptr(),
        c"%s".as_ptr(),
        message.as_ptr(),
    );
}

#[inline]
unsafe fn log_d_i32_i32(fmt: &CStr, first: JInt, second: JInt) {
    __android_log_print(ANDROID_LOG_DEBUG, TAG.as_ptr(), fmt.as_ptr(), first, second);
}

#[inline]
unsafe fn log_e_i32(fmt: &CStr, value: JInt) {
    __android_log_print(ANDROID_LOG_ERROR, TAG.as_ptr(), fmt.as_ptr(), value);
}

/// Outputs a log message describing the FFmpeg error number.
unsafe fn log_error(function_name: &CStr, error_number: c_int) {
    let mut buffer = [0u8; ERROR_STRING_BUFFER_LENGTH];
    av_strerror(
        error_number,
        buffer.as_mut_ptr().cast::<c_char>(),
        ERROR_STRING_BUFFER_LENGTH,
    );
    __android_log_print(
        ANDROID_LOG_ERROR,
        TAG.as_ptr(),
        c"Error in %s: %s".as_ptr(),
        function_name.as_ptr(),
        buffer.as_ptr().cast::<c_char>(),
    );
}

/// Transforms an FFmpeg `AVERROR` value into a Media3 decoder error constant.
#[inline]
fn transform_error(error_number: c_int) -> JInt {
    if error_number == AVERROR_INVALIDDATA {
        AUDIO_DECODER_ERROR_INVALID_DATA
    } else {
        AUDIO_DECODER_ERROR_OTHER
    }
}

/// Returns the `AVCodec` with the specified name, or null if unavailable.
unsafe fn get_codec_by_name(env: JniEnv, codec_name: JString) -> *const AVCodec {
    if codec_name.is_null() {
        return null();
    }
    let chars = get_string_utf_chars(env, codec_name, null_mut());
    if chars.is_null() {
        return null();
    }
    let codec = avcodec_find_decoder_by_name(chars);
    release_string_utf_chars(env, codec_name, chars);
    codec
}

/// Releases an `AVCodecContext` and any resampler stored in `context->opaque`.
unsafe fn release_context(mut context: *mut AVCodecContext) {
    if context.is_null() {
        return;
    }

    let mut swr_context = cc_read_ptr::<SwrContext>(context, CC_OPAQUE);
    if !swr_context.is_null() {
        swr_free(&mut swr_context);
        cc_write_ptr(context, CC_OPAQUE, null_mut::<SwrContext>());
    }

    avcodec_free_context(&mut context);
}

/// Allocates and opens an `AVCodecContext` for the specified codec.
unsafe fn create_context(
    env: JniEnv,
    codec: *const AVCodec,
    extra_data: JByteArray,
    output_float: JBoolean,
    raw_sample_rate: JInt,
    raw_channel_count: JInt,
) -> *mut AVCodecContext {
    let context = avcodec_alloc_context3(codec);
    if context.is_null() {
        log_e(c"Failed to allocate context.");
        return null_mut();
    }

    let requested_format = if output_float != 0 {
        OUTPUT_FORMAT_PCM_FLOAT
    } else {
        OUTPUT_FORMAT_PCM_16BIT
    };
    cc_write_i32(context, CC_REQUEST_SAMPLE_FMT, requested_format);

    if !extra_data.is_null() {
        let size = get_array_length(env, extra_data);
        if size < 0 {
            release_context(context);
            return null_mut();
        }
        cc_write_i32(context, CC_EXTRADATA_SIZE, size);

        let allocation_size = (size as usize).saturating_add(AV_INPUT_BUFFER_PADDING_SIZE);
        let extradata = av_malloc(allocation_size).cast::<u8>();
        if extradata.is_null() {
            log_e(c"Failed to allocate extradata.");
            release_context(context);
            return null_mut();
        }
        cc_write_ptr(context, CC_EXTRADATA, extradata);
        get_byte_array_region(env, extra_data, 0, size, extradata.cast::<JByte>());
    }

    let codec_id = cc_read_i32(context, CC_CODEC_ID);
    if codec_id == AV_CODEC_ID_PCM_MULAW || codec_id == AV_CODEC_ID_PCM_ALAW {
        cc_write_i32(context, CC_SAMPLE_RATE, raw_sample_rate);
        av_channel_layout_default(cc_field_ptr(context, CC_CH_LAYOUT), raw_channel_count);
    }

    cc_write_i32(context, CC_ERR_RECOGNITION, AV_EF_IGNORE_ERR);

    let result = avcodec_open2(context, codec, null_mut());
    if result < 0 {
        log_error(c"avcodec_open2", result);
        release_context(context);
        return null_mut();
    }

    context
}

/// Callback context for growing the Java output buffer when a frame does not
/// fit in the current direct `ByteBuffer`.
#[derive(Clone, Copy)]
struct GrowOutputBufferCallback {
    env: JniEnv,
    thiz: JObject,
    decoder_output_buffer: JObject,
}

impl GrowOutputBufferCallback {
    unsafe fn grow(&self, required_size: JInt) -> *mut u8 {
        let method = GROW_OUTPUT_BUFFER_METHOD.load(Ordering::Acquire);
        let args = [
            JValue::object(self.decoder_output_buffer),
            JValue::int(required_size),
        ];
        let new_output = call_object_method_a(self.env, self.thiz, method, args.as_ptr());
        if exception_check(self.env) != 0 {
            log_e(c"growOutputBuffer() failed");
            exception_describe(self.env);
            return null_mut();
        }
        get_direct_buffer_address(self.env, new_output).cast::<u8>()
    }
}

/// Decodes the packet into the output buffer, returning bytes written or a
/// negative `AUDIO_DECODER_ERROR_*` value.
unsafe fn decode_packet(
    context: *mut AVCodecContext,
    packet: *mut AVPacket,
    mut output_buffer: *mut u8,
    mut output_size: JInt,
    grow_buffer: GrowOutputBufferCallback,
) -> JInt {
    // Queue input data.
    let result = avcodec_send_packet(context, packet);
    if result != 0 {
        log_error(c"avcodec_send_packet", result);
        return transform_error(result);
    }

    // Dequeue output data until it runs out.
    let mut out_size: JInt = 0;
    loop {
        let mut frame = av_frame_alloc();
        if frame.is_null() {
            log_e(c"Failed to allocate output frame.");
            return AUDIO_DECODER_ERROR_INVALID_DATA;
        }

        let result = avcodec_receive_frame(context, frame);
        if result != 0 {
            av_frame_free(&mut frame);
            if result == AVERROR_EAGAIN {
                break;
            }
            log_error(c"avcodec_receive_frame", result);
            return transform_error(result);
        }

        // Resample output.
        let sample_format = cc_read_i32(context, CC_SAMPLE_FMT);
        let channel_count = cc_read_i32(context, CC_CH_LAYOUT_NB_CHANNELS);
        let sample_rate = cc_read_i32(context, CC_SAMPLE_RATE);
        let sample_count = frame_read_i32(frame, FRAME_NB_SAMPLES);
        let _data_size =
            av_samples_get_buffer_size(null_mut(), channel_count, sample_count, sample_format, 1);

        let mut resample_context = cc_read_ptr::<SwrContext>(context, CC_OPAQUE);
        let request_sample_format = cc_read_i32(context, CC_REQUEST_SAMPLE_FMT);
        if resample_context.is_null() {
            let result = swr_alloc_set_opts2(
                &mut resample_context,
                cc_field_ptr(context, CC_CH_LAYOUT),
                request_sample_format,
                sample_rate,
                cc_field_ptr(context, CC_CH_LAYOUT),
                sample_format,
                sample_rate,
                0,
                null_mut(),
            );
            if result < 0 {
                log_error(c"swr_alloc_set_opts2", result);
                av_frame_free(&mut frame);
                return transform_error(result);
            }

            let result = swr_init(resample_context);
            if result < 0 {
                log_error(c"swr_init", result);
                if !resample_context.is_null() {
                    swr_free(&mut resample_context);
                }
                av_frame_free(&mut frame);
                return transform_error(result);
            }
            cc_write_ptr(context, CC_OPAQUE, resample_context);
        }

        let out_sample_size = av_get_bytes_per_sample(request_sample_format);
        let out_samples = swr_get_out_samples(resample_context, sample_count);
        if out_samples < 0 {
            log_error(c"swr_get_out_samples", out_samples);
            av_frame_free(&mut frame);
            return transform_error(out_samples);
        }

        let buffer_out_size = out_sample_size
            .wrapping_mul(channel_count)
            .wrapping_mul(out_samples);
        if out_size + buffer_out_size > output_size {
            log_d_i32_i32(
                c"Output buffer size (%d) too small for output data (%d), reallocating buffer.",
                output_size,
                out_size + buffer_out_size,
            );
            output_size = out_size + buffer_out_size;
            output_buffer = grow_buffer.grow(output_size);
            if output_buffer.is_null() {
                log_e(c"Failed to reallocate output buffer.");
                av_frame_free(&mut frame);
                return AUDIO_DECODER_ERROR_OTHER;
            }
        }

        let result = swr_convert(
            resample_context,
            &mut output_buffer,
            buffer_out_size,
            frame.cast::<*const u8>(),
            sample_count,
        );
        av_frame_free(&mut frame);
        if result < 0 {
            log_error(c"swr_convert", result);
            return AUDIO_DECODER_ERROR_INVALID_DATA;
        }

        let available = swr_get_out_samples(resample_context, 0);
        if available != 0 {
            log_e_i32(
                c"Expected no samples remaining after resampling, but found %d.",
                available,
            );
            return AUDIO_DECODER_ERROR_INVALID_DATA;
        }

        output_buffer = output_buffer.wrapping_add(buffer_out_size as usize);
        out_size += buffer_out_size;
    }

    out_size
}

// ---------------------------------------------------------------------------
// JNI lifecycle and androidx.media3.decoder.ffmpeg.FfmpegLibrary natives
// ---------------------------------------------------------------------------

#[no_mangle]
pub unsafe extern "C" fn JNI_OnLoad(vm: JavaVm, _reserved: *mut c_void) -> JInt {
    let env = match rvtv_jni::get_env(vm, JNI_VERSION_1_6) {
        Ok(env) => env,
        Err(_) => {
            log_e(c"JNI_OnLoad: GetEnv failed");
            return -1;
        }
    };

    let clazz = find_class(
        env,
        c"androidx/media3/decoder/ffmpeg/FfmpegAudioDecoder".as_ptr(),
    );
    if clazz.is_null() {
        log_e(c"JNI_OnLoad: FindClass failed");
        return -1;
    }

    let grow_method = get_method_id(
        env,
        clazz,
        c"growOutputBuffer".as_ptr(),
        c"(Landroidx/media3/decoder/SimpleDecoderOutputBuffer;I)Ljava/nio/ByteBuffer;".as_ptr(),
    );
    if grow_method.is_null() {
        log_e(c"JNI_OnLoad: GetMethodID failed");
        return -1;
    }

    GROW_OUTPUT_BUFFER_METHOD.store(grow_method, Ordering::Release);
    JNI_VERSION_1_6
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegGetVersion(
    env: JniEnv,
    _thiz: JObject,
) -> JString {
    let version = avcodec_version();
    let major = (version >> 16) & 0xFF;
    let minor = (version >> 8) & 0xFF;
    let micro = version & 0xFF;
    let ident = format!("Lavc{major}.{minor}.{micro}");
    let ident = CString::new(ident).unwrap_or_else(|_| CString::new("Lavc60.3.100").unwrap());
    new_string_utf(env, ident.as_ptr())
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegGetInputBufferPaddingSize(
    _env: JniEnv,
    _thiz: JObject,
) -> JInt {
    AV_INPUT_BUFFER_PADDING_SIZE as JInt
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegHasDecoder(
    env: JniEnv,
    _thiz: JObject,
    codec_name: JString,
) -> JBoolean {
    if get_codec_by_name(env, codec_name).is_null() {
        0
    } else {
        1
    }
}

// ---------------------------------------------------------------------------
// androidx.media3.decoder.ffmpeg.FfmpegAudioDecoder natives
// ---------------------------------------------------------------------------

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegInitialize(
    env: JniEnv,
    _thiz: JObject,
    codec_name: JString,
    extra_data: JByteArray,
    output_float: JBoolean,
    raw_sample_rate: JInt,
    raw_channel_count: JInt,
) -> JLong {
    let codec = get_codec_by_name(env, codec_name);
    if codec.is_null() {
        log_e(c"Codec not found.");
        return 0;
    }

    create_context(
        env,
        codec,
        extra_data,
        output_float,
        raw_sample_rate,
        raw_channel_count,
    ) as JLong
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegDecode(
    env: JniEnv,
    thiz: JObject,
    context: JLong,
    input_data: JObject,
    input_size: JInt,
    decoder_output_buffer: JObject,
    output_data: JObject,
    output_size: JInt,
) -> JInt {
    if context == 0 {
        log_e(c"Context must be non-NULL.");
        return -1;
    }
    if input_data.is_null() || decoder_output_buffer.is_null() || output_data.is_null() {
        log_e(c"Input and output buffers must be non-NULL.");
        return -1;
    }
    if input_size < 0 {
        log_e_i32(c"Invalid input buffer size: %d.", input_size);
        return -1;
    }
    if output_size < 0 {
        log_e_i32(c"Invalid output buffer length: %d", output_size);
        return -1;
    }

    let input_buffer = get_direct_buffer_address(env, input_data).cast::<u8>();
    let output_buffer = get_direct_buffer_address(env, output_data).cast::<u8>();

    let mut packet = av_packet_alloc();
    if packet.is_null() {
        log_e(c"Failed to allocate packet.");
        return -1;
    }

    packet_write_ptr(packet, PKT_DATA, input_buffer);
    packet_write_i32(packet, PKT_SIZE, input_size);

    let grow_buffer = GrowOutputBufferCallback {
        env,
        thiz,
        decoder_output_buffer,
    };
    let result = decode_packet(
        context as *mut AVCodecContext,
        packet,
        output_buffer,
        output_size,
        grow_buffer,
    );

    av_packet_free(&mut packet);
    result
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetChannelCount(
    _env: JniEnv,
    _thiz: JObject,
    context: JLong,
) -> JInt {
    if context == 0 {
        log_e(c"Context must be non-NULL.");
        return -1;
    }
    cc_read_i32(context as *mut AVCodecContext, CC_CH_LAYOUT_NB_CHANNELS)
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetSampleRate(
    _env: JniEnv,
    _thiz: JObject,
    context: JLong,
) -> JInt {
    if context == 0 {
        log_e(c"Context must be non-NULL.");
        return -1;
    }
    cc_read_i32(context as *mut AVCodecContext, CC_SAMPLE_RATE)
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegReset(
    env: JniEnv,
    _thiz: JObject,
    j_context: JLong,
    extra_data: JByteArray,
) -> JLong {
    let context = j_context as *mut AVCodecContext;
    if context.is_null() {
        log_e(c"Tried to reset without a context.");
        return 0;
    }

    let codec_id = cc_read_i32(context, CC_CODEC_ID);
    if codec_id == AV_CODEC_ID_TRUEHD {
        // Release and recreate the context for TrueHD; flushing is not enough.
        // Read request_sample_fmt before releasing (the upstream C++ source
        // reads it after free, which is a use-after-free).
        let request_sample_fmt = cc_read_i32(context, CC_REQUEST_SAMPLE_FMT);
        let output_float = request_sample_fmt == OUTPUT_FORMAT_PCM_FLOAT;

        release_context(context);

        let codec = avcodec_find_decoder(codec_id);
        if codec.is_null() {
            log_e_i32(c"Unexpected error finding codec %d.", codec_id);
            return 0;
        }
        return create_context(env, codec, extra_data, output_float as JBoolean, -1, -1) as JLong;
    }

    avcodec_flush_buffers(context);
    j_context
}

#[no_mangle]
pub unsafe extern "C" fn Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegRelease(
    _env: JniEnv,
    _thiz: JObject,
    context: JLong,
) {
    if context != 0 {
        release_context(context as *mut AVCodecContext);
    }
}

// Keep the explicit C ABI signatures checked by the compiler.
const _: Option<unsafe extern "C" fn(JavaVm, *mut c_void) -> JInt> = Some(JNI_OnLoad);
const _: Option<unsafe extern "C" fn(JniEnv, JObject) -> JString> =
    Some(Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegGetVersion);
const _: Option<unsafe extern "C" fn(JniEnv, JObject) -> JInt> =
    Some(Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegGetInputBufferPaddingSize);
const _: Option<unsafe extern "C" fn(JniEnv, JObject, JString) -> JBoolean> =
    Some(Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegHasDecoder);
const _: Option<
    unsafe extern "C" fn(JniEnv, JObject, JString, JByteArray, JBoolean, JInt, JInt) -> JLong,
> = Some(Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegInitialize);
const _: Option<
    unsafe extern "C" fn(JniEnv, JObject, JLong, JObject, JInt, JObject, JObject, JInt) -> JInt,
> = Some(Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegDecode);
const _: Option<unsafe extern "C" fn(JniEnv, JObject, JLong) -> JInt> =
    Some(Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetChannelCount);
const _: Option<unsafe extern "C" fn(JniEnv, JObject, JLong) -> JInt> =
    Some(Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetSampleRate);
const _: Option<unsafe extern "C" fn(JniEnv, JObject, JLong, JByteArray) -> JLong> =
    Some(Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegReset);
const _: Option<unsafe extern "C" fn(JniEnv, JObject, JLong)> =
    Some(Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegRelease);

#[cfg(test)]
mod tests {
    use super::*;
    use rvtv_jni::{JArray, JSize, JNI_OK};
    use std::ffi::CStr;

    #[test]
    fn constants_match_media3_contract() {
        assert_eq!(AV_INPUT_BUFFER_PADDING_SIZE, 64);
        assert_eq!(OUTPUT_FORMAT_PCM_16BIT, AV_SAMPLE_FMT_S16);
        assert_eq!(OUTPUT_FORMAT_PCM_FLOAT, AV_SAMPLE_FMT_FLT);
        assert_eq!(AV_CODEC_ID_PCM_MULAW, 65542);
        assert_eq!(AV_CODEC_ID_PCM_ALAW, 65543);
        assert_eq!(AV_CODEC_ID_TRUEHD, 86060);
        assert_eq!(transform_error(AVERROR_INVALIDDATA), -1);
        assert_eq!(transform_error(AVERROR_EAGAIN), -2);
        assert_eq!(transform_error(0), -2);
    }

    // -----------------------------------------------------------------
    // Mock JNI tests. These call the exported entry points with a fake
    // JNIEnv/JavaVM function table and run against the real FFmpeg 6.0
    // static libraries linked by build.rs.
    // -----------------------------------------------------------------

    unsafe extern "C" fn mock_find_class(_env: JniEnv, _name: *const c_char) -> *mut c_void {
        1usize as *mut c_void
    }

    unsafe extern "C" fn mock_get_method_id(
        _env: JniEnv,
        _clazz: *mut c_void,
        _name: *const c_char,
        _signature: *const c_char,
    ) -> *mut c_void {
        2usize as *mut c_void
    }

    unsafe extern "C" fn mock_call_object_method_a(
        _env: JniEnv,
        _object: JObject,
        _method: *mut c_void,
        _args: *const JValue,
    ) -> JObject {
        null_mut()
    }

    unsafe extern "C" fn mock_exception_check(_env: JniEnv) -> JBoolean {
        0
    }

    unsafe extern "C" fn mock_exception_describe(_env: JniEnv) {}

    unsafe extern "C" fn mock_new_string_utf(_env: JniEnv, utf: *const c_char) -> JString {
        // The caller frees its CString right after the JNI call, so copy the
        // text into a leaked buffer to keep it readable for the assertion.
        let copy = CStr::from_ptr(utf).to_owned().into_boxed_c_str();
        Box::leak(copy) as *mut std::ffi::CStr as *const c_char as JString
    }

    unsafe extern "C" fn mock_get_string_utf_chars(
        _env: JniEnv,
        string: JString,
        _is_copy: *mut JBoolean,
    ) -> *const c_char {
        string as *const c_char
    }

    unsafe extern "C" fn mock_release_string_utf_chars(
        _env: JniEnv,
        _string: JString,
        _utf: *const c_char,
    ) {
    }

    unsafe extern "C" fn mock_get_array_length(_env: JniEnv, _array: JArray) -> JSize {
        0
    }

    unsafe extern "C" fn mock_get_byte_array_region(
        _env: JniEnv,
        _array: JByteArray,
        _start: JSize,
        _len: JSize,
        _buf: *mut JByte,
    ) {
    }

    unsafe extern "C" fn mock_get_direct_buffer_address(
        _env: JniEnv,
        buffer: JObject,
    ) -> *mut c_void {
        buffer
    }

    unsafe extern "C" fn mock_get_env(_vm: JavaVm, penv: *mut *mut c_void, version: JInt) -> JInt {
        if version != JNI_VERSION_1_6 {
            return -1;
        }
        // A valid env pointer must be installed by the test before calling.
        let env = MOCK_ENV.with(|cell| *cell.borrow());
        if env.is_null() {
            return -1;
        }
        *penv = env.cast::<c_void>();
        JNI_OK
    }

    use std::cell::RefCell;
    thread_local! {
        static MOCK_ENV: RefCell<JniEnv> = const { RefCell::new(null_mut()) };
    }

    struct MockJni {
        _table: Box<[*const c_void]>,
        _env_slot: Box<*const c_void>,
        env: JniEnv,
        _invoke_table: Box<[*const c_void]>,
        _vm_slot: Box<*const c_void>,
        vm: JavaVm,
    }

    fn mock_jni() -> MockJni {
        let mut table = vec![std::ptr::null(); 233];
        table[6] = mock_find_class as *const () as *const c_void;
        table[16] = mock_exception_describe as *const () as *const c_void;
        table[33] = mock_get_method_id as *const () as *const c_void;
        table[36] = mock_call_object_method_a as *const () as *const c_void;
        table[167] = mock_new_string_utf as *const () as *const c_void;
        table[169] = mock_get_string_utf_chars as *const () as *const c_void;
        table[170] = mock_release_string_utf_chars as *const () as *const c_void;
        table[171] = mock_get_array_length as *const () as *const c_void;
        table[200] = mock_get_byte_array_region as *const () as *const c_void;
        table[228] = mock_exception_check as *const () as *const c_void;
        table[230] = mock_get_direct_buffer_address as *const () as *const c_void;
        let table = table.into_boxed_slice();
        let env_slot = Box::new(table.as_ptr() as *const c_void);
        let env = (&*env_slot) as *const *const c_void as JniEnv;

        let mut invoke_table = vec![std::ptr::null(); 8];
        invoke_table[6] = mock_get_env as *const () as *const c_void;
        let invoke_table = invoke_table.into_boxed_slice();
        let vm_slot = Box::new(invoke_table.as_ptr() as *const c_void);
        let vm = (&*vm_slot) as *const *const c_void as JavaVm;

        MOCK_ENV.with(|cell| *cell.borrow_mut() = env);

        MockJni {
            _table: table,
            _env_slot: env_slot,
            env,
            _invoke_table: invoke_table,
            _vm_slot: vm_slot,
            vm,
        }
    }

    #[test]
    fn jni_onload_and_library_queries_work() {
        let jni = mock_jni();
        unsafe {
            assert_eq!(JNI_OnLoad(jni.vm, null_mut()), JNI_VERSION_1_6);
            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegGetInputBufferPaddingSize(
                    jni.env,
                    null_mut(),
                ),
                64
            );

            let version = Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegGetVersion(
                jni.env,
                null_mut(),
            );
            assert_eq!(
                CStr::from_ptr(version.cast::<c_char>()).to_str().unwrap(),
                "Lavc60.3.100"
            );

            let has_aac = Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegHasDecoder(
                jni.env,
                null_mut(),
                c"aac".as_ptr() as JString,
            );
            assert_ne!(has_aac, 0);
            let has_vorbis = Java_androidx_media3_decoder_ffmpeg_FfmpegLibrary_ffmpegHasDecoder(
                jni.env,
                null_mut(),
                c"vorbis".as_ptr() as JString,
            );
            assert_eq!(has_vorbis, 0);
        }
    }

    #[test]
    fn decodes_pcm_mulaw_through_mock_jni() {
        let jni = mock_jni();
        unsafe {
            let mut input = [0xFFu8, 0x80u8, 0x00u8, 0x7Fu8];
            let mut output = [0u8; 256];
            let context = Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegInitialize(
                jni.env,
                null_mut(),
                c"pcm_mulaw".as_ptr() as JString,
                null_mut(),
                0,
                8000,
                1,
            );
            assert_ne!(context, 0);

            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetChannelCount(
                    jni.env,
                    null_mut(),
                    context,
                ),
                1
            );
            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetSampleRate(
                    jni.env,
                    null_mut(),
                    context,
                ),
                8000
            );

            let decoded = Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegDecode(
                jni.env,
                null_mut(),
                context,
                input.as_mut_ptr() as JObject,
                input.len() as JInt,
                1usize as JObject,
                output.as_mut_ptr() as JObject,
                output.len() as JInt,
            );
            // 4 mu-law bytes decode to 4 samples of PCM16 = 8 bytes.
            assert_eq!(decoded, 8);
            assert!(output[..8].iter().any(|b| *b != 0));

            // Non-TrueHD reset flushes in place and returns the same pointer.
            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegReset(
                    jni.env,
                    null_mut(),
                    context,
                    null_mut(),
                ),
                context
            );

            Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegRelease(
                jni.env,
                null_mut(),
                context,
            );
        }
    }

    #[test]
    fn decode_validates_arguments() {
        let jni = mock_jni();
        unsafe {
            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegDecode(
                    jni.env,
                    null_mut(),
                    0,
                    null_mut(),
                    0,
                    null_mut(),
                    null_mut(),
                    0,
                ),
                -1
            );
            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetChannelCount(
                    jni.env,
                    null_mut(),
                    0,
                ),
                -1
            );
            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegGetSampleRate(
                    jni.env,
                    null_mut(),
                    0,
                ),
                -1
            );
            assert_eq!(
                Java_androidx_media3_decoder_ffmpeg_FfmpegAudioDecoder_ffmpegReset(
                    jni.env,
                    null_mut(),
                    0,
                    null_mut(),
                ),
                0
            );
        }
    }
}
