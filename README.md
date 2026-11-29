# CMF Watch Pro 2 — Unified Suite

A single, self-contained repository for **CMF Watch Pro 2 (`JX402`)** firmware management, unbrick/recovery flashing, Rust watch apps, `.bin` watch faces, and the **PairFree WatchBridge** Android companion app (with GitHub Actions APK builds).

---

## Repository Structure

```text
cmf-watch-suite/
├── watchctl.sh                     # Main menu-driven controller + CLI entry point
├── .github/workflows/
│   └── build-android-apk.yml       # GitHub Actions CI: tests + builds PairFree WatchBridge APK
│
├── firmware/
│   ├── backup-stock/               # Clean official stock backup firmware
│   │   └── JX402_V1.0.0.73.bin     #   Stock 1.0.0.73 base (CRC verified)
│   └── custom/                     # Verified working custom firmware + patched app.bin
│       ├── fw_custom_v2.bin        #   Working custom OTA image (stub v3, contacts/PBAP fix, loader support)
│       └── app_custom_v2.bin       #   Extracted patched app.bin
│
├── watch-apps/
│   ├── prebuilt/                   # Drop ANY .wp2app (or raw .bin) here to flash from menu
│   │   ├── loader.wp2app           #   Required app loader (install to loader slot first)
│   │   ├── cmf-buds.wp2app         #   CMF Buds 2 Plus controller (Media / ANC / EQ / Find Buds)
│   │   ├── v-maps.wp2app           #   Vela Maps watch app
│   │   └── vela-nav.wp2app         #   Vela Navigation watch app
│   └── src/                        # Unified Rust Cargo workspace (SDK + cmf-buds + examples)
│       ├── cmf-buds/               #   CMF Buds 2+ watch app source (editable & buildable)
│       ├── cmf-wp2-app/            #   WP2 app ABI & runtime crate
│       ├── cmf-wp2-ui/             #   WP2 LVGL UI toolkit
│       └── examples/               #   Starter & reference apps + scaffold target for new apps
│
├── watch-faces/
│   └── prebuilt/                   # Drop ANY watch face .bin file here to flash from menu
│       └── singularity.bin         #   Singularity watch face
│
├── android-app/                    # PairFree WatchBridge Android app (Kotlin/Compose/Gradle)
│   ├── app/                        #   Android app + WatchBleLinkAndService + WatchMediaBridge + WatchCallerBridge
│   ├── core/                       #   Protocol-agnostic Bluetooth core
│   ├── protocol/                   #   Device protocol definitions (with bundled generated tables)
│   └── builds/                     #   Local APK output folder (PairFree-WatchBridge-debug.apk)
│
└── tools/                          # Unified Python + Rust firmware/BLE tooling
    ├── fw/                         #   Rust stub & loader firmware source (wp2-core, wp2-stub, wp2-loader)
    ├── scripts/                    #   build-fw.sh & build-app.sh
    ├── src/cmf_watch_utils/        #   BLE OTA client (Linux BlueZ MTU=247 + notify dedup), watch CLI, menu
    ├── src/wp2apps/                #   App packer, installer, firmware patcher, OTA image builder
    └── tooling/                    #   fwkit (offline AOTA/ACTH/SDFS/RES inspector & verifier)
```

---

## Quick Start

Launch the interactive menu-driven script:

```bash
./watchctl.sh
```

On first run, `./watchctl.sh` automatically initializes `tools/.venv` via `uv sync` (no external checkouts or symlinks needed).

### Direct CLI Shortcuts

```bash
./watchctl.sh menu                              # Open interactive menu
./watchctl.sh ota --image firmware/custom/fw_custom_v2.bin --address 3C:B0:ED:45:86:2E
./watchctl.sh apps list --address 3C:B0:ED:45:86:2E
./watchctl.sh apps install watch-apps/prebuilt/cmf-buds.wp2app --address 3C:B0:ED:45:86:2E
./watchctl.sh watch --address 3C:B0:ED:45:86:2E wf-flash watch-faces/prebuilt/singularity.bin
./watchctl.sh build-fw 0x10003                  # Build custom firmware from tools/fw/
./watchctl.sh build-app cmf-buds 1              # Build cmf-buds from Rust source -> prebuilt/
```

---

## Core Workflows

### 1. Flashing Firmware & Unbricking (`Firmware` Menu)

> **Important:** Turn **OFF Bluetooth on your phone** before flashing over BLE from your computer so the phone does not hijack the connection or rotate the authkey mid-transfer.

- **Option 1 — Flash Custom Working Firmware:** Verifies `firmware/custom/fw_custom_v2.bin` with `fwkit verify` and flashes it cleanly via `ota_client.py` (uses `mtu=247` acquisition and duplicate-notification deduplication on Linux/BlueZ).
- **Option 2 — Flash Stock Backup Firmware:** Restores stock `firmware/backup-stock/JX402_V1.0.0.73.bin`.
- **Option 3 — Recovery / Unbrick Mode:** Use this if the watch is stuck on *"Please connect to the app to upgrade again"*:
  1. Choose **Recommended Recovery (`a`)** to flash `JX402_V1.0.0.73.bin` first and exit the upgrade bootloader loop.
  2. Once the watch boots normally, flash `fw_custom_v2.bin` (it only pulls the `TEMP.bin` delta, ~1.5 MB).
  3. Reinstall `loader.wp2app` and your watch apps from the Watch Apps menu.
