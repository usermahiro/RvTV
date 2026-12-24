//! Pure Rust reimplementation of the original `librvtv_secure.so`.
//!
//! The original library was a C++ JNI shim with three exported methods on
//! `com.rvtv.NativeBridge`:
//!
//! * `getKeyPartA()Ljava/lang/String;`
//! * `verifyCertHash(Ljava/lang/String;)I`
//! * `getCertHashHex(I)Ljava/lang/String;`
//!
//! All three perform the same `/proc/self/status` `TracerPid` check. If a
//! tracer is attached, `getKeyPartA` and `getCertHashHex` return an empty
//! string and `verifyCertHash` returns `0`. Otherwise:
//!
//! * `getKeyPartA` returns the 32-character key part A;
//! * `verifyCertHash` returns `1` for the signer SHA-256, `2` for the secondary
//!   pinned SHA-256, or `0` if neither matches;
//! * `getCertHashHex(1)` returns the signer SHA-256 and `getCertHashHex(2)`
//!   returns the secondary pinned SHA-256; any other argument returns `""`.
//!
//! The original binary was built against a statically linked libc++ and
//! exported hundreds of unrelated C++ symbols. This crate has no dependencies
//! beyond the tiny local JNI ABI crate and exports only the original JNI entry
//! points.

use std::ffi::{c_char, c_int, CStr};

use rvtv_jni::{
    get_string_utf_chars, new_string_utf, release_string_utf_chars, JInt, JObject, JString, JniEnv,
};

/// Key part A returned by `getKeyPartA` when no debugger is detected.
///
/// Extracted from the encrypted/obfuscated table in the original `.so`.
pub const KEY_PART_A: &str = "Y_y7G1R078LcGo1kIVGd2IFP3LGna1MI";
const KEY_PART_A_C: &CStr = c"Y_y7G1R078LcGo1kIVGd2IFP3LGna1MI";

/// Signer certificate SHA-256 of the original RvTV 1.1.11 APK.
pub const CERT_HASH_SIGNER: &str =
    "d14d3e59049e1ee4e5665cb54ee7c55a48089955e5c92ccf1e20c3d983e7429a";
const CERT_HASH_SIGNER_C: &CStr =
    c"d14d3e59049e1ee4e5665cb54ee7c55a48089955e5c92ccf1e20c3d983e7429a";

/// Secondary pinned certificate SHA-256 embedded in the original `.so`.
pub const CERT_HASH_SECONDARY: &str =
    "00db4f2469ffa42582bfad4391de8fa1fbaeb8ce13148031e297b56b605e75bd";
const CERT_HASH_SECONDARY_C: &CStr =
    c"00db4f2469ffa42582bfad4391de8fa1fbaeb8ce13148031e297b56b605e75bd";

/// Returns `true` when `/proc/self/status` contains a `TracerPid:` line whose
/// value is not zero.
///
/// This mirrors the original implementation: open failure, a missing
/// `TracerPid:` line, or an unparsable value all count as "not traced". The
/// file is handled as bytes, like the C `fopen`/`fgets` code, so a non-UTF-8
/// byte elsewhere in `/proc/self/status` cannot disable the check.
pub fn is_debugger_attached() -> bool {
    let Ok(contents) = std::fs::read("/proc/self/status") else {
        return false;
    };

    for line in contents.split(|byte| *byte == b'\n') {
        if let Some(rest) = line.strip_prefix(b"TracerPid:") {
            return atoi_bytes(rest) != 0;
        }
    }
    false
}

/// Small `atoi`-compatible parser matching the C `atoi(line + 10)` call in the
/// original binary.
fn atoi_bytes(bytes: &[u8]) -> i32 {
    let mut i = 0;

    // Skip ASCII whitespace and leading NUL bytes, as atoi does.
    while i < bytes.len() && bytes[i].is_ascii_whitespace() {
        i += 1;
    }

    let mut negative = false;
    if i < bytes.len() && (bytes[i] == b'+' || bytes[i] == b'-') {
        negative = bytes[i] == b'-';
        i += 1;
    }

    let mut value: i64 = 0;
    while i < bytes.len() && bytes[i].is_ascii_digit() {
        value = value
            .saturating_mul(10)
            .saturating_add((bytes[i] - b'0') as i64);
        i += 1;
    }

    let value = if negative { -value } else { value };
    value as i32
}

/// Pure function backing `getKeyPartA`.
pub fn key_part_a(traced: bool) -> &'static str {
    if traced {
        ""
    } else {
        KEY_PART_A
    }
}

/// Pure function backing `verifyCertHash`.
pub fn verify_cert_hash(hash: &str, traced: bool) -> i32 {
    if traced {
        return 0;
    }
    if hash == CERT_HASH_SIGNER {
        1
    } else if hash == CERT_HASH_SECONDARY {
        2
    } else {
        0
    }
}

