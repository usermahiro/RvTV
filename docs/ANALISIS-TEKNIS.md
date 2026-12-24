# Analisis Teknis

Ringkasan temuan dari `ion-tv-1.1.11.apk` (SHA-256 sertifikat penanda tangan: `d14d3e59049e1ee4e5665cb54ee7c55a48089955e5c92ccf1e20c3d983e7429a`).

> Proyek ini di-rebrand menjadi **RvTV** (`com.rvtv`). Identitas APK asli di bawah dipertahankan sebagai catatan riset; implementasi di repo memakai nama RvTV.

## 1. Identitas APK

| Field | Nilai |
|---|---|
| Package | `com.ion.tv` |
| versionName / versionCode | `1.1.11` / `22` |
| minSdk / targetSdk / compileSdk | 24 / 34 / 35 |
| Signer | `CN=IonTV, OU=NerbyTV, O=Nerby, L=Jakarta, ST=DKI, C=ID` |
| Dex | 1 file `classes.dex` (aplikasi + library ter-obfuscate) |
| Native | 4 ABI (`arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64`) |

## 2. Permission & Fitur

| Permission | Alasan |
|---|---|
| `INTERNET`, `ACCESS_NETWORK_STATE` | Streaming & pengecekan koneksi. |
| `POST_NOTIFICATIONS` | Notifikasi FCM (Android 13+). |
| `REQUEST_INSTALL_PACKAGES` | Memasang APK pembaruan yang diunduh. |
| `WAKE_LOCK` | Menjaga layar/streaming tetap aktif. |
| `com.google.android.c2dm.permission.RECEIVE` | Firebase Messaging. |
| `AD_ID`, `ACCESS_ADSERVICES_*`, `BIND_GET_INSTALL_REFERRER_SERVICE` | Analytics/attribution dari library Google. |

`uses-feature`: `android.software.leanback` (required=false), `android.hardware.touchscreen` (required=false) → mendukung HP dan Android TV.

## 3. Keamanan Jaringan

- `usesCleartextTraffic="true"` di manifest — mengizinkan HTTP polos secara global. Catatan: sebaiknya dimatikan untuk produksi.
- `network_security_config.xml`:
  - `domain-config` dengan `cleartextTrafficPermitted="false"` untuk: `nerby-tv.web.app`, `firebaseremoteconfig.googleapis.com`, `firebasestorage.googleapis.com`, `fcm.googleapis.com`, `firebase.googleapis.com`, `raw.githubusercontent.com`.
  - Trust anchor tambahan: `@raw/isrg_root_x1` (sertifikat ISRG Root X1 untuk kompatibilitas perangkat lama).
  - `base-config` masih mengizinkan cleartext.

## 4. Native Bridge & Anti-Tamper

`libiontv_secure.so` (pengganti Rust: `librvtv_secure.so`) asli mengekspor JNI untuk `com.ion.tv.NativeBridge` (di repo: `com.rvtv.NativeBridge`):

- `getKeyPartA()` — mengembalikan potongan kunci 32 karakter `Y_y7G1R078LcGo1kIVGd2IFP3LGna1MI` saat proses tidak di-trace; mengembalikan string kosong jika `TracerPid` pada `/proc/self/status` tidak nol. Nilai `abcee4fbc68e56a6` yang muncul di beberapa analisis awal adalah nilai decoy dan **tidak pernah** dikembalikan oleh implementasi asli.
- `verifyCertHash(String)` — `0` untuk `null`/debugger/hash tak dikenal, `1` untuk SHA-256 penanda tangan asli, `2` untuk SHA-256 pin sekunder.
- `getCertHashHex(int)` — `1` → SHA-256 penanda tangan (`d14d3e59…7429a`), `2` → SHA-256 pin sekunder (`00db4f24…e75bd`), indeks lain atau debugger → string kosong.

Pemeriksaan anti-debug membaca `/proc/self/status` (`TracerPid`) pada ketiga entry point.

`libffmpegJNI.so` menjembatani extension FFmpeg Media3 (`androidx.media3.decoder.ffmpeg.FfmpegLibrary` dan `FfmpegAudioDecoder`): versi library, padding buffer input, ketersediaan decoder, inisialisasi/decode/reset/release konteks `AVCodecContext`, serta channel count/sample rate.

### Rewrite native dalam Rust

Kedua library native asli telah dianalisis dan diganti implementasi Rust di `native/`:

- `native/rvtv-secure` (`librvtv_secure.so`) — implementasi Rust murni (tanpa dependensi selain crate JNI lokal `native/rvtv-jni`) yang mempertahankan semantik dan nama export JNI untuk `com.rvtv.NativeBridge` (`Java_com_rvtv_NativeBridge_*`). Hanya tiga entry point JNI yang diekspor.
- `native/ffmpeg-jni` (`libffmpegJNI.so`) — bridge JNI Rust yang mengikuti `ffmpeg_jni.cc` Media3 1.5.1 (termasuk `JNI_OnLoad`, cache method `growOutputBuffer`, dan alur resampling). Decoding audio tetap memakai FFmpeg 6.0 C (`libavcodec`, `libavutil`, `libswresample`) yang di-link statis ke dalam `.so`; FFmpeg sendiri bukan bagian yang ditulis ulang.
- Decoder yang diaktifkan sama dengan APK asli: AAC, MP1/MP2/MP3, AC-3, E-AC-3, DTS, TrueHD/MLP, FLAC, ALAC, PCM mu-law, dan PCM A-law.
- Script build reproduksibel ada di `scripts/build-ffmpeg.sh` dan `scripts/build-native.sh`; binary `.so` tidak di-commit dan dibangun otomatis oleh `.github/workflows/build.yml`.

## 5. Kriptografi & Protokol

- Playlist dan session dienkripsi **AES-GCM**.
- Kunci = `SHA-256(NativeBridge.getKeyPartA() + key_part_b + key_version + packageName)`.
- Konfigurasi remote (JSON) memuat field: `playlist_url`, `key_part_b`, `key_version`, `drm_base_url`, `playlist_token`, `session_url`.
- Endpoint yang muncul di kode: `view.php`, `session.php`, `portal.php`, `style.php`, `timeshift.php`, `index.drm.php`.
- URL lain: `https://www.youtube.com/youtubei/v1/player?key=`, `https://saweria.co/iontv`, `https://t.me/ion_tv`.
- Update APK disimpan sebagai `rvtv-update.apk` dan dipasang via `FileProvider`.

## 6. Firebase

| Item | Nilai |
|---|---|
| Project ID | `ion-tv-99e5c` |
| Sender ID | `201049816903` |
| App ID | `1:201049816903:android:ee85988752301b0c02d662` |
| Storage bucket | `ion-tv-99e5c.firebasestorage.app` |
| API key | `AIzaSyBJc4H3MOVYdL03X6flDVuPNwcuMQ1R3jY` |
| Notification channel | `ion_tv_notifications` (repo: `rvtv_notifications`) |

Remote Config key yang dipakai:

- Update: `latest_version_code`, `latest_version_name`, `update_url`, `update_force`, `update_release_notes`.
- Dialog startup TV: `tv_startup_dialog_*`.
- Banner TV: `tv_banner_*`.
- Dialog startup mobile: `mobile_startup_dialog_btn1_text`, `mobile_startup_dialog_btn1_url`, `mobile_startup_dialog_btn2_text`, `mobile_startup_dialog_btn2_url`, `mobile_startup_dialog_*`.

> API key dan konfigurasi di atas adalah milik APK asli dan hanya untuk dokumentasi riset. Jangan dipakai ulang di aplikasi produksi.

## 7. Assets WebView

| Asset | Isi |
|---|---|
| `splash.html` | Splash screen (di-redesign). Bridge JS `Android` dengan method `getDeviceLanguage`, `onLoadingComplete`, `retryConnection`. |
| `nsigsolver/` | Solver JS (meriyah, astring, es5transform, polyfill, `solver.html`) untuk signature YouTube. |
| `potokennp2/` | `po_token.html`, `po_token2.html` (+ subfolder `v8`) untuk PoToken. |
| `dexopt/` | Baseline profile. |

## 8. Sumber Sumber Daya Aplikasi

- 14 layout milik app (`activity_main`, `custom_dialog`, `dialog_about`, `dialog_announcement`, `dialog_categories`, `dialog_exit`, `dialog_promo`, `dialog_tv_startup`, `dialog_update`, `item_category_chip`, `item_category_dialog`, `item_channel`, `item_setting_option`, `layout_dpad_guide`).
- 150 ID view + `pulse_stroke` yang direferensikan dari kode/smali (`values/ids.xml`).
- 122 string aplikasi + string Firebase di `values/strings.xml`.
- Drawable/ikon aplikasi di `res/drawable/`; ikon peluncur di `res/mipmap-*`.

## 9. Catatan Keamanan & Privasi

- Aplikasi memuat konten dari server pihak ketiga yang tidak diverifikasi selain pin sertifikat untuk update/verifikasi.
- `usesCleartextTraffic="true"` berisiko bila ada endpoint HTTP.
- Kemampuan memasang APK (`REQUEST_INSTALL_PACKAGES`) adalah vektor risiko jika URL update dibajak; pastikan `update_url` selalu HTTPS dan terverifikasi.
- API key Firebase bersifat publik di APK; batasi dengan App Check / Security Rules di sisi Firebase.
- Kemampuan instal APK + anti-debug + verifikasi sertifikat menunjukkan perlindungan terhadap modifikasi, tetapi bukan jaminan keamanan penuh.
