//! Minimal JNI ABI bindings shared by the Rust native libraries.
//!
//! The crate deliberately has no dependencies and reimplements only the JNI
//! entry points used by `librvtv_secure.so` and `libffmpegJNI.so`. Slot
//! numbers follow the NDK `jni.h` (`JNINativeInterface` / `JNIInvokeInterface`)
//! tables, including the reserved leading slots.

#![allow(dead_code)]

use std::ffi::{c_char, c_void};

/// `JNIEnv*` as received by a native method: pointer to a slot that holds the
/// pointer to the `JNINativeInterface` function table.
pub type JniEnv = *mut *const c_void;

/// `JavaVM*` as received by `JNI_OnLoad`: pointer to a slot that holds the
/// pointer to the `JNIInvokeInterface` function table.
pub type JavaVm = *mut *const c_void;

pub type JBoolean = u8;
pub type JByte = i8;
pub type JChar = u16;
pub type JShort = i16;
pub type JInt = i32;
pub type JLong = i64;
pub type JFloat = f32;
pub type JDouble = f64;
pub type JSize = JInt;

pub type JObject = *mut c_void;
pub type JClass = *mut c_void;
pub type JString = *mut c_void;
pub type JArray = *mut c_void;
pub type JByteArray = *mut c_void;
pub type JMethodId = *mut c_void;
pub type JFieldId = *mut c_void;

pub const JNI_OK: JInt = 0;
pub const JNI_ERR: JInt = -1;
pub const JNI_VERSION_1_6: JInt = 0x0001_0006;
pub const JNI_TRUE: JBoolean = 1;
pub const JNI_FALSE: JBoolean = 0;

/// Arguments passed to the `Call*MethodA` JNI entry points.
#[repr(C)]
#[derive(Clone, Copy)]
pub union JValue {
    pub z: JBoolean,
    pub b: JByte,
    pub c: JChar,
    pub s: JShort,
    pub i: JInt,
    pub j: JLong,
    pub f: JFloat,
    pub d: JDouble,
    pub l: JObject,
}

impl JValue {
    #[inline]
    pub fn object(value: JObject) -> Self {
        Self { l: value }
    }

    #[inline]
    pub fn int(value: JInt) -> Self {
        Self { i: value }
    }
}

/// Reads slot `index` of the `JNINativeInterface` table behind `env`.
#[inline]
unsafe fn native_slot(env: JniEnv, index: usize) -> *const c_void {
    let table = *env as *const *const c_void;
    *table.add(index)
}

/// Reads slot `index` of the `JNIInvokeInterface` table behind `vm`.
#[inline]
unsafe fn invoke_slot(vm: JavaVm, index: usize) -> *const c_void {
    let table = *vm as *const *const c_void;
    *table.add(index)
}

// JNINativeInterface slot numbers (jni.h).
const SLOT_FIND_CLASS: usize = 6;
const SLOT_EXCEPTION_DESCRIBE: usize = 16;
const SLOT_GET_METHOD_ID: usize = 33;
const SLOT_CALL_OBJECT_METHOD_A: usize = 36;
const SLOT_NEW_STRING_UTF: usize = 167;
const SLOT_GET_STRING_UTF_CHARS: usize = 169;
const SLOT_RELEASE_STRING_UTF_CHARS: usize = 170;
const SLOT_GET_ARRAY_LENGTH: usize = 171;
const SLOT_GET_BYTE_ARRAY_REGION: usize = 200;
const SLOT_EXCEPTION_CHECK: usize = 228;
const SLOT_GET_DIRECT_BUFFER_ADDRESS: usize = 230;

// JNIInvokeInterface slot numbers (jni.h).
const SLOT_GET_ENV: usize = 6;