/// Pure function backing `getCertHashHex`.
pub fn cert_hash_hex(which: i32, traced: bool) -> &'static str {
    if traced {
        return "";
    }
    match which {
        1 => CERT_HASH_SIGNER,
        2 => CERT_HASH_SECONDARY,
        _ => "",
    }
}

#[no_mangle]
pub unsafe extern "C" fn Java_com_rvtv_NativeBridge_getKeyPartA(
    env: JniEnv,
    _class: JObject,
) -> JString {
    if is_debugger_attached() {
        new_string_utf(env, c"".as_ptr())
    } else {
        new_string_utf(env, KEY_PART_A_C.as_ptr())
    }
}

#[no_mangle]
pub unsafe extern "C" fn Java_com_rvtv_NativeBridge_verifyCertHash(
    env: JniEnv,
    _class: JObject,
    hash: JString,
) -> JInt {
    if hash.is_null() || is_debugger_attached() {
        return 0;
    }

    let chars = get_string_utf_chars(env, hash, std::ptr::null_mut());
    if chars.is_null() {
        return 0;
    }

    // Compare raw bytes like the original strcmp-based implementation.
    let value = CStr::from_ptr(chars).to_bytes();
    let matched = if value == CERT_HASH_SIGNER_C.to_bytes() {
        1
    } else if value == CERT_HASH_SECONDARY_C.to_bytes() {
        2
    } else {
        0
    };

    release_string_utf_chars(env, hash, chars);
    matched
}

#[no_mangle]
pub unsafe extern "C" fn Java_com_rvtv_NativeBridge_getCertHashHex(
    env: JniEnv,
    _class: JObject,
    which: JInt,
) -> JString {
    if is_debugger_attached() {
        return new_string_utf(env, c"".as_ptr());
    }

    let value = match which {
        1 => CERT_HASH_SIGNER_C,
        2 => CERT_HASH_SECONDARY_C,
        _ => c"",
    };
    new_string_utf(env, value.as_ptr())
}

// Keep the C ABI types referenced so the exported signatures stay explicit.
const _: Option<unsafe extern "C" fn(JniEnv, JObject) -> JString> =
    Some(Java_com_rvtv_NativeBridge_getKeyPartA);
const _: Option<unsafe extern "C" fn(JniEnv, JObject, JString) -> c_int> =
    Some(Java_com_rvtv_NativeBridge_verifyCertHash);
const _: Option<unsafe extern "C" fn(JniEnv, JObject, c_int) -> JString> =
    Some(Java_com_rvtv_NativeBridge_getCertHashHex);
const _: Option<*const c_char> = Some(KEY_PART_A_C.as_ptr());

#[cfg(test)]
mod tests {
    use super::*;
    use rvtv_jni::JniEnv;
    use std::ffi::{c_void, CStr};
    use std::sync::atomic::{AtomicUsize, Ordering};

    #[test]
    fn key_part_a_is_32_chars_and_matches_c_literal() {
        assert_eq!(KEY_PART_A.len(), 32);
        assert_eq!(KEY_PART_A_C.to_str().unwrap(), KEY_PART_A);
        assert_eq!(key_part_a(false), KEY_PART_A);
        assert_eq!(key_part_a(true), "");
    }

    #[test]
    fn verifies_both_embedded_hashes() {
        assert_eq!(verify_cert_hash(CERT_HASH_SIGNER, false), 1);
        assert_eq!(verify_cert_hash(CERT_HASH_SECONDARY, false), 2);
        assert_eq!(verify_cert_hash("deadbeef", false), 0);
        assert_eq!(verify_cert_hash(CERT_HASH_SIGNER, true), 0);
        assert_eq!(CERT_HASH_SIGNER_C.to_str().unwrap(), CERT_HASH_SIGNER);
        assert_eq!(CERT_HASH_SECONDARY_C.to_str().unwrap(), CERT_HASH_SECONDARY);
    }

    #[test]
    fn exposes_cert_hash_by_index() {
        assert_eq!(cert_hash_hex(1, false), CERT_HASH_SIGNER);
        assert_eq!(cert_hash_hex(2, false), CERT_HASH_SECONDARY);
        assert_eq!(cert_hash_hex(-1, false), "");
        assert_eq!(cert_hash_hex(0, false), "");
        assert_eq!(cert_hash_hex(3, false), "");
        assert_eq!(cert_hash_hex(1, true), "");
        assert_eq!(cert_hash_hex(2, true), "");
    }

    #[test]
    fn atoi_matches_c_semantics() {
        assert_eq!(atoi_bytes(b"\t0\n"), 0);
        assert_eq!(atoi_bytes(b" 1234\n"), 1234);
        assert_eq!(atoi_bytes(b"+42"), 42);
        assert_eq!(atoi_bytes(b"-7"), -7);
        assert_eq!(atoi_bytes(b"abc"), 0);
        assert_eq!(atoi_bytes(b""), 0);
        assert_eq!(atoi_bytes(b"   \t 0 "), 0);
    }

