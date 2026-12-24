# Redesign Material 3 Expressive

Dokumen ini merangkum keputusan desain dan pemetaan perubahan dari UI lama ke Material Design 3 Expressive.

## 1. Prinsip

1. **Kompatibel dengan kode yang ada** — semua ID view, tipe widget (`ImageButton`, `LinearLayout`, `Button`, `TextView`, `ListView`, `RecyclerView`, `PlayerView`, `SwipeRefreshLayout`, `AppCompatButton`, `AppCompatTextView`), dan urutan fokus dipertahankan.
2. **Resource-driven** — perubahan utama ada di tema, warna, drawable, layout, dan `assets/splash.html`; kode Java hanya mengganti warna hardcoded menjadi token `R.color.rvtv_*`.
3. **Kontras terjaga** — teks aktif di atas `rvtv_primary` memakai `rvtv_on_primary`, di atas `rvtv_primary_container` memakai `rvtv_on_primary_container`.
4. **Expressive** — bentuk pil penuh, radius besar 20–28dp, skala tipografi *emphasized*, animasi dialog decelerate/accelerate, warna tonal (bukan kaca biru transparan).

## 2. Token Warna

Definisi di `app/src/main/res/values/colors.xml`, dipetakan ke atribut M3 di `themes.xml`:

### Primary (biru elektrik)
| Token | Nilai | Pemakaian |
|---|---|---|
| `rvtv_primary` | `#A9C7FF` | aksen utama, tab aktif, progress, ikon fokus |
| `rvtv_on_primary` | `#00315F` | teks di atas primary |
| `rvtv_primary_container` | `#0E4C9A` | state fokus/terpilih, chip aktif |
| `rvtv_on_primary_container` | `#D6E3FF` | teks di atas primaryContainer |
| `rvtv_inverse_primary` | `#005BC1` | inverse |

### Secondary (mint) & Tertiary (coral)
| Token | Nilai |
|---|---|
| `rvtv_secondary` | `#84D5C9` |
| `rvtv_on_secondary` | `#003731` |
| `rvtv_secondary_container` | `#005048` |
| `rvtv_on_secondary_container` | `#A0F2E5` |
| `rvtv_tertiary` | `#FFB59B` |
| `rvtv_on_tertiary` | `#5A1B00` |
| `rvtv_tertiary_container` | `#7E2C0B` |
| `rvtv_on_tertiary_container` | `#FFDBCF` |

### Error
| Token | Nilai |
|---|---|
| `rvtv_error` | `#FFB4AB` |
| `rvtv_on_error` | `#690005` |
| `rvtv_error_container` | `#93000A` |
| `rvtv_on_error_container` | `#FFDAD6` |

### Surface & Outline
| Token | Nilai |
|---|---|
| `rvtv_background` / `rvtv_surface_dim` | `#0B0F16` |
| `rvtv_surface` | `#0F141C` |
| `rvtv_surface_container_lowest` | `#0A0E14` |
| `rvtv_surface_container_low` | `#171C25` |
| `rvtv_surface_container` | `#1B202A` |
| `rvtv_surface_container_high` | `#252B35` |
| `rvtv_surface_container_highest` | `#303640` |
| `rvtv_on_surface` | `#E1E6F0` |
| `rvtv_on_surface_variant` | `#C2C7D6` |
| `rvtv_surface_variant` | `#424855` |
| `rvtv_outline` | `#8C93A3` |
| `rvtv_outline_variant` | `#424855` |
| `rvtv_inverse_surface` | `#E1E6F0` |
| `rvtv_inverse_on_surface` | `#2D313A` |

### Semantik tambahan
| Token | Nilai | Pemakaian |
|---|---|---|
| `rvtv_player_scrim` | `#CC000000` | gradien atas/bawah player |
| `rvtv_player_scrim_soft` | `#99000000` | scrim lembut |
| `rvtv_live` / `rvtv_live_container` | `#7BE0B0` / `#0C3D2B` | status live/online |
| `rvtv_gold` | `#FFD18C` | info EPG |
| `rvtv_link` | `#9CC7FF` | tautan |
| `rvtv_focus_ring` | `#D6E3FF` | ring fokus |
| `rvtv_panel_glass` / `rvtv_panel_glass_strong` | `#F21B202A` / `#F72A303B` | panel mengambang |
| `rvtv_track` | `#33424A58` | track HUD brightness/volume |
| `rvtv_row_selected` | `#1FA9C7FF` | highlight baris kategori terpilih |

## 3. Shape Scale (Expressive)

Didefinisikan sebagai style `ShapeAppearance.RvTV.Corner.*` dan dipasang ke atribut `shapeAppearanceCorner*` di tema:

| Atribut | Ukuran |
|---|---|
| `shapeAppearanceCornerExtraSmall` | 8dp |
| `shapeAppearanceCornerSmall` | 12dp |
| `shapeAppearanceCornerMedium` | 16dp |
| `shapeAppearanceCornerLarge` | 20dp |
| `shapeAppearanceCornerLargeIncreased` | 24dp |
| `shapeAppearanceCornerExtraLarge` | 28dp |
| `shapeAppearanceCornerExtraLargeIncreased` | 32dp |
| `shapeAppearanceCornerExtraExtraLarge` | 48dp |
| `ShapeAppearanceOverlay.RvTV.Dialog` | 28dp |
| `ShapeAppearanceOverlay.RvTV.Card` | 20dp |
| `ShapeAppearanceOverlay.RvTV.Chip` / `...Corner.Full` | 50% (pil) |

## 4. Tipografi

`TextAppearance.RvTV.*` memakai `TextAppearance.Material3.*.Emphasized` untuk Display, Headline, Title, dan Label (Body memakai varian reguler). Font family sistem `sans-serif` dengan bobot tebal untuk judul agar selaras dengan tampilan TV.

