<div align="center">

<img src="./images/mt-hero.svg" alt="MP-Manager-MT — Flat Material 2 MT Classic UI fork of MP-Manager" width="100%" />

<br/>

[![Release](https://img.shields.io/github/v/release/MiroslavRadzivill/MP-Manager-MT?style=flat-square&color=1E88E5&label=Release)](https://github.com/MiroslavRadzivill/MP-Manager-MT/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/MiroslavRadzivill/MP-Manager-MT/total?style=flat-square&color=43A047&label=Downloads)](https://github.com/MiroslavRadzivill/MP-Manager-MT/releases/latest)
[![Stars](https://img.shields.io/github/stars/MiroslavRadzivill/MP-Manager-MT?style=flat-square&color=F59E0B&label=Stars)](https://github.com/MiroslavRadzivill/MP-Manager-MT/stargazers)
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-blue.svg?style=flat-square)](LICENSE)
![Upstream](https://img.shields.io/badge/Upstream-MP--Manager%2053a8421-37474F?style=flat-square)
![Platform](https://img.shields.io/badge/Android-arm64--v8a%20%7C%20GPL--3.0-263238?style=flat-square)

<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/MiroslavRadzivill/MP-Manager-MT"><img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" height="44" alt="Get it on Obtainium" /></a>

**English** · [Русский](#-русский)

<br/>

**[⬇️ Download Latest APK](https://github.com/MiroslavRadzivill/MP-Manager-MT/releases/latest)** · **[⚙️ Changes vs Upstream](#-what-changes-vs-upstream)** · **[📦 Upstream Engines](#-all-latest-upstream-engines-53a8421)** · **[🔐 Verification](#-verification--signing)**

</div>

---

**MP-Manager-MT** is a community **GPL-3.0 fork** of [`AbdurazaaqMohammed/MP-Manager`](https://github.com/AbdurazaaqMohammed/MP-Manager) that replaces the Material 3 styling with a sharp, calm, high-density **flat Material 2 MT Classic UI** — while keeping **100% of upstream's latest engines intact** (`main` @ `53a8421`, Dec 31, 2026).

No ads, no telemetry, no closed blobs — just the open-source dual-pane APK & reverse-engineering power of MP Manager in a crisp, distraction-free MT-style shell.

---

## ✨ What Changes vs Upstream

| Element | Upstream (`MP-Manager`) | `MP-Manager-MT` |
| --- | --- | --- |
| **Palette** | Material 3 dynamic / purple | Flat Material 2 MT Classic (`#1E88E5` blue, `#E53935` red, `#151515`–`#303030`–`#424242` dark surfaces) |
| **Geometry** | Rounded `8dp–24dp` cards & pills | Sharp **`2dp` / `0dp`** corners, zero decorative elevation (`0dp`) |
| **Density & Grid** | Spacious M3 spacing & `56dp`–`64dp` bars | Compact MT grid (`48dp` rows / `44dp` compact / `48dp` bottom bar) |
| **File Icons** | Tinted rounded-square tile boxes | Bare classic silhouettes + muted MT-style vector drawables (`mt_file_*` / `ic_file_*`) & `ClassicFileIconDrawable` fallback |
| **File Action Menu** | Carded action rows + long-press hint | Flat un-carded menu items, tightened `FileMenuDialog`, no nag hint |
| **Smali / DEX Editor** | Brighter syntax, indent guides, repeated title | Calm MT-like muted Smali colors (`#252525` dark bg), **no Smali indent guides**, blue search highlight (`#1976D2`), clean toolbar without duplicate tab title (full class popup from PR #378 preserved!) |
| **Inputs & Dropdowns** | Outlined rounded M3 boxes | Flat underline Material 2 inputs & `#424242` popups |

---

## 📦 All Latest Upstream Engines (`53a8421`)

Rebased directly onto upstream `main` @ `53a8421` (Dec 31, 2026), including PRs **#365–#378**:

- **Boot & Filesystem Images:** statically linked **`magiskboot v31.1`**, **`super.img`** extraction, bridge for **`afsr`**, **`extract.erofs`**, **`fsck.erofs`**, and **`debugfs`** (PR #366).
- **Large ARSC OOM Fix:** compact `int[]` `OffsetReferenceList` prevents heap blowup on huge vendor `framework-res.apk` resource tables (PR #367).
- **SO Editor & Hex Search:** built-in `.so` editor, hex search, archive/image/checksum improvements (PR #375).
- **APK API Endpoint Extractor:** extract API endpoints straight from APK More menu & MCP (PR #377).
- **Unified Canvas Side-by-Side Diff:** single canvas renderer for **DEX**, **ARSC**, and **AXML** diffs (PR #374).
- **Editor Performance:** **Sora Editor `0.24.7`**, async archive copy, reduced stalls on very long wrapped lines & JSON (PR #365, #371, #373).
- **ARSC Drawer & Toolbar Popup:** quick editor switcher drawer + full class/title popup (PR #378), IME fixes (PR #376).
- Plus dual-pane local/root/SFTP/FTP/S3/archive browsing, APK signing, cloning, splitting, merging, decompiling, patching, SQLite/KV viewer, and terminal.

---

## 📸 Screenshots

<div align="center">

| APK Contents & Icons | DEX Editor Plus | Search Dialog | Smali Editor | XML Editor |
| :---: | :---: | :---: | :---: | :---: |
| <img src="./images/mt_shot_apk_icons.png" alt="MT Classic APK icons" width="140" /> | <img src="./images/mt_shot_dex_tree.png" alt="DEX Editor Plus class tree" width="180" /> | <img src="./images/mt_shot_dex_search.png" alt="Flat Material 2 Search dialog" width="180" /> | <img src="./images/mt_shot_smali_editor.png" alt="Calm Smali editor without indent guides" width="180" /> | <img src="./images/mt_shot_xml_editor.png" alt="AndroidManifest.xml syntax editor" width="180" /> |

<sub>Captured on <code>MP-Manager-MT v1.1.4-mt.1</code> (cropped to remove status/nav bars &amp; personal folders).</sub>

</div>

---

## ⬇️ Download & Install

Grab the latest signed release APK from **[Releases → Latest](https://github.com/MiroslavRadzivill/MP-Manager-MT/releases/latest)**.

> **Important (`applicationId` note):** `MP-Manager-MT` keeps `io.github.abdurazaaqmohammed.MPManager` and is signed with the fork release key (different from upstream). Uninstall upstream `MP-Manager` before installing this fork for the first time.

### 🔐 Verification & Signing

- **Signer DN:** `CN=Neuromaniac AI, O=Neuromaniac, C=US`
- **Signing Certificate SHA-256:** `b98bcac70d05e9822a706c5235c61b3e19cf3898ca6504cd556d4bf3085ea103`
- Every release ships with a matching **`SHA256SUMS`** file.

Verify on Linux / Termux / macOS:
```bash
sha256sum -c SHA256SUMS
apksigner verify --print-certs MP-Manager-MT-*.apk
```

---

## 🛠 Build from Source

```bash
git clone https://github.com/MiroslavRadzivill/MP-Manager-MT.git
cd MP-Manager-MT
./gradlew assembleFullRelease -Pmp.ccache=true -x lint
```

GitHub Actions workflows included:
- `.github/workflows/android.yml` — full release APK (`assembleFullRelease`, supports optional `RELEASE_KEYSTORE_*` secrets or falls back to temporary keystore).
- `.github/workflows/android-debug.yml` — fast arm64 debug APK build.

---

## 📜 Credits & License

- **License:** **GNU General Public License v3.0** ([`LICENSE`](LICENSE)).
- **Upstream project:** [`AbdurazaaqMohammed/MP-Manager`](https://github.com/AbdurazaaqMohammed/MP-Manager) (GPL-3.0) — dual-pane manager, DEX/ARSC/AXML/SO/boot engines, and docs.
- **MT-style vector file icons (Pass 7):** ported under **GPL-3.0** from `tech-subodh/SB-Manager`.
- **Original bare icon renderer (Pass 6):** `ClassicFileIconDrawable.java`.

---

## 🇷🇺 Русский

**MP-Manager-MT** — открытый **GPL-3.0 форк** [`AbdurazaaqMohammed/MP-Manager`](https://github.com/AbdurazaaqMohammed/MP-Manager) с плоским, строгим и компактным интерфейсом **в классическом стиле MT Manager (Material 2)** — при полном сохранении всех свежих движков оригинала (`main` @ `53a8421`, 31 декабря 2026).

### Чем отличается от оригинала
- **Палитра MT Classic:** синий `#1E88E5`, красный `#E53935`, тёмные поверхности `#151515`–`#303030`–`#424242` вместо фиолетового Material 3.
- **Резкая плоская геометрия:** углы **`2dp` / `0dp`**, нулевая декоративная тень (`0dp`).
- **Компактная сетка:** строки `48dp` / `44dp`, нижняя панель `48dp`, плотные отступы.
- **Классические иконки без квадратных плиток:** векторные иконки в стиле MT (`mt_file_*` / `ic_file_*`) и `ClassicFileIconDrawable` для остальных типов.
- **Плоское меню действий (`FileMenuDialog`):** без лишних карточек и навязчивой подсказки.
- **Спокойный редактор Smali / DEX:** тёмный фон `#252525`, приглушённые цвета, **без направляющих отступов в Smali**, синяя подсветка совпадений `#1976D2`, чистый тулбар без дубля названия вкладки *(всплывающий попап с полным именем класса из PR #378 сохранён)*.

### Все свежие движки оригинала (`53a8421`, PR #365–#378)
- **`magiskboot v31.1`**, распаковка **`super.img`**, мост для **`afsr` / `extract.erofs` / `fsck.erofs` / `debugfs`**.
- Фикс OOM на огромных **`resources.arsc`** (`OffsetReferenceList`).
- Новый **`SO Editor`** и поиск в hex.
- Извлечение **API-эндпоинтов** из APK (меню More и MCP).
- Единый canvas-рендерер **side-by-side diff** для **DEX, ARSC и AXML**.
- **Sora Editor `0.24.7`**, асинхронное копирование архивов и ускоренная работа с длинными строками/JSON.

### Скачать и проверить
- Последний подписанный релиз: **[Releases → Latest](https://github.com/MiroslavRadzivill/MP-Manager-MT/releases/latest)**
- `applicationId` совпадает с оригиналом (`io.github.abdurazaaqmohammed.MPManager`), ключ форка другой — **перед первой установкой удалите оригинальный MP-Manager**.
- Сертификат: `CN=Neuromaniac AI` (`b98bcac70d05e9822a706c5235c61b3e19cf3898ca6504cd556d4bf3085ea103`), в каждом релизе приложен `SHA256SUMS`.

*(Живые скриншоты интерфейса MT Classic — см. галерею выше; личные папки, статус-бар и панель навигации аккуратно обрезаны.)*

---

<div align="center">
<sub>If MP-Manager-MT saves you time, consider supporting it with a star ⭐<br/>Если проект экономит время — поддержите его звездой ⭐</sub>
</div>