- **Option 4 — Build Custom Firmware:** Compiles `tools/fw/` (`wp2-stub` + `wp2-loader`), patches the stock `app.bin`, packs `firmware/custom/fw_built.bin`, and runs `fwkit verify`.

### 2. Managing, Building & Flashing Watch Apps (`Watch Apps` Menu)

- **Adding downloaded apps:** Drop any `.wp2app` file (or `.bin` file) into `watch-apps/prebuilt/`.
  - `.wp2app` packages install directly via `wp2apps install`.
  - `.bin` files are auto-inspected: if already `WP2A`-wrapped, they flash directly; if raw app binaries, the menu prompts for the matching `--elf`, packs a `.wp2app`, and flashes it.
- **Flash ALL Essential Apps:** Installs `loader.wp2app` (loader slot) followed by `cmf-buds.wp2app`, `v-maps.wp2app`, and `vela-nav.wp2app`.
- **Building from Rust source:** Option `6` builds `cmf-buds` or any crate under `watch-apps/src/` with `cargo build --release`, embeds `icon.svg` / `widget-icons/`, packs `.wp2app`, and outputs straight to `watch-apps/prebuilt/`.
- **Creating a new app:** Option `7` scaffolds a new starter crate in `watch-apps/src/examples/<name>/` and registers it in the Cargo workspace.

### 3. Managing & Flashing Watch Faces (`Watch Faces` Menu)

- Drop any CMF Watch Pro 2 watch face `.bin` file into `watch-faces/prebuilt/`.
- Option `1` validates the `.bin` header, computes its `dialId`, and flashes it to the watch (append to next free slot with `old-id = 0`, or replace an existing dial ID).
- Option `2` & `3` list or delete installed custom dial IDs.

### 4. PairFree WatchBridge Android App (`android-app/`)

`android-app/` contains the PairFree Android bridge customized for **CMF Watch Pro 2 ↔ CMF Buds 2 Plus**:
- **Media Bridge (`WatchMediaBridge`):** Title, artist, playback state, seekbar (`0..1000`), volume, and 48×48 RGB332 album art transfer.
- **Buds Bridge (`BudsWatchProtocol`):** ANC mode (`ANC / Transparency / Off`), ANC strength, EQ preset, Ultra Bass, Low Latency, Spatial Audio, In-Ear Detection, Find My Buds, battery telemetry.
- **Caller & Call Bridge (`WatchCallerBridge`):** Contact name lookup + WhatsApp incoming call notification bridging.

#### GitHub Actions APK Build
Pushing to `main`/`master` (touching `android-app/**`) or triggering **Actions → Build PairFree Android Bridge APK → Run workflow** builds and uploads `PairFree-WatchBridge-APK` (`PairFree-WatchBridge-debug.apk` and `PairFree-WatchBridge-release-unsigned.apk`).

#### Local APK Build & Install
From `./watchctl.sh` → **5) Android App**:
1. Build Debug APK (`./gradlew :app:assembleDebug`)
2. Run WatchBridge unit tests (`./gradlew :app:testDebugUnitTest`)
3. Install APK via ADB (`adb install -r android-app/builds/PairFree-WatchBridge-debug.apk`)
4. Grant runtime permissions (`READ_CONTACTS`, `READ_PHONE_STATE`, `READ_CALL_LOG`, `POST_NOTIFICATIONS`) & open **Notification Access** on phone to enable PairFree.

---

## Requirements

- **Linux / macOS** with Python `>= 3.12`, [`uv`](https://docs.astral.sh/uv/), and Bluetooth (BlueZ on Linux)
- **For building firmware & Rust watch apps:** Rust (`thumbv7em-none-eabi` target), `llvm-objcopy`, `resvg`
- **For building/installing Android APK locally:** JDK 21, Android SDK (`platform-37`), `adb`

---

## Troubleshooting

- **Watch stuck on `"Please connect to the app to upgrade again"`:** Use `Firmware -> 3) Recovery / Unbrick Mode -> a)` with phone Bluetooth **OFF**.
- **OTA fails at `INIT2` (`no A040`):** Your saved BLE `authkey` is stale because the phone re-paired. Run `Watch Tools -> 3) Pair Watch & Save Fresh Authkey`.
- **Apps don't appear after firmware flash:** Custom firmware wipes or resets the loader if flashing stock; always reinstall `watch-apps/prebuilt/loader.wp2app` first (`--slot loader`), then your `.wp2app` packages.
- **WatchBridge not showing notifications/calls:** On your phone, enable **Settings → Notifications → Notification access → PairFree** and allow Contacts/Phone permissions.
