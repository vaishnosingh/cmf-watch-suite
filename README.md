# CMF Watch Pro 2 — Unified Suite

> [!CAUTION]
> ### ⚠️ DISCLAIMER & WARNING — DO THIS AT YOUR OWN RISK
>
> **Flashing custom firmware, patched `app.bin` images, or the custom app loader can lead to a bricked watch** (for example, getting stuck on *"Please connect to the app to upgrade again"*), bootloops, or data loss. Always turn **OFF Bluetooth on your phone** while flashing over BLE and verify firmware images before flashing. **Proceed strictly at your own risk.**
>
> ---
> **Already bricked?** Try recovering from the **Recovery Tool** (`./watchctl.sh` → `1) Firmware` → `3) Recovery / Unbrick Mode`) — *maybe by luck it could work!*

A complete, self-contained repository for **CMF Watch Pro 2 (`JX402`)** firmware management, recovery/unbrick flashing, Rust watch apps, `.bin` watch faces, and the **PairFree WatchBridge** Android companion app (with automated GitHub Actions APK builds).

---

## Repository Structure

```text
cmf-watch-suite/
├── setup.sh                        # Full dependency installer & environment verifier (Python, Rust, LLVM, resvg, BLE)
├── watchctl.sh                     # Main menu-driven controller & CLI entry point
├── requirements.txt                # Standard pip requirements for all Python CLI & flashing tools
├── .github/workflows/
│   └── build-android-apk.yml       # GitHub Actions CI: unit tests + APK build (debug & unsigned release)
│
├── firmware/
│   ├── backup-stock/               # Official stock firmware backup
│   │   └── JX402_V1.0.0.73.bin     #   Clean stock 1.0.0.73 base (CRC verified)
│   └── custom/                     # Verified working custom firmware + patched app.bin
│       ├── fw_custom_v2.bin        #   Working custom OTA image (stub v3, contacts/PBAP fix, loader support)
│       └── app_custom_v2.bin       #   Matching patched app.bin
│
├── watch-apps/
│   ├── prebuilt/                   # Drop ANY .wp2app or .bin watch app here to flash from the menu
│   │   ├── loader.wp2app           #   Required app loader (install to loader slot first)
│   │   ├── cmf-buds.wp2app         #   CMF Buds 2 Plus controller (Media / ANC / EQ / Find Buds)
│   │   ├── v-maps.wp2app           #   Vela Maps watch app
│   │   └── vela-nav.wp2app         #   Vela Navigation watch app
│   └── src/                        # Unified Rust Cargo workspace (SDK + cmf-buds + examples)
│       ├── cmf-buds/               #   CMF Buds 2+ watch app Rust source (editable & buildable)
│       ├── cmf-wp2-app/            #   WP2 app ABI & runtime crate
│       ├── cmf-wp2-ui/             #   WP2 LVGL UI toolkit
│       └── examples/               #   Starter/example apps & template target for creating new apps
│
├── watch-faces/
│   └── prebuilt/                   # Drop ANY watch face .bin file here to flash from the menu
│       ├── pixel_fixed.bin         #   Pixel Dig custom watch face
│       └── singularity.bin         #   Singularity custom watch face
│
├── android-app/                    # Self-contained PairFree WatchBridge Android app (Kotlin/Compose/Gradle)
│   ├── app/                        #   Android app + WatchBleLinkAndService + WatchMediaBridge + WatchCallerBridge
│   ├── core/                       #   Protocol-agnostic Bluetooth core
│   ├── protocol/                   #   Device protocol definitions (with bundled generated tables)
│   └── builds/                     #   Prebuilt / local APK output folder
│
└── tools/                          # Unified Python + Rust firmware/BLE tooling
    ├── requirements.txt            #   Tool-local pip requirements
    ├── pyproject.toml              #   uv / PEP 621 project config
    ├── fw/                         #   Rust stub & loader firmware source (wp2-core, wp2-stub, wp2-loader)
    ├── scripts/                    #   build-fw.sh & build-app.sh
    ├── src/cmf_watch_utils/        #   BLE OTA client (MTU=247 + notify dedup), watch CLI, interactive menu
    ├── src/wp2apps/                #   App packer, installer, firmware patcher, OTA image builder
    └── tooling/                    #   fwkit (offline AOTA/ACTH/SDFS/RES inspector & verifier)
```

---

## Installation & Dependencies

### Option A: Automated Setup (Recommended)

Run `./setup.sh` after cloning. It automatically detects what is already installed vs missing:

```bash
git clone https://github.com/vaishnosingh/cmf-watch-suite.git
cd cmf-watch-suite
./setup.sh            # interactive prompts (or ./setup.sh --yes for unattended setup, --check to inspect)
```