    #[test]
    fn hashes_are_64_hex_chars() {
        assert_eq!(CERT_HASH_SIGNER.len(), 64);
        assert_eq!(CERT_HASH_SECONDARY.len(), 64);
        assert!(CERT_HASH_SIGNER.bytes().all(|b| b.is_ascii_hexdigit()));
        assert!(CERT_HASH_SECONDARY.bytes().all(|b| b.is_ascii_hexdigit()));
    }

    // ---------------------------------------------------------------------
    // Mock-JNI tests: check table slot dispatch and JNI call ordering.
    // ---------------------------------------------------------------------

    static RELEASE_COUNT: AtomicUsize = AtomicUsize::new(0);

    unsafe extern "C" fn mock_new_string_utf(_env: JniEnv, utf: *const c_char) -> JString {
        // Handles are opaque to the library; return the static C string
        // pointer itself so the test can inspect what was passed.
        utf as JString
    }

    unsafe extern "C" fn mock_get_string_utf_chars(
        _env: JniEnv,
        string: JString,
        _is_copy: *mut u8,
    ) -> *const c_char {
        string as *const c_char
    }

    unsafe extern "C" fn mock_release_string_utf_chars(
        _env: JniEnv,
        _string: JString,
        _utf: *const c_char,
    ) {
        RELEASE_COUNT.fetch_add(1, Ordering::SeqCst);
    }

    fn mock_env() -> (Vec<*const c_void>, JniEnv) {
        use rvtv_jni::JniEnv as Env;

        let mut table = vec![std::ptr::null(); 233];
        table[167] = mock_new_string_utf as *const () as *const c_void;
        table[169] = mock_get_string_utf_chars as *const () as *const c_void;
        table[170] = mock_release_string_utf_chars as *const () as *const c_void;

        // Leak a one-pointer slot holding the table address. JniEnv points to
        // that slot, matching the native-method ABI.
        let slot = Box::leak(Box::new(table.as_ptr() as *const c_void));
        let env: Env = (&mut *slot) as *mut *const c_void;
        (table, env)
    }

    unsafe fn jstring_text(handle: JString) -> &'static str {
        CStr::from_ptr(handle.cast::<c_char>()).to_str().unwrap()
    }

    #[test]
    fn jni_exports_dispatch_through_env_table() {
        if is_debugger_attached() {
            // Cannot assert untraced outputs when the test process itself is
            // being traced.
            return;
        }

        let (_table, env) = mock_env();
        unsafe {
            let key = Java_com_rvtv_NativeBridge_getKeyPartA(env, std::ptr::null_mut());
            assert_eq!(jstring_text(key), KEY_PART_A);

            let signer = Java_com_rvtv_NativeBridge_getCertHashHex(env, std::ptr::null_mut(), 1);
            assert_eq!(jstring_text(signer), CERT_HASH_SIGNER);

            let secondary = Java_com_rvtv_NativeBridge_getCertHashHex(env, std::ptr::null_mut(), 2);
            assert_eq!(jstring_text(secondary), CERT_HASH_SECONDARY);

            let unknown = Java_com_rvtv_NativeBridge_getCertHashHex(env, std::ptr::null_mut(), 99);
            assert_eq!(jstring_text(unknown), "");

            let before = RELEASE_COUNT.load(Ordering::SeqCst);
            let signer_string = CERT_HASH_SIGNER_C.as_ptr() as JString;
            let matched =
                Java_com_rvtv_NativeBridge_verifyCertHash(env, std::ptr::null_mut(), signer_string);
            assert_eq!(matched, 1);
            assert_eq!(RELEASE_COUNT.load(Ordering::SeqCst), before + 1);

            let secondary_string = CERT_HASH_SECONDARY_C.as_ptr() as JString;
            let matched = Java_com_rvtv_NativeBridge_verifyCertHash(
                env,
                std::ptr::null_mut(),
                secondary_string,
            );
            assert_eq!(matched, 2);
            assert_eq!(RELEASE_COUNT.load(Ordering::SeqCst), before + 2);

            let bogus = c"deadbeef".as_ptr() as JString;
            let matched =
                Java_com_rvtv_NativeBridge_verifyCertHash(env, std::ptr::null_mut(), bogus);
            assert_eq!(matched, 0);
            assert_eq!(RELEASE_COUNT.load(Ordering::SeqCst), before + 3);

            let matched = Java_com_rvtv_NativeBridge_verifyCertHash(
                env,
                std::ptr::null_mut(),
                std::ptr::null_mut(),
            );
            assert_eq!(matched, 0);
            assert_eq!(RELEASE_COUNT.load(Ordering::SeqCst), before + 3);
        }
    }
}