macro_rules! jni_native_fn {
    ($(#[$meta:meta])* $name:ident, $slot:expr, fn($($arg:ident: $arg_ty:ty),*) -> $ret:ty) => {
        $(#[$meta])*
        #[inline]
        pub unsafe fn $name(env: JniEnv, $($arg: $arg_ty),*) -> $ret {
            let function: unsafe extern "C" fn(JniEnv, $($arg_ty),*) -> $ret =
                std::mem::transmute(native_slot(env, $slot));
            function(env, $($arg),*)
        }
    };
    ($(#[$meta:meta])* $name:ident, $slot:expr, fn($($arg:ident: $arg_ty:ty),*)) => {
        $(#[$meta])*
        #[inline]
        pub unsafe fn $name(env: JniEnv, $($arg: $arg_ty),*) {
            let function: unsafe extern "C" fn(JniEnv, $($arg_ty),*) =
                std::mem::transmute(native_slot(env, $slot));
            function(env, $($arg),*)
        }
    };
}

jni_native_fn!(
    /// `JNIEnv->FindClass(env, name)`
    find_class,
    SLOT_FIND_CLASS,
    fn(name: *const c_char) -> JClass
);

jni_native_fn!(
    /// `JNIEnv->GetMethodID(env, clazz, name, signature)`
    get_method_id,
    SLOT_GET_METHOD_ID,
    fn(clazz: JClass, name: *const c_char, signature: *const c_char) -> JMethodId
);

jni_native_fn!(
    /// `JNIEnv->CallObjectMethodA(env, object, method, args)`
    call_object_method_a,
    SLOT_CALL_OBJECT_METHOD_A,
    fn(object: JObject, method: JMethodId, args: *const JValue) -> JObject
);

jni_native_fn!(
    /// `JNIEnv->ExceptionCheck(env)`
    exception_check,
    SLOT_EXCEPTION_CHECK,
    fn() -> JBoolean
);

jni_native_fn!(
    /// `JNIEnv->ExceptionDescribe(env)`
    exception_describe,
    SLOT_EXCEPTION_DESCRIBE,
    fn()
);

jni_native_fn!(
    /// `JNIEnv->NewStringUTF(env, utf)`
    new_string_utf,
    SLOT_NEW_STRING_UTF,
    fn(utf: *const c_char) -> JString
);

jni_native_fn!(
    /// `JNIEnv->GetStringUTFChars(env, string, isCopy)`
    get_string_utf_chars,
    SLOT_GET_STRING_UTF_CHARS,
    fn(string: JString, is_copy: *mut JBoolean) -> *const c_char
);

jni_native_fn!(
    /// `JNIEnv->ReleaseStringUTFChars(env, string, utf)`
    release_string_utf_chars,
    SLOT_RELEASE_STRING_UTF_CHARS,
    fn(string: JString, utf: *const c_char)
);

jni_native_fn!(
    /// `JNIEnv->GetArrayLength(env, array)`
    get_array_length,
    SLOT_GET_ARRAY_LENGTH,
    fn(array: JArray) -> JSize
);

jni_native_fn!(
    /// `JNIEnv->GetByteArrayRegion(env, array, start, len, buf)`
    get_byte_array_region,
    SLOT_GET_BYTE_ARRAY_REGION,
    fn(array: JByteArray, start: JSize, len: JSize, buf: *mut JByte)
);

jni_native_fn!(
    /// `JNIEnv->GetDirectBufferAddress(env, buffer)`
    get_direct_buffer_address,
    SLOT_GET_DIRECT_BUFFER_ADDRESS,
    fn(buffer: JObject) -> *mut c_void
);

/// Invokes `JavaVM->GetEnv(vm, &env, version)`.
///
/// Returns the `JNIEnv*` on success or the JNI error code reported by the VM.
#[inline]
pub unsafe fn get_env(vm: JavaVm, version: JInt) -> Result<JniEnv, JInt> {
    let function: unsafe extern "C" fn(JavaVm, *mut *mut c_void, JInt) -> JInt =
        std::mem::transmute(invoke_slot(vm, SLOT_GET_ENV));
    let mut env: JniEnv = std::ptr::null_mut();
    let result = function(vm, (&mut env as *mut JniEnv).cast::<*mut c_void>(), version);
    if result == JNI_OK {
        Ok(env)
    } else {
        Err(result)
    }
}
