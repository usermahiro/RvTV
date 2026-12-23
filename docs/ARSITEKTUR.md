# Arsitektur Aplikasi

Dokumen ini memetakan komponen utama `com.ion.tv` hasil reverse engineering dari `ion-tv-1.1.11.apk`.

## 1. Peta Komponen Android

| Komponen | Kelas | Peran |
|---|---|---|
| Application | `com.ion.tv.IonApplication` | Inisialisasi global, helper WebView, penanganan uncaught exception (restart ke Splash), pembersihan memori Glide. |
| Launcher Activity | `com.ion.tv.SplashActivity` | Menampilkan `file:///android_asset/splash.html` di WebView, cek koneksi, deteksi VPN/proxy, fallback ke `MainActivity`. |
| Leanback alias | `com.ion.tv.TvLauncherActivity` | `activity-alias` → `SplashActivity` dengan intent filter `LEANBACK_LAUNCHER`. |
| Activity utama | `com.ion.tv.MainActivity` | Player TV, manajemen channel/kategori/server, pengaturan kualitas/audio/subtitle, dialog, PiP, update. |
| FCM Service | `com.ion.tv.MyFirebaseMessagingService` | Menerima push notification; channel default `ion_tv_notifications`. |
| JNI Bridge | `com.ion.tv.NativeBridge` | Memanggil fungsi native (`getKeyPartA`, `getCertHashHex`, `verifyCertHash`). |
| FileProvider | `androidx.core.content.FileProvider` | Authority `com.ion.tv.fileprovider`, dipakai untuk memasang APK update. |

Komponen library yang ditambahkan manifest merger (Firebase provider/service, WorkManager, profileinstaller, dsb.) sengaja **tidak** ditulis ulang di `AndroidManifest.xml` repo ini karena akan ditambahkan otomatis oleh manifest merger saat dependency dipasang.

## 2. Alur Startup

```text
Launcher
  └─ SplashActivity
       ├─ WebView load assets/splash.html
       ├─ JS bridge "Android":
       │    ├─ getDeviceLanguage() → "id"/"en"
       │    ├─ onLoadingComplete() → lanjut ke MainActivity
       │    └─ retryConnection() → ulangi pengecekan
       ├─ cek koneksi (ConnectivityManager)
       ├─ cek VPN/proxy → showVpnWarningDialog() (MaterialAlertDialog)
       ├─ preload / verifikasi remote (Firebase / HTTP)
       ├─ fallback timer 25 dtk → tampilkan error
       └─ navigateToMain() → MainActivity
```

## 3. MainActivity

`MainActivity` adalah kelas terbesar (lebih dari 400 method di bytecode) yang menangani:

- **Player**: `PlayerView` (Media3) + `ExoPlayer`, `HlsMediaSource`, `DefaultMediaSourceFactory`, `OkHttpDataSource`, DRM (`DefaultDrmSessionManager`, `HttpMediaDrmCallback`, `FrameworkMediaDrm`).
- **Channel drawer** (kiri): header logo + tombol kategori + power; chip kategori horizontal; chip server; `ListView` channel dengan `SwipeRefreshLayout`; tombol reload playlist offline; tombol komunitas/Saweria + banner.
- **Settings drawer** (kanan): tab Quality/Server/Audio/Subtitle; `RecyclerView` opsi; panel kualitas cepat (`qualityPanel`); info channel (`channelInfoBadge`).
- **Overlay player**: top bar (back, nama channel, volume, kualitas, PiP, lock), bottom bar (aspect, prev, play/pause, next, fullscreen, playlist), HUD brightness & volume, error state dengan tombol reload/next, indikator channel prev/current/next, status bar jaringan, D-pad guide.
- **Dialog**: about, announcement, categories, exit, promo, tv startup, update; semuanya di-inflate manual dengan `Theme.NerbyTV.Dialog`.
- **Remote Config**: `latest_version_code`, `latest_version_name`, `update_url`, `update_force`, `update_release_notes`, `tv_startup_dialog_*`, `tv_banner_*`, `mobile_startup_dialog_*`.
- **Update APK**: unduh ke cache, lalu instal via `FileProvider` (`nerbytv-update.apk`).

## 4. Interaksi dengan Backend

```text
Remote Config / portal API
        │  JSON: playlist_url, key_part_b, key_version,
        │        drm_base_url, playlist_token, session_url
        ▼
NativeBridge.getKeyPartA() ──┐
                             ├─ SHA-256(partA + partB + key_version + packageName)
                             ▼
                 AES-GCM decrypt playlist/session
                             ▼
                 Media3 HLS + DRM playback
```

Endpoint yang teridentifikasi di kode: `view.php`, `session.php`, `portal.php`, `style.php`, `timeshift.php`, `index.drm.php`, serta `https://www.youtube.com/youtubei/v1/player?key=` untuk solver PoToken.

## 5. Assets & Native

| Path | Fungsi |
|---|---|
| `assets/splash.html` | UI splash WebView (di-redesign M3 Expressive). |
| `assets/logo.png`, `logo_transparent.png` | Logo splash. |
| `assets/nsigsolver/*` | JS solver (meriyah, astring, transform) untuk signature/NSIG. |
| `assets/potokennp2/*` | Halaman PoToken (WebView/JS). |
| `assets/dexopt/baseline.prof*` | Baseline profile. |
| `jniLibs/<abi>/libiontv_secure.so` | Fungsi kriptografi/verifikasi sertifikat native. |
| `jniLibs/<abi>/libffmpegJNI.so` | Jembatan FFmpeg JNI. |

ABI yang didukung: `arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64`.

## 6. Struktur Sumber

Seluruh kelas aplikasi berada di `app/src/main/java/com/ion/tv/`:

- Kelas bernama jelas: `MainActivity`, `SplashActivity`, `IonApplication`, `NativeBridge`, `MyFirebaseMessagingService`.
- Kelas ter-obfuscate R8: `a0`, `b1`, `i4`, `k4`, `o4`, `v4`, dst. (termasuk hasil inline Kotlin stdlib dan helper UI).
- Synthetic/anonymous class kecil (`c0`, `d0`, `e0`, …) tidak selalu dihasilkan oleh jadx mode `--single-class` (`DONT_GENERATE`) dan sebagian digabung sebagai lambda di kelas induk.

Catatan: superclass `MainActivity`/`SplashActivity` adalah `f.o` (kelas hasil repackaging di luar paket `com.ion.tv`), sehingga sumber ini tidak berdiri sendiri tanpa deobfuscation lanjutan.