## 5. Pemetaan Komponen Sebelum → Sesudah

| Komponen | Sebelum | Sesudah |
|---|---|---|
| Tema aplikasi | `Theme.MaterialComponents.DayNight.NoActionBar`, window hitam, status bar `#020817` | `Theme.Material3Expressive.Dark.NoActionBar`, window `rvtv_background`, status/nav bar senada |
| Tema dialog | `Theme.AppCompat.Dialog` | `Theme.Material3Expressive.Dark.Dialog` + transparan + animasi `dialog_enter/exit` |
| Panel/sidebar | `glass_panel` biru gelap transparan, radius kecil | `glass_panel` / `glass_panel_heavy` radius 24/28dp, fill `rvtv_surface_container_high`, stroke `rvtv_outline_variant` |
| Item channel | latar gelap datar, fokus biru tipis | kartu 20dp; fokus `primaryContainer` + stroke `primary` 2dp; terpilih `secondaryContainer` |
| Chip kategori/server | kotak `#2a2a2a` radius 8dp | pil penuh; aktif `primaryContainer`, fokus stroke `primary` 2dp |
| Tab pengaturan | latar `#008bbb` datar | track pil `tab_container_bg`; tab aktif `tab_button_active` (primary) + teks `on_primary` |
| Tombol aksi | radius 8–12dp, biru solid | pil penuh: filled primary, tonal primary/secondary, error tonal |
| Badge kualitas/audio/rasio | radius 8dp warna flat | radius 10dp tonal blue/mint/live/coral/red |
| HUD brightness/volume | panel gelap 16dp | panel 28dp, track & fill primary |
| Error overlay | panel gelap, ikon merah | panel 28dp, ikon `rvtv_error`, tombol pil tonal |
| Dialog about/promo/update/kategori/exit | warna hex langsung di layout | seluruhnya token `@color/rvtv_*`, ikon dalam lingkaran tonal, QR dalam kartu 12dp |
| Splash screen | Tailwind-like utility + glass card + glow biru `#020817`/`#0070ff` | CSS mandiri, latar tonal, kartu status 28dp, progress gradien primary→secondary, tombol pil |
| Warna hardcoded Java | `#c2c6d8`, `#94A3B8`, `#008bbb`, `#282828`, `#28a745`, `#ffffff`, `#d4e4fa`, `#8a9ab0`, `-1` | lookup `R.color.rvtv_*` |

## 6. Daftar Drawable yang Didesain Ulang / Ditambahkan

Didesain ulang: `glass_panel`, `glass_panel_heavy`, `card_bg`, `logo_card_bg`, `logo_placeholder_bg`, `drawer_header_bg`, `item_channel_bg`, `item_channel_stroke_only`, `setting_option_focused_bg`, `setting_option_unfocused_bg`, `setting_option_stroke_only`, `active_channel_indicator_bg`, `dashed_line`, `category_chip_bg`, `chip_focused_bg`, `tab_button_active`, `tab_button_active_blue`, `badge_bg_blue`, `badge_bg_dark_blue`, `badge_bg_green`, `badge_bg_grey`, `badge_bg_red`, `badge_bg_scheduled`, `pill_server_badge_bg`, `guide_badge_bg`, `ribbon_server_bg`, `btn_error_reload_selector`, `btn_error_next_selector`, `dialog_btn_focus_selector_default`, `dialog_btn_focus_selector_red`, `btn_pill_cyan`, `btn_premium_community`, `btn_premium_saweria`, `btn_category_dialog_bg`, `btn_power_bg`, `dialog_icon_power_bg`, `dialog_cancel_btn_bg`, `play_btn_bg`, `lock_btn_bg`, `dpad_circle_bg`, `dpad_ok_bg`, `dpad_pill_bg`, `dpad_ring_bg`, `player_top_gradient`, `player_bottom_gradient`.

Ditambahkan: `tab_container_bg`, `res/color/rvtv_chip_bg.xml`, `rvtv_chip_stroke.xml`, `rvtv_chip_text.xml`, `res/anim/dialog_enter.xml`, `res/anim/dialog_exit.xml`.

Catatan kompatibilitas: selector fokus memakai layer-list dengan `<item android:id="@id/pulse_stroke">` sehingga kode animasi pulse yang mencari ID tersebut tetap bekerja.

## 7. File yang Diubah

- `res/values/colors.xml`, `themes.xml`, `styles.xml`, `dimens.xml`, `ids.xml` (baru/dirapikan).
- `res/drawable/*` (49+ drawable aplikasi, lihat atas).
- `res/layout/*` (14 layout aplikasi).
- `res/color/*`, `res/anim/*`.
- `assets/splash.html`.
- Java: `MainActivity.java` (konstanta warna), `SplashActivity.java` (warna background WebView), adapter `t2.java`, `u2.java`, `w2.java` (warna teks/latar state fokus), serta pembersihan umum sumber (`??` → `Object`, `break` menggantung, literal ID numerik → `R.*`).
- Token tambahan: `rvtv_row_selected` (`#1FA9C7FF`) untuk highlight baris kategori terpilih.

## 8. Verifikasi Manual yang Disarankan

- Cek kontras teks aktif/nonaktif pada chip kategori, server, dan tab pengaturan di TV.
- Pastikan dialog tetap ter-inflate dengan `Theme.RvTV.Dialog` dan tidak ada cast view yang gagal.
- Uji splash screen di WebView dengan locale `id` dan `en`, termasuk state error dan tombol retry.
- Uji fokus D-pad pada `ListView` channel, `RecyclerView` pengaturan, dan tombol dialog.