What `./setup.sh` handles:
1. **Python (`>= 3.12`) & Packages (`requirements.txt`):**
   - Creates `tools/.venv` using `uv sync` if `uv` is installed, or standard `python3 -m venv` + `pip install -r requirements.txt` if `uv` is not installed.
2. **Rust Toolchain (works whether Rust is already installed or not):**
   - If `cargo` / `rustc` are missing, installs Rust via official `rustup` (`https://sh.rustup.rs`).
   - If Rust is already installed, skips reinstalling Rust and ensures the bare-metal target **`thumbv7em-none-eabi`** is added (`rustup target add thumbv7em-none-eabi`).
   - *(Note: Rust is only needed if you want to build custom firmware or watch apps from source; flashing prebuilt `.bin` / `.wp2app` files works with Python alone.)*
3. **LLVM (`llvm-objcopy`):** Checks/installs `llvm` via `apt`, `dnf`, `pacman`, `zypper`, or `brew` (needed to extract flat `.bin` from Rust ELFs).
4. **`resvg`:** Checks/installs `resvg` (needed when rasterizing `icon.svg` / `widget-icons/*.svg` for watch apps).
5. **Bluetooth & Optional Android Tools:** Verifies `bluetoothctl` / BlueZ on Linux and checks `adb` / `ANDROID_HOME`.

### Option B: Manual Python Setup (`pip` + `requirements.txt`)

If you only want to flash prebuilt firmwares, apps, and watch faces:

```bash
python3 -m venv tools/.venv
tools/.venv/bin/pip install --upgrade pip
tools/.venv/bin/pip install -r requirements.txt
```

And to enable building firmware/apps from Rust source later:

```bash
# If Rust is not installed yet:
curl --proto '=https' --tlsv1.2 -sSf https://sh.rustup.rs | sh -s -- -y
source "$HOME/.cargo/env"

# Whether Rust was just installed or already present:
rustup target add thumbv7em-none-eabi
cargo install resvg --locked   # or install via system package manager
# Plus install 'llvm' via your OS package manager so llvm-objcopy is available
```

---

## Quick Start

Launch the interactive menu-driven suite:

```bash
./watchctl.sh
```

### Direct CLI Shortcuts

```bash
./watchctl.sh setup                                 # Run dependency installer/check
./watchctl.sh menu                                  # Launch interactive menu
./watchctl.sh watch scan                            # Scan nearby BLE watches
./watchctl.sh watch --address <ADDR> pair           # Pair & save BLE authkey
./watchctl.sh ota --image firmware/custom/fw_custom_v2.bin --address <ADDR>
./watchctl.sh apps list --address <ADDR>
./watchctl.sh apps install watch-apps/prebuilt/loader.wp2app --slot loader --address <ADDR>
./watchctl.sh apps install watch-apps/prebuilt/cmf-buds.wp2app --address <ADDR>
./watchctl.sh watch wf-flash watch-faces/prebuilt/singularity.bin   # Auto-scan, connect & flash/replace watchface
./watchctl.sh build-fw 0x10003                      # Build custom firmware from tools/fw/
./watchctl.sh build-app cmf-buds 1                  # Build cmf-buds from Rust source -> prebuilt/
```

---

## Core Workflows

### 1. Firmware Flashing, Backup & Unbricking (`1) Firmware`)

> **Important:** Turn **OFF Bluetooth on your phone** before flashing over BLE from your computer so the phone does not hijack the connection or rotate the authkey mid-transfer.

- **Flash Custom Working Firmware:** Verifies `firmware/custom/fw_custom_v2.bin` (`fwkit verify`) and flashes it cleanly using `ota_client.py` (with Linux BlueZ `mtu=247` negotiation and duplicate notification deduplication).
- **Flash Stock Backup Firmware:** Restores `firmware/backup-stock/JX402_V1.0.0.73.bin`.
- **Recovery / Unbrick Mode:** Use if the watch is stuck on *"Please connect to the app to upgrade again"*:
  1. Run **Recommended Recovery (`a`)** to flash `JX402_V1.0.0.73.bin` cleanly and exit bootloader mode.
  2. Flash `fw_custom_v2.bin` (once on `1.0.0.73`, only the `TEMP.bin` delta ~1.5 MB is pulled).
  3. Reinstall `loader.wp2app` and your watch apps from the Watch Apps menu.
- **Build Firmware from Source:** Compiles `tools/fw/` (`wp2-stub` + `wp2-loader`), patches stock `app.bin`, packs `firmware/custom/fw_built.bin` (leaving `fw_custom_v2.bin` untouched), and verifies it with `fwkit verify`.

### 2. Watch Apps (`2) Watch Apps`)

