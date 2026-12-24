# RvTV — Reverse Engineering & Material 3 Expressive Redesign

**Maintainer:** [@usermahiro](https://github.com/usermahiro)

Repositori ini adalah hasil *reverse engineering* dari `ion-tv-1.1.11.apk` (paket asli `com.ion.tv`, versionCode 22, versionName 1.1.11) yang di-rebrand menjadi **RvTV** (`com.rvtv`) dan disusun ulang menjadi struktur proyek Android yang rapi, **beserta redesign UI menyeluruh menggunakan Material Design 3 Expressive** tanpa mengubah ID view, tipe widget, maupun alur fungsional aplikasi.

> **Status:** sumber Java hasil dekompilasi bersifat *read-only reference*; native library dibangun dari source Rust + FFmpeg lewat CI. Lihat [Catatan Build](#catatan-build) sebelum mencoba mengompilasi.

---

## Daftar Isi

- [Ringkasan Aplikasi](#ringkasan-aplikasi)
- [Struktur Repositori](#struktur-repositori)
- [Arsitektur & Alur Aplikasi](#arsitektur--alur-aplikasi)
- [Redesign Material 3 Expressive](#redesign-material-3-expressive)
- [Analisis Teknis Singkat](#analisis-teknis-singkat)
- [Catatan Build](#catatan-build)
- [Dokumentasi Lain](#dokumentasi-lain)
- [Disclaimer](#disclaimer)
- [Lisensi & Atribusi](#lisensi--atribusi)

---

## Ringkasan Aplikasi

| Item | Nilai |
|---|---|
| Nama aplikasi | **RvTV** |
| Package | `com.rvtv` (asli `com.ion.tv`) |
| Versi | `1.1.11` (versionCode `22`) |
| minSdk / targetSdk / compileSdk | 24 / 34 / 35 |
| Bahasa utama | Java (hasil dekompilasi dari Kotlin + R8) |
| Launcher | `SplashActivity` (+ alias Leanback `TvLauncherActivity`) |
| Activity utama | `MainActivity` (player TV, drawer channel, panel pengaturan) |
| Backend | Firebase (Remote Config, FCM, Analytics, Performance, Storage) |
| Player | AndroidX Media3 / ExoPlayer (HLS + DRM) |
| Native | `librvtv_secure.so`, `libffmpegJNI.so` (dibangun dari source Rust + FFmpeg, 4 ABI) |
| Tema hasil redesign | `Theme.RvTV` → parent `Theme.Material3Expressive.Dark.NoActionBar` |

Fitur utama yang dipertahankan:

- Splash screen berbasis WebView (`assets/splash.html`) dengan pengecekan koneksi & VPN/proxy.
- Daftar channel per kategori, pencarian/pemilihan kategori, multiple server.
- Pemutaran HLS dengan kualitas/audio/subtitle/server selector, PiP, lock control, aspect ratio.
- Indikator zapping channel (prev / current / next), EPG badge, HUD brightness & volume.
- Dialog promo, pengumuman, kategori, exit, about, dan update (Remote Config + unduh APK).
- Notifikasi FCM dan pembaruan versi dari Remote Config.
- Kontrol D-pad untuk Android TV.

---

## Struktur Repositori

```text
RvTV/
├── .github/workflows/
│   └── build.yml                        # CI: build FFmpeg + Rust + test + APK
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml          # manifest bersih (hanya komponen milik app)
│       ├── assets/                      # splash.html, logo, JS solver, baseline profile
│       ├── java/com/rvtv/               # sumber Java hasil dekompilasi (referensi)
│       └── res/
│           ├── anim/                    # animasi dialog M3 Expressive
│           ├── color/                   # color state lists (chip)
│           ├── drawable/                # ikon + drawable M3 Expressive baru
│           ├── layout/                  # 14 layout aplikasi (di-redesign)
│           ├── mipmap-*/                # ikon launcher
│           ├── raw/                     # CA ISRG Root X1
│           ├── values/                  # colors, dimens, ids, strings, styles, themes
│           └── xml/                     # file_paths, network_security_config
├── docs/
│   ├── ANALISIS-TEKNIS.md
│   ├── ARSITEKTUR.md
│   └── REDESIGN-M3-EXPESSIVE.md
├── native/                              # Cargo workspace rewrite native
│   ├── rvtv-jni/                        # binding JNI minimal tanpa dependensi
│   ├── rvtv-secure/                     # pengganti librvtv_secure.so
│   └── ffmpeg-jni/                      # pengganti libffmpegJNI.so
├── scripts/
│   ├── build-ffmpeg.sh                  # build FFmpeg 6.0 statis per ABI
│   └── build-native.sh                  # build Rust + pasang ke jniLibs
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
├── .gitignore
└── README.md
```

Yang **tidak** disertakan: binary prebuilt (tidak ada `.so` yang di-commit; `jniLibs/` dibangun dari source Rust oleh CI/script), sumber library pihak ketiga hasil dekompilasi (AndroidX, Firebase, Media3, Glide, dll.), dan resource gabungan dari manifest merger. Hanya source `com.rvtv` dan resource milik aplikasi yang masuk ke repo.

---

## Arsitektur & Alur Aplikasi

```text
SplashActivity (WebView + JS bridge "Android")
        │  cek jaringan, deteksi VPN/proxy, animasi loading
        ▼
MainActivity (extends AppCompatActivity)
        ├── Media3/ExoPlayer + HlsMediaSource + OkHttpDataSource
        ├── DRM (DefaultDrmSessionManager / HttpMediaDrmCallback)
        ├── channel drawer (ListView) + settings drawer (RecyclerView)
        ├── dialog: promo, announcement, categories, exit, about, update
        └── Remote Config: versi terbaru, update APK, dialog startup
        │
RvTVApplication ──► Crash handler + Glide memory trim
NativeBridge ────► JNI: getKeyPartA, getCertHashHex, verifyCertHash
MyFirebaseMessagingService ──► notifikasi FCM (channel rvtv_notifications)
```

Detail lengkap ada di [`docs/ARSITEKTUR.md`](docs/ARSITEKTUR.md).

---

## Redesign Material 3 Expressive

Redesign dilakukan **sepenuhnya di layer resource + konstanta warna di Java**, sehingga kompatibel dengan kode yang sudah ada (cast `ImageButton`, `LinearLayout`, `Button`, `TextView`, `ListView`, `RecyclerView` tetap valid; semua ID view dipertahankan).

### 1. Palet warna tonal (`res/values/colors.xml`)

Menggantikan palet navy/flat lama (`#020817`, `#122131`, `#0070ff`, `#2a2a2a`) dengan skema tonal gelap M3:

| Peran | Token | Hex |
|---|---|---|
| Primary | `rvtv_primary` | `#A9C7FF` |
| On primary | `rvtv_on_primary` | `#00315F` |
| Primary container | `rvtv_primary_container` | `#0E4C9A` |
| On primary container | `rvtv_on_primary_container` | `#D6E3FF` |
| Secondary (mint) | `rvtv_secondary` | `#84D5C9` |
| Secondary container | `rvtv_secondary_container` | `#005048` |
| Tertiary (coral) | `rvtv_tertiary` | `#FFB59B` |
| Background | `rvtv_background` | `#0B0F16` |
| Surface container | `rvtv_surface_container` | `#1B202A` |
| Surface container high | `rvtv_surface_container_high` | `#252B35` |
| Surface container highest | `rvtv_surface_container_highest` | `#303640` |
| Outline | `rvtv_outline` | `#8C93A3` |
| Outline variant | `rvtv_outline_variant` | `#424855` |
| Error | `rvtv_error` | `#FFB4AB` |
| Live / sukses | `rvtv_live` / `rvtv_live_container` | `#7BE0B0` / `#0C3D2B` |

Token `rvtv_*` dipetakan ke atribut tema M3 (`colorPrimary`, `colorSurfaceContainer*`, dll.) di `themes.xml`, sehingga komponen Material memakai warna yang sama secara otomatis.

### 2. Tema (`res/values/themes.xml`)

- `Theme.RvTV` → parent **`Theme.Material3Expressive.Dark.NoActionBar`** (Material Components `1.14.0`).
  - Window background, status bar, navigation bar memakai `@color/rvtv_background`.
  - Shape scale Expressive 8dp → 12dp → 16dp → 20dp → 24dp → 28dp → 32dp → 48dp.
  - Typography memakai `TextAppearance.Material3.*.Emphasized` (Display, Headline, Title, Body, Label).
  - `materialAlertDialogTheme` & `alertDialogTheme` di-overlay dengan token RvTV.
- `Theme.RvTV.Dialog` → parent `Theme.Material3Expressive.Dark.Dialog`, window transparan + animasi masuk/keluar Expressive (`res/anim/dialog_enter.xml`, `dialog_exit.xml`).

### 3. Shape & komponen

- **Panel & dialog**: radius 24–28dp, fill `rvtv_surface_container_high`/glass, stroke tipis `rvtv_outline_variant` (menggantikan glass biru transparan).
- **Channel item**: kartu tonal 20dp, state fokus memakai `primaryContainer` + stroke `primary` 2dp, state terpilih memakai `secondaryContainer`.
- **Chip kategori & tab pengaturan**: full pill (`999dp`), aktif = `primary` / `primaryContainer`, track tab memakai `tab_container_bg` baru.
- **Tombol**: full pill; primary filled (`btn_pill_cyan`, `btn_category_dialog_bg`), tonal (`btn_premium_community`, `btn_premium_saweria`), error tonal (`btn_error_*`, `dialog_btn_focus_selector_red`, `btn_power_bg`).
- **Badge**: rounded 10dp dengan varian tonal blue/mint/live/red/scheduled.
- **HUD brightness/volume & player chrome**: panel 28dp, track & fill memakai token primary.
- **D-pad guide**: lingkaran & pill tonal M3.
- Semua selector fokus mempertahankan ID `@id/pulse_stroke` agar kompatibel dengan kode animasi yang ada.

### 4. Splash screen (`assets/splash.html`)

Ditulis ulang tanpa ketergantungan utilitas Tailwind eksternal: latar tonal gelap, orb lembut, kartu status 28dp, progress bar gradien primary→secondary, tombol retry pill, ikon error dalam lingkaran `errorContainer`. **Kontrak JS bridge dipertahankan**: `Android.getDeviceLanguage`, `Android.onLoadingComplete`, `Android.retryConnection`, fungsi `showError()`, `hideError()`, `startLoading()`, `updateProgress()`, `setAppVersion()`, `shakeErrorCard()`, serta ID elemen (`rvtv-logo`, `progress-bar`, `version-label`, `status-detail`, `error-container`, `btn-retry`).

### 5. Penyesuaian kode Java

- `SplashActivity`: warna background WebView `#020817` → `#0B0F16` (token `rvtv_background`).
- `MainActivity`: seluruh warna hardcoded (`#c2c6d8`, `#94A3B8`, `#008bbb`, `#282828`, `#28a745`, `#ffffff`, `#d4e4fa`, `#8a9ab0`, dan `-1`) diganti lookup token `R.color.rvtv_*` dengan state fokus/aktif yang sesuai kontras.
- Adapter `t2` (opsi pengaturan), `u2` (dialog kategori), dan `w2` (daftar channel) juga dimigrasikan ke token warna dan aksen baris `rvtv_row_selected`.
- Pembersihan sumber hasil dekompilasi: literal ID resource numerik (`2131xxxxxx`/`2132xxxxxx`) dikonversi menjadi `R.id.*` / `R.layout.*` / `R.drawable.*` / `R.string.*` (67 referensi di 10 file), tipe `??` dari jadx diganti `Object`, dan `break` menggantung hasil dekompilasi dirapikan sehingga tidak ada error sintaks Java.
- Tidak ada perubahan pada logika playback, jaringan, kripto, atau ID resource.

Detail token dan pemetaan file ada di [`docs/REDESIGN-M3-EXPESSIVE.md`](docs/REDESIGN-M3-EXPESSIVE.md).

---

## Analisis Teknis Singkat

- **Obfuscation**: seluruh kelas aplikasi (termasuk Kotlin stdlib dan sebagian kelas AndroidX yang di-repackaging) dikompilasi dengan R8; nama kelas menjadi `a0`, `b1`, `i4`, dst., dan `MainActivity` mewarisi kelas ter-obfuscate `f.o`.
- **Crypto playlist**: konten playlist/session dienkripsi AES-GCM; kunci diturunkan dari `SHA-256(NativeBridge.getKeyPartA() + key_part_b + key_version + packageName)`. `getKeyPartA()` dihitung di native lib.
- **Native hardening**: `librvtv_secure.so` menyediakan `getKeyPartA`, `getCertHashHex`, `verifyCertHash`, dan pengecekan `TracerPid` anti-debug. Sertifikat penanda tangan asli: SHA-256 `d14d3e59049e1ee4e5665cb54ee7c55a48089955e5c92ccf1e20c3d983e7429a`.
- **Jaringan**: `network_security_config.xml` mewajibkan HTTPS + trust anchor tambahan ISRG Root X1 untuk domain backend/Firebase/raw.githubusercontent.com; namun `usesCleartextTraffic="true"` tetap aktif di manifest (perlu diperhatikan untuk produksi).
- **Firebase**: project `ion-tv-99e5c`; Remote Config key `latest_version_*`, `update_*`, `tv_startup_dialog_*`, `tv_banner_*`.
- **Izin sensitif**: `REQUEST_INSTALL_PACKAGES` (update APK), `POST_NOTIFICATIONS`, AD_ID/AdServices, `usesCleartextTraffic`.

Detail lengkap ada di [`docs/ANALISIS-TEKNIS.md`](docs/ANALISIS-TEKNIS.md).

> Nilai kunci/rahasia yang muncul di repo ini berasal dari APK asli dan hanya dipertahankan untuk keperluan analisis. Jangan menggunakan ulang kredensial/API key tersebut untuk aplikasi produksi.

---

## Otomasi Build (GitHub Actions)

Workflow [`.github/workflows/build.yml`](.github/workflows/build.yml) berjalan di `ubuntu-latest` dengan dua job:

1. **`native`** — menyiapkan Rust target Android + NDK, membangun FFmpeg 6.0 statis untuk 4 ABI (`scripts/build-ffmpeg.sh`), membangun crate Rust (`scripts/build-native.sh`), menjalankan unit test, memverifikasi export/NEEDED tiap `.so`, lalu mengunggah `.so` sebagai artifact.
2. **`apk`** — mengunduh artifact native (diletakkan ke `app/src/main/jniLibs/`), menyiapkan JDK 17 + Android SDK + Gradle, lalu menjalankan `gradle assembleDebug` dan mengunggah APK sebagai artifact.

Tidak ada binary yang disimpan di repo: `app/src/main/jniLibs/` di-ignore dan selalu dihasilkan dari source.

---

## Catatan Build

Repo ini adalah **kerangka Gradle yang rapi** (`compileSdk 35`, `minSdk 24`, Material `1.14.0`, Media3, Firebase BoM, Glide, OkHttp) dan resource yang sudah di-redesign. Ada beberapa keterbatasan yang perlu diketahui secara jujur:

1. **Wrapper Gradle tidak disertakan** (tidak ada binary `gradle-wrapper.jar` di repo). Jalankan `gradle wrapper` atau buka di Android Studio untuk membuat wrapper; workflow CI memakai `gradle/actions/setup-gradle`.
2. **Sumber Java belum bisa langsung dikompilasi.** Hasil dekompilasi `com.rvtv` (asal `com.ion.tv`) masih bergantung pada kelas hasil *repackaging* R8 di luar paket (mis. `f.o` sebagai superclass Activity, `i4.b` intrinsik Kotlin, `k4.*`, `android.support.v4.media.session.a`) serta beberapa synthetic class (`c0`, `d0`, `e0`, dst.) yang tidak dihasilkan jadx (`DONT_GENERATE`). Untuk build APK yang benar-benar jalan diperlukan deobfuscation lanjutan / rekonstruksi kelas tersebut, atau mengganti ketergantungan ke API AndroidX/Kotlin resmi. Job `apk` di CI sudah disiapkan untuk tahap ini.
3. **Resource & layout dirancang untuk bisa diverifikasi terpisah** (mis. dengan `aapt2 compile/link` di lingkungan Android SDK) terhadap Material `1.14.0`.
4. **`google-services.json` tidak disertakan**; konfigurasi Firebase tersedia sebagai string di `res/values/strings.xml` (paritas dengan APK asli). Untuk build Firebase modern, tambahkan `google-services.json` milik project sendiri dan plugin Google Services.
5. **Native library** telah ditulis ulang dalam Rust (lihat [`native/`](native/) dan [`docs/ANALISIS-TEKNIS.md`](docs/ANALISIS-TEKNIS.md)). `librvtv_secure.so` sekarang hanya mengekspor entry point JNI asli; `libffmpegJNI.so` adalah bridge JNI Rust yang menautkan statis FFmpeg 6.0 C (`libavcodec`, `libavutil`, `libswresample`). Toolchain NDK/Gradle lengkap tetap diperlukan untuk membangun ulang `.so` dan APK:

   ```bash
   # di Termux (clang + ndk-multilib + rust-src) atau host dengan Android NDK:
   bash scripts/build-ffmpeg.sh          # opsional: butuh network & beberapa menit
   bash scripts/build-native.sh         # hasil -> app/src/main/jniLibs/<abi>/
   ```

   Script mendeteksi `ANDROID_NDK_HOME`/`ANDROID_NDK_ROOT`; tanpa NDK, Termux `clang` + `ndk-multilib` dipakai. FFmpeg dibangun dengan decoder yang sama seperti APK asli. Detail flags dan struktur crate ada di `native/README.md`.

---

## Dokumentasi Lain

- [`docs/ARSITEKTUR.md`](docs/ARSITEKTUR.md) — komponen, alur data, peta kelas & native.
- [`docs/ANALISIS-TEKNIS.md`](docs/ANALISIS-TEKNIS.md) — temuan manifest, permission, crypto/protocol, endpoint, Firebase, keamanan.
- [`docs/REDESIGN-M3-EXPESSIVE.md`](docs/REDESIGN-M3-EXPESSIVE.md) — token desain, pemetaan drawable/layout sebelum-sesudah.

---

## Disclaimer

- Proyek ini dibuat untuk tujuan **edukasi, riset keamanan, dan interoperabilitas**.
- Kode, aset, logo, serta merek ION TV / NerbyTV adalah hak milik pemiliknya masing-masing. Repositori ini tidak memberikan lisensi atas konten pihak ketiga tersebut.
- Jangan menyebarluaskan ulang APK asli atau konten streaming tanpa izin. Penggunaan aplikasi tetap tunduk pada syarat & ketentuan layanan sumbernya.
- Penulis tidak bertanggung jawab atas penyalahgunaan hasil analisis.

---

## Lisensi & Atribusi

Kode hasil redesign (resource XML, tema, drawable, `splash.html`, dokumentasi) disediakan apa adanya untuk keperluan pembelajaran. Sumber Java hasil dekompilasi tetap milik penulis aslinya. Material Components for Android digunakan di bawah lisensi Apache 2.0.

`libffmpegJNI.so` hasil rewrite menautkan statis FFmpeg 6.0 (`libavcodec`, `libavutil`, `libswresample`) yang dilisensikan di bawah **LGPL 2.1 atau lebih baru** (konfigurasi build tidak mengaktifkan komponen GPL). Sumber FFmpeg tersedia di <https://ffmpeg.org/>; flag konfigurasi yang dipakai ada di `scripts/build-ffmpeg.sh`.