- **Flashing Prebuilt or Downloaded Apps:** Place any `.wp2app` or `.bin` file into `watch-apps/prebuilt/` (or pass any custom file path in the menu).
  - `.wp2app` packages install directly via `wp2apps install`.
  - `.bin` files are auto-inspected: `WP2A` packages flash directly; raw `.bin` binaries can be packed (`wp2apps pack` with matching `--elf`) and flashed right from the menu.
- **Flash ALL Essential Apps:** Installs `loader.wp2app` (`--slot loader`), `cmf-buds.wp2app`, `v-maps.wp2app`, and `vela-nav.wp2app`.
- **Building from Source:** Builds `cmf-buds` or any crate under `watch-apps/src/` using `cargo build --release --target thumbv7em-none-eabi`, embeds icons (`icon.svg` / `widget-icons/`), packs `.wp2app`, and places the result in `watch-apps/prebuilt/`.
- **Create New App:** Scaffolds a new starter crate in `watch-apps/src/examples/<name>/` and adds it to the Cargo workspace.

### 3. Watch Faces (`3) Watch Faces`)

- Drop any CMF Watch Pro 2 watch face `.bin` into `watch-faces/prebuilt/`.
- Option `1` automatically **scans by watch name (or uses your manual Bluetooth address), connects, and displays all positions (`1..7`)** on the watch:
  - Choose which position (`1..7`) to keep the flashed watch face at:
    - If that **position is already occupied** (even by the exact same watch face ID), it **replaces it automatically**.
    - If that **position is empty**, it **adds it automatically**.
- Option `2` & `3` list or delete installed custom dial IDs.

### Manual Bluetooth Address (Optional)

By default, every tool scans automatically by watch name (`CMF Watch Pro 2` / `CMF Watch 3 Pro`). If you prefer to connect using a specific Bluetooth MAC address:
1. On your watch, go to **Settings**
2. Scroll all the way to the bottom and select **About**
3. Read the **Bluetooth** address (e.g., `AA:BB:CC:DD:EE:FF`)
4. Enter it in `./watchctl.sh` → `4) Watch Tools` → `2) Enter / Clear Watch Bluetooth Address Manually` (or pass `--address <ADDR>` on the CLI).

### 4. PairFree WatchBridge Android App (`android-app/`)

The `android-app/` module contains the PairFree Android app adapted specifically for **CMF Watch Pro 2 ↔ CMF Buds 2 Plus**:
- **Media Bridge (`WatchMediaBridge`):** Track title/artist, playback state, seekbar (`0..1000`), volume, and 48×48 RGB332 album art.
- **Buds Control (`BudsWatchProtocol`):** ANC mode (`ANC / Transparency / Off`), ANC strength, EQ preset, Ultra Bass, Low Latency, Spatial Audio, In-Ear Detection, Find My Buds, battery telemetry.
- **Caller & Call Bridge (`WatchCallerBridge`):** Saved contact name resolution & call notifications.

#### Automated APK Builds with GitHub Actions
Push changes or trigger **GitHub Actions → `Build PairFree Android Bridge APK` → `Run workflow`** (`.github/workflows/build-android-apk.yml`). It runs `:app:testDebugUnitTest`, `:app:assembleDebug`, and `:app:assembleRelease` and uploads `PairFree-WatchBridge-debug.apk` and `PairFree-WatchBridge-release-unsigned.apk` as downloadable artifacts.

#### Local Android Build & Phone Setup
From `./watchctl.sh` → **5) Android App**:
1. Build Debug APK locally (`./gradlew :app:assembleDebug`)
2. Run WatchBridge unit tests (`./gradlew :app:testDebugUnitTest`)
3. Install APK via ADB (`adb install -r android-app/builds/PairFree-WatchBridge-debug.apk`)
4. Grant permissions (`READ_CONTACTS`, `READ_PHONE_STATE`, `READ_CALL_LOG`, `POST_NOTIFICATIONS`) & enable **Settings → Notifications → Notification access → PairFree**.

---

## Troubleshooting

- **Watch stuck on *"Please connect to the app to upgrade again"*:** Use `1) Firmware -> 3) Recovery / Unbrick Mode -> a)` with phone Bluetooth **OFF**.
- **OTA disconnects at `INIT2` (`no A040`):** Your saved BLE `authkey` is stale because the phone re-paired. Run `4) Watch Tools -> 3) Pair Watch & Save Fresh Authkey`.
- **Apps missing after firmware flash:** Always install `watch-apps/prebuilt/loader.wp2app` (`--slot loader`) first, then install your apps.
- **Missing track/call metadata on watch:** Enable **Notification access** for PairFree on your phone and allow Contacts/Phone permissions.
