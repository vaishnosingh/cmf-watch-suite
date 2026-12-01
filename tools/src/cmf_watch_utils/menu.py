"""Interactive menu-driven CLI for CMF Watch Suite (firmware, apps, watch faces, recovery, Android bridge)."""

from __future__ import annotations

import json
import os
from pathlib import Path
import shutil
import subprocess
import sys

from . import cmf_watch as cw
from .paths import REPO_ROOT, TOOLS_DIR

FIRMWARE_STOCK_DIR = REPO_ROOT / "firmware" / "backup-stock"
FIRMWARE_CUSTOM_DIR = REPO_ROOT / "firmware" / "custom"
WATCH_APPS_PREBUILT = REPO_ROOT / "watch-apps" / "prebuilt"
WATCH_APPS_SRC = REPO_ROOT / "watch-apps" / "src"
WATCH_FACES_PREBUILT = REPO_ROOT / "watch-faces" / "prebuilt"
WATCH_FACES_PROJECTS = REPO_ROOT / "watch-faces" / "projects"
ANDROID_DIR = REPO_ROOT / "android-app"
ANDROID_BUILDS = ANDROID_DIR / "builds"
SCRIPTS_DIR = TOOLS_DIR / "scripts"

CYAN = "\033[36m"
GREEN = "\033[32m"
YELLOW = "\033[33m"
RED = "\033[31m"
BOLD = "\033[1m"
DIM = "\033[2m"
RESET = "\033[0m"


def _c(color: str, text: str) -> str:
    return f"{color}{text}{RESET}" if sys.stdout.isatty() else text


def pause(msg: str = "Press Enter to continue...") -> None:
    try:
        input(_c(DIM, f"\n{msg}"))
    except (EOFError, KeyboardInterrupt):
        print()


def ask(prompt: str, default: str | None = None) -> str:
    suffix = f" [{default}]" if default is not None else ""
    try:
        val = input(f"{prompt}{suffix}: ").strip()
    except (EOFError, KeyboardInterrupt):
        print()
        return default if default is not None else ""
    return val if val else (default or "")


def confirm(prompt: str, default: bool = False) -> bool:
    hint = "Y/n" if default else "y/N"
    ans = ask(f"{prompt} ({hint})").lower()
    if not ans:
        return default
    return ans in ("y", "yes")


def load_watch_state() -> dict:
    return cw.load_state()


def get_address(required: bool = False) -> str | None:
    """Return an explicitly pinned watch address if configured; None means scan dynamically by watch name."""
    st = load_watch_state()
    addr = st.get("pinned_address") or None
    if addr or not required:
        return addr
    return None


def run_cmd(cmd: list[str], cwd: Path | None = None, env: dict[str, str] | None = None) -> int:
    merged_env = os.environ.copy()
    if env:
        merged_env.update(env)
    print(_c(DIM, f"$ {' '.join(cmd)}"))
    try:
        res = subprocess.run(cmd, cwd=str(cwd or REPO_ROOT), env=merged_env)
        return res.returncode
    except KeyboardInterrupt:
        print(_c(YELLOW, "\nInterrupted by user."))
        return 130
    except Exception as exc:
        print(_c(RED, f"Command failed: {exc}"))
        return 1


def run_cmf_watch(args: list[str]) -> int:
    return run_cmd([sys.executable, "-m", "cmf_watch_utils.cmf_watch", *args], cwd=TOOLS_DIR)


def run_wp2apps(args: list[str]) -> int:
    return run_cmd([sys.executable, "-m", "wp2apps.cli", *args], cwd=TOOLS_DIR)


def run_fwkit(args: list[str]) -> int:
    return run_cmd([sys.executable, "-m", "fwkit.cli", *args], cwd=TOOLS_DIR)


def run_ota_client(image: Path, address: str | None, pipeline: int = 1, extra: list[str] | None = None) -> int:
    cmd = [
        sys.executable, "-m", "cmf_watch_utils.ota_client",
        "--image", str(image),
        "--pipeline", str(pipeline),
        "-v",
    ]
    if address:
        cmd.extend(["--address", address])
    if extra:
        cmd.extend(extra)
    return run_cmd(cmd, cwd=TOOLS_DIR)


def pick_file(directory: Path, patterns: tuple[str, ...], label: str) -> Path | None:
    files = sorted(
        p for p in directory.iterdir()
        if p.is_file() and p.suffix.lower() in patterns
    ) if directory.is_dir() else []
    print(_c(BOLD, f"\nAvailable {label} in {directory.relative_to(REPO_ROOT)}/:"))
    for idx, p in enumerate(files, 1):
        size_mb = p.stat().st_size / (1024 * 1024)
        size_str = f"{size_mb:.1f} MB" if size_mb >= 1.0 else f"{p.stat().st_size / 1024:.1f} KB"
        print(f"  {idx}) {p.name} ({size_str})")
    print("  m) Enter custom file path")
    print("  0) Cancel")
    choice = ask("Select option", "1" if files else "m")
    if choice in ("0", ""):
        return None
    if choice.lower() == "m":
        raw = ask("Full file path")
        p = Path(raw).expanduser().resolve()
        if not p.is_file():
            print(_c(RED, f"File not found: {p}"))
            return None
        return p
    if choice.isdigit() and 1 <= int(choice) <= len(files):
        return files[int(choice) - 1]
    print(_c(RED, "Invalid choice."))
    return None


def find_adb() -> str | None:
    candidates = [
        shutil.which("adb"),
        str(Path.home() / "Android/Sdk/platform-tools/adb"),
    ]
    for c in candidates:
        if c and Path(c).is_file():
            return c
    return None


def find_jdk() -> str | None:
    if os.environ.get("JAVA_HOME") and (Path(os.environ["JAVA_HOME"]) / "bin/java").is_file():
        return os.environ["JAVA_HOME"]
    jdks_dir = Path.home() / ".jdks"
    if jdks_dir.is_dir():
        for d in sorted(jdks_dir.iterdir(), reverse=True):
            if (d / "bin/java").is_file():
                return str(d)
    java_bin = shutil.which("java")
    if java_bin:
        return str(Path(java_bin).resolve().parents[1])
    return None


def find_android_sdk() -> str | None:
    for env_key in ("ANDROID_HOME", "ANDROID_SDK_ROOT"):
        val = os.environ.get(env_key)
        if val and Path(val).is_dir():
            return val
    default = Path.home() / "Android/Sdk"
    return str(default) if default.is_dir() else None


def flash_firmware_flow(image: Path, recovery: bool = False) -> None:
    print(_c(BOLD, f"\n==> Verifying firmware image: {image.name}"))
    if run_fwkit(["verify", str(image)]) != 0:
        print(_c(RED, "Image failed fwkit verification. Aborting flash."))
        return
    addr = get_address(required=False)
    if recovery:
        print(_c(YELLOW, "\n[RECOVERY MODE NOTES]"))
        print("1. Turn OFF Bluetooth on your phone so it does not hijack the BLE link.")
        print("2. Keep the watch close to your computer (on charger if battery is low).")
        print("3. Using --pipeline 1 with MTU=247 + duplicate-frame filtering.")
        if not load_watch_state().get("authkey"):
            print(_c(YELLOW, "No authkey saved — attempting pair first..."))
            pair_args = ["--address", addr] if addr else []
            run_cmf_watch([*pair_args, "pair"])
            addr = get_address(required=False)
    else:
        print(_c(YELLOW, "Tip: Turn OFF phone Bluetooth before flashing so the phone does not interfere."))
    if not confirm(f"Start OTA flash of {image.name} to {addr or 'auto-detected watch'}?", default=True):
        return
    rc = run_ota_client(image, addr, pipeline=1)
    if rc == 0:
        print(_c(GREEN, "\nOTA client finished. Watch should verify and reboot automatically."))
    else:
        print(_c(RED, f"\nOTA exited with code {rc}."))
        if not recovery:
            print(_c(YELLOW, "If authkey was stale (no A040), re-pair from Tools menu or use Recovery Mode."))


def firmware_menu() -> None:
    while True:
        print(_c(BOLD + CYAN, "\n--- FIRMWARE MENU ---"))
        print("  1) Flash Custom Working Firmware (firmware/custom/)")
        print("  2) Flash Stock Backup Firmware (firmware/backup-stock/)")
        print("  3) Recovery / Unbrick Mode (watch stuck on 'please connect to app')")
        print("  4) Build Custom Firmware from Source (tools/fw -> firmware/custom/fw_built.bin)")
        print("  5) Verify All Local Firmware Images (fwkit verify)")
        print("  0) Back")
        ch = ask("Choice", "0")
        if ch == "1":
            img = pick_file(FIRMWARE_CUSTOM_DIR, (".bin",), "custom firmware (.bin)")
            if img:
                flash_firmware_flow(img, recovery=False)
            pause()
        elif ch == "2":
            img = pick_file(FIRMWARE_STOCK_DIR, (".bin",), "stock backup firmware (.bin)")
            if img:
                flash_firmware_flow(img, recovery=False)
            pause()
        elif ch == "3":
            print(_c(BOLD + YELLOW, "\n=== RECOVERY / UNBRICK MODE ==="))
            print("  a) Recommended: Flash Stock Backup first (clean recovery), then Custom FW + Apps")
            print("  b) Flash any firmware (.bin) directly in recovery mode")
            print("  c) Force fresh BLE pair/authkey first")
            print("  d) Enter Watch Bluetooth Address manually (Settings -> About -> Bluetooth)")
            sub = ask("Select recovery step", "a").lower()
            if sub == "d":
                enter_manual_ble_address()
            elif sub == "c":
                addr = get_address(required=False)
                run_cmf_watch([*(["--address", addr] if addr else []), "pair"])
            elif sub == "a":
                stock = FIRMWARE_STOCK_DIR / "JX402_V1.0.0.73.bin"
                if not stock.is_file():
                    stock = pick_file(FIRMWARE_STOCK_DIR, (".bin",), "stock backup firmware (.bin)")
                if stock:
                    flash_firmware_flow(stock, recovery=True)
                    custom = FIRMWARE_CUSTOM_DIR / "fw_custom_v2.bin"
                    if custom.is_file() and confirm("Wait for watch to boot, then flash custom firmware fw_custom_v2.bin now?", default=False):
                        flash_firmware_flow(custom, recovery=False)
            elif sub == "b":
                pool = sorted(
                    [*FIRMWARE_CUSTOM_DIR.glob("*.bin"), *FIRMWARE_STOCK_DIR.glob("*.bin")]
                )
                for i, p in enumerate(pool, 1):
                    print(f"  {i}) {p.relative_to(REPO_ROOT)} ({p.stat().st_size // (1024*1024)} MB)")
                sel = ask("Select firmware index (or path)")
                img = pool[int(sel) - 1] if sel.isdigit() and 1 <= int(sel) <= len(pool) else Path(sel).expanduser()
                if img.is_file():
                    flash_firmware_flow(img, recovery=True)
                else:
                    print(_c(RED, f"Not found: {img}"))
            pause()
        elif ch == "4":
            ver = ask("Version code hex (must exceed watch version if updating)", "0x10003")
            run_cmd(["bash", str(SCRIPTS_DIR / "build-fw.sh"), ver], cwd=REPO_ROOT)
            pause()
        elif ch == "5":
            for p in sorted([*FIRMWARE_STOCK_DIR.glob("*.bin"), *FIRMWARE_CUSTOM_DIR.glob("*.bin")]):
                if p.name.startswith("app_"):
                    continue
                print(f"Checking {p.relative_to(REPO_ROOT)}...")
                run_fwkit(["verify", str(p)])
            pause()
        elif ch == "0":
            return


def _inspect_app_package(path: Path) -> str:
    magic = path.read_bytes()[:8]
    if magic[:4] == b"WP2A":
        return "wp2app"
    if magic[:8] == b"ACTHHTCA":
        return "acth_firmware"
    if magic[:4] == b"AOTA":
        return "aota_firmware"
    return "raw_bin"


def _flash_single_app(path: Path, addr: str | None) -> None:
    kind = _inspect_app_package(path)
    slot_arg: list[str] = []
    pkg_to_flash = path

    if kind in ("acth_firmware", "aota_firmware"):
        print(_c(RED, f"{path.name} is a firmware image ({kind}), not a watch app. Flash it from the Firmware menu."))
        return

    if kind == "raw_bin":
        print(_c(YELLOW, f"{path.name} is a raw .bin (not yet wrapped as .wp2app)."))
        if not confirm("Pack this .bin into a .wp2app package before flashing?", default=True):
            return
        name = ask("App short name (<= 23 ASCII chars)", path.stem)
        ver = ask("Numeric package version", "1")
        elf_guess = WATCH_APPS_SRC / "target/thumbv7em-none-eabi/release" / name
        elf_str = ask("Path to matching linked ELF (--elf)", str(elf_guess) if elf_guess.is_file() else "")
        if not elf_str or not Path(elf_str).expanduser().is_file():
            print(_c(RED, "A linked ELF with relocations (--elf) is required to pack a raw .bin into .wp2app."))
            return
        packed = WATCH_APPS_PREBUILT / f"{name}.wp2app"
        rc = run_wp2apps(["pack", str(path), "--elf", str(Path(elf_str).expanduser()), "--name", name, "--version", ver, "--output", str(packed)])
        if rc != 0:
            return
        pkg_to_flash = packed

    print(_c(DIM, f"Inspecting {pkg_to_flash.name}:"))
    run_wp2apps(["info", str(pkg_to_flash)])
    if "loader" in pkg_to_flash.name.lower():
        slot_arg = ["--slot", "loader"]
    else:
        custom_slot = ask("Target slot (leave blank for auto, or 0..15 / loader)", "")
        if custom_slot:
            slot_arg = ["--slot", custom_slot]
    run_wp2apps(["install", str(pkg_to_flash), *_wp2apps_target_args(addr), *slot_arg])


def _list_rust_crates() -> list[str]:
    crates = []
    if (WATCH_APPS_SRC / "cmf-buds/Cargo.toml").is_file():
        crates.append("cmf-buds")
    ex_dir = WATCH_APPS_SRC / "examples"
    if ex_dir.is_dir():
        for d in sorted(ex_dir.iterdir()):
            if (d / "Cargo.toml").is_file():
                crates.append(d.name)
    return crates


def _scaffold_new_app() -> None:
    name = ask("New app crate slug (lowercase, hyphens allowed, e.g. my-timer)").strip()
    if not name or not all(c.isalnum() or c == "-" for c in name):
        print(_c(RED, "Invalid crate name."))
        return
    dest = WATCH_APPS_SRC / "examples" / name
    if dest.exists():
        print(_c(RED, f"Directory already exists: {dest}"))
        return
    hello = WATCH_APPS_SRC / "examples" / "hello"
    shutil.copytree(hello, dest)
    cargo_toml = dest / "Cargo.toml"
    cargo_toml.write_text(cargo_toml.read_text().replace('"hello"', f'"{name}"'))
    ws_cargo = WATCH_APPS_SRC / "Cargo.toml"
    ws_txt = ws_cargo.read_text()
    member_entry = f'    "examples/{name}",\n'
    if member_entry not in ws_txt:
        ws_cargo.write_text(ws_txt.replace("]\n", f"{member_entry}]\n", 1))
    print(_c(GREEN, f"Created starter app at {dest.relative_to(REPO_ROOT)}/"))
    print("Edit src/main.rs, then build & flash it from Option 6!")


def _wp2apps_target_args(addr: str | None) -> list[str]:
    return ["--address", addr] if addr else []


def watch_apps_menu() -> None:
    while True:
        print(_c(BOLD + CYAN, "\n--- WATCH APPS MENU (.wp2app / .bin / Rust SDK) ---"))
        print("  1) Flash ALL Essential Apps (loader -> cmf-buds -> v-maps -> vela-nav)")
        print("  2) Flash a Single App (.wp2app or .bin from watch-apps/prebuilt/ or custom path)")
        print("  3) List Apps Installed on Watch")
        print("  4) Remove App from Watch Slot")
        print("  5) Reorder Apps Menu in Loader & Flash Loader")
        print("  6) Build Watch App from Rust Source -> watch-apps/prebuilt/<name>.wp2app")
        print("  7) Create New Starter Watch App (Rust template)")
        print("  0) Back")
        ch = ask("Choice", "0")
        if ch == "1":
            addr = get_address()
            targs = _wp2apps_target_args(addr)
            order_names = ["loader.wp2app", "cmf-buds.wp2app", "v-maps.wp2app", "vela-nav.wp2app"]
            for fname in order_names:
                p = WATCH_APPS_PREBUILT / fname
                if p.is_file():
                    slot_args = ["--slot", "loader"] if fname == "loader.wp2app" else []
                    print(_c(BOLD, f"\n==> Installing {fname} (scanning by watch name)..."))
                    run_wp2apps(["install", str(p), *targs, *slot_args])
                else:
                    print(_c(YELLOW, f"Skipping missing {fname}"))
            pause()
        elif ch == "2":
            p = pick_file(WATCH_APPS_PREBUILT, (".wp2app", ".bin"), "watch apps (.wp2app / .bin)")
            if p:
                _flash_single_app(p, get_address())
            pause()
        elif ch == "3":
            run_wp2apps(["list", *_wp2apps_target_args(get_address())])
            pause()
        elif ch == "4":
            slot = ask("Slot to remove (0..15 or loader)")
            if slot:
                run_wp2apps(["remove", "--slot", slot, *_wp2apps_target_args(get_address())])
            pause()
        elif ch == "5":
            loader = WATCH_APPS_PREBUILT / "loader.wp2app"
            if not loader.is_file():
                print(_c(RED, f"Loader not found at {loader}"))
            else:
                names = ask("Space-separated app names in desired order (blank = slot order)", "cmf-buds v-maps vela-nav")
                out_loader = WATCH_APPS_PREBUILT / "loader-ordered.wp2app"
                rc = run_wp2apps(["order", str(loader), *names.split(), "--output", str(out_loader)])
                if rc == 0 and confirm("Install reordered loader to watch now?", default=True):
                    run_wp2apps(["install", str(out_loader), "--slot", "loader", *_wp2apps_target_args(get_address())])
            pause()
        elif ch == "6":
            crates = _list_rust_crates()
            for i, c in enumerate(crates, 1):
                print(f"  {i}) {c}")
            sel = ask("Select crate to build", "1")
            if sel.isdigit() and 1 <= int(sel) <= len(crates):
                crate = crates[int(sel) - 1]
                ver = ask("Numeric version for package", "1")
                run_cmd(["bash", str(SCRIPTS_DIR / "build-app.sh"), crate, ver], cwd=REPO_ROOT)
            pause()
        elif ch == "7":
            _scaffold_new_app()
            pause()
        elif ch == "0":
            return


def enter_manual_ble_address() -> str | None:
    """Show on-watch instructions and let user manually enter or clear a Bluetooth MAC address."""
    import re
    st = load_watch_state()
    current = st.get("pinned_address") or "Auto-scan by watch name"
    print(_c(BOLD + CYAN, "\n--- MANUAL WATCH BLUETOOTH ADDRESS ---"))
    print(_c(BOLD, "How to view Bluetooth address on your CMF Watch:"))
    print("  1. On your watch, open " + _c(YELLOW, "Settings"))
    print("  2. Scroll all the way to the bottom and select " + _c(YELLOW, "About"))
    print("  3. Look at the " + _c(YELLOW, "Bluetooth") + " field (e.g. AA:BB:CC:DD:EE:FF)")
    print(f"\n  Current target: {_c(GREEN, current)}")
    print("  Enter the Bluetooth address below, 'auto' to auto-scan by watch name, or blank to cancel.")
    raw = ask("Bluetooth address (or 'auto')")
    if not raw:
        return st.get("pinned_address") or None
    if raw.lower() in ("auto", "clear", "none"):
        st.pop("pinned_address", None)
        cw.save_state(st)
        print(_c(GREEN, "Switched back to Auto-scan by watch name."))
        return None
    norm = raw.strip().replace("-", ":").upper()
    if not re.fullmatch(r"([0-9A-F]{2}:){5}[0-9A-F]{2}", norm) and len(norm) < 8:
        print(_c(RED, f"'{raw}' does not look like a valid Bluetooth address (expected AA:BB:CC:DD:EE:FF)."))
        return st.get("pinned_address") or None
    st["pinned_address"] = norm
    cw.save_state(st)
    print(_c(GREEN, f"Saved manual Watch Bluetooth address: {norm}"))
    return norm


def watch_faces_menu() -> None:
    while True:
        print(_c(BOLD + CYAN, "\n--- WATCH FACES MENU (.bin & High-Level Studio) ---"))
        print("  1) Flash a Watch Face (auto-scan -> choose slot position -> add or replace)")
        print("  2) List Installed Watch Face IDs on Watch")
        print("  3) Delete a Watch Face")
        print("  4) Decompile a .bin Watch Face -> High-Level watchface.py + PNGs")
        print("  5) Decompile ALL prebuilt .bin Watch Faces -> watch-faces/projects/")
        print("  6) Compile a High-Level Project (watchface.py) -> prebuilt/.bin")
        print("  7) Compile ALL High-Level Projects -> prebuilt/.bin")
        print("  8) Launch Watchface Studio Web GUI (http://localhost:12000)")
        print("  0) Back")
        ch = ask("Choice", "0")
        if ch == "1":
            wf = pick_file(WATCH_FACES_PREBUILT, (".bin",), "watch faces (.bin)")
            if wf:
                addr = get_address(required=False)
                addr_args = ["--address", addr] if addr else []
                run_cmf_watch([*addr_args, "wf-flash", str(wf), "--old-id", "auto"])
            pause()
        elif ch == "2":
            addr = get_address(required=False)
            addr_args = ["--address", addr] if addr else []
            run_cmf_watch([*addr_args, "wf-dials"])
            pause()
        elif ch == "3":
            addr = get_address(required=False)
            addr_args = ["--address", addr] if addr else []
            cands = cw._known_watchface_candidates([])
            if cands:
                print(_c(BOLD, "\nKnown / previously flashed watch faces:"))
                for i, (did, label) in enumerate(cands, 1):
                    print(f"  {i}) {label}  [id={did} / 0x{did:08x}]")
                print("  m) Enter dial ID manually")
                print("  0) Cancel")
                sel = ask("Choose watch face to delete", "0")
                if sel in ("0", ""):
                    continue
                if sel.isdigit() and 1 <= int(sel) <= len(cands):
                    dial_id_val = str(cands[int(sel) - 1][0])
                elif sel.lower() == "m":
                    dial_id_val = ask("Dial ID to delete (decimal or 0x... hex)")
                else:
                    print(_c(RED, "Invalid selection."))
                    pause()
                    continue
            else:
                dial_id_val = ask("Dial ID to delete (decimal or 0x... hex)")
            if dial_id_val:
                run_cmf_watch([*addr_args, "wf-delete", "--id", dial_id_val])
            pause()
        elif ch == "4":
            wf = pick_file(WATCH_FACES_PREBUILT, (".bin",), "watch faces (.bin)")
            if wf:
                run_cmd([sys.executable, "-m", "cmf_watch_utils.wf_lang", "decompile", str(wf)], cwd=TOOLS_DIR)
            pause()
        elif ch == "5":
            run_cmd([sys.executable, "-m", "cmf_watch_utils.wf_lang", "decompile", "--all"], cwd=TOOLS_DIR)
            pause()
        elif ch == "6":
            projs = sorted(p for p in WATCH_FACES_PROJECTS.iterdir() if p.is_dir() and (p / "watchface.py").is_file()) if WATCH_FACES_PROJECTS.is_dir() else []
            if not projs:
                print(_c(YELLOW, f"No watchface projects found in {WATCH_FACES_PROJECTS}. Run option 4 or 5 first."))
            else:
                print(_c(BOLD, "\nAvailable Watch Face Projects:"))
                for i, p in enumerate(projs, 1):
                    print(f"  {i}) {p.name}")
                print("  0) Cancel")
                sel = ask("Choose project to compile", "0")
                if sel.isdigit() and 1 <= int(sel) <= len(projs):
                    run_cmd([sys.executable, "-m", "cmf_watch_utils.wf_lang", "compile", str(projs[int(sel) - 1])], cwd=TOOLS_DIR)
            pause()
        elif ch == "7":
            run_cmd([sys.executable, "-m", "cmf_watch_utils.wf_lang", "compile", "--all"], cwd=TOOLS_DIR)
            pause()
        elif ch == "8":
            print(_c(GREEN, "Starting Watchface Studio at http://localhost:12000 (Ctrl+C to stop)..."))
            run_cmd([sys.executable, "-m", "cmf_watch_utils.wf_studio", "--port", "12000"], cwd=TOOLS_DIR)
            pause()
        elif ch == "0":
            return


def watch_tools_menu() -> None:
    while True:
        print(_c(BOLD + CYAN, "\n--- WATCH CONNECTION & DIAGNOSTICS ---"))
        print("  1) Scan Nearby BLE Devices")
        print("  2) Enter / Clear Watch Bluetooth Address Manually (with watch guide)")
        print("  3) Pair Watch & Save Fresh Authkey")
        print("  4) Watch Info & AT Telemetry (version, serial, battery, sensors)")
        print("  5) Sync Watch Time")
        print("  0) Back")
        ch = ask("Choice", "0")
        if ch == "1":
            run_cmf_watch(["scan"])
            pause()
        elif ch == "2":
            enter_manual_ble_address()
            pause()
        elif ch == "3":
            addr = get_address(required=False)
            run_cmf_watch([*(["--address", addr] if addr else []), "pair"])
            pause()
        elif ch == "4":
            addr = get_address(required=False)
            run_cmf_watch([*(["--address", addr] if addr else []), "info"])
            pause()
        elif ch == "5":
            addr = get_address(required=False)
            run_cmf_watch([*(["--address", addr] if addr else []), "sync"])
            pause()
        elif ch == "0":
            return


def android_menu() -> None:
    while True:
        print(_c(BOLD + CYAN, "\n--- ANDROID BRIDGE APP (PairFree WatchBridge) ---"))
        print("  1) Build Debug APK Locally (copies output to android-app/builds/)")
        print("  2) Run WatchBridge Unit Tests (:app:testDebugUnitTest)")
        print("  3) Install APK to Connected Phone via ADB")
        print("  4) Open Notification Access & Grant Permissions on Phone (ADB)")
        print("  0) Back")
        ch = ask("Choice", "0")
        jdk = find_jdk()
        sdk = find_android_sdk()
        gradle_env = {}
        if jdk:
            gradle_env["JAVA_HOME"] = jdk
        if sdk:
            gradle_env["ANDROID_HOME"] = sdk

        if ch == "1":
            if not sdk:
                print(_c(RED, "Android SDK not found. Set ANDROID_HOME or push to GitHub to build via GitHub Actions."))
            else:
                rc = run_cmd(["./gradlew", ":app:assembleDebug", "--no-daemon"], cwd=ANDROID_DIR, env=gradle_env)
                apk = ANDROID_DIR / "app/build/outputs/apk/debug/app-debug.apk"
                if rc == 0 and apk.is_file():
                    ANDROID_BUILDS.mkdir(parents=True, exist_ok=True)
                    dest = ANDROID_BUILDS / "PairFree-WatchBridge-debug.apk"
                    shutil.copy2(apk, dest)
                    print(_c(GREEN, f"APK built -> {dest.relative_to(REPO_ROOT)}"))
            pause()
        elif ch == "2":
            if not sdk:
                print(_c(RED, "Android SDK not found. Set ANDROID_HOME."))
            else:
                run_cmd(["./gradlew", ":app:testDebugUnitTest", "--no-daemon"], cwd=ANDROID_DIR, env=gradle_env)
            pause()
        elif ch == "3":
            adb = find_adb()
            apk = ANDROID_BUILDS / "PairFree-WatchBridge-debug.apk"
            if not adb:
                print(_c(RED, "adb not found in PATH or ~/Android/Sdk/platform-tools/adb."))
            elif not apk.is_file():
                print(_c(RED, f"APK not found at {apk}. Build it first (Option 1)."))
            else:
                run_cmd([adb, "devices"])
                run_cmd([adb, "install", "-r", str(apk)])
            pause()
        elif ch == "4":
            adb = find_adb()
            if not adb:
                print(_c(RED, "adb not found."))
            else:
                pkg = "io.github.omegadestroyer.pairfree"
                for perm in (
                    "android.permission.READ_CONTACTS",
                    "android.permission.READ_PHONE_STATE",
                    "android.permission.READ_CALL_LOG",
                    "android.permission.POST_NOTIFICATIONS",
                ):
                    run_cmd([adb, "shell", "pm", "grant", pkg, perm])
                print(_c(YELLOW, "Opening Notification Listener Settings on phone — enable PairFree there:"))
                run_cmd([adb, "shell", "am", "start", "-a", "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"])
            pause()
        elif ch == "0":
            return


def print_banner() -> None:
    st = load_watch_state()
    pinned = st.get("pinned_address")
    target_label = f"Pinned {pinned}" if pinned else "Auto-scan by watch name"
    has_key = "yes" if st.get("authkey") else "no"
    n_stock = len(list(FIRMWARE_STOCK_DIR.glob("*.bin"))) if FIRMWARE_STOCK_DIR.is_dir() else 0
    n_custom = len([p for p in FIRMWARE_CUSTOM_DIR.glob("*.bin") if not p.name.startswith("app_")]) if FIRMWARE_CUSTOM_DIR.is_dir() else 0
    n_apps = len([p for p in WATCH_APPS_PREBUILT.iterdir() if p.suffix in (".wp2app", ".bin")]) if WATCH_APPS_PREBUILT.is_dir() else 0
    n_faces = len(list(WATCH_FACES_PREBUILT.glob("*.bin"))) if WATCH_FACES_PREBUILT.is_dir() else 0
    has_apk = "ready" if (ANDROID_BUILDS / "PairFree-WatchBridge-debug.apk").is_file() else "missing"

    print(_c(BOLD + CYAN, "\n============================================================"))
    print(_c(BOLD + CYAN, "          CMF WATCH PRO 2 — UNIFIED CONTROL SUITE"))
    print(_c(BOLD + CYAN, "============================================================"))
    print(f"  Watch Target  : {_c(GREEN, target_label)}   | Authkey: {has_key}")
    print(f"  Assets        : Stock FW={n_stock} | Custom FW={n_custom} | Apps={n_apps} | Faces={n_faces} | APK={has_apk}")
    print(_c(CYAN, "------------------------------------------------------------"))


def main() -> None:
    while True:
        print_banner()
        print("  1) Firmware (Flash Custom / Flash Stock / Recovery Unbrick / Build)")
        print("  2) Watch Apps (Flash .wp2app or .bin / List / Build / Create New)")
        print("  3) Watch Faces (Flash .bin / List / Delete)")
        print("  4) Watch Tools (Scan / Pair / Info / Sync)")
        print("  5) Android App (PairFree WatchBridge Build / ADB Install / Permissions)")
        print("  0) Exit")
        ch = ask("\nSelect menu", "0")
        if ch == "1":
            firmware_menu()
        elif ch == "2":
            watch_apps_menu()
        elif ch == "3":
            watch_faces_menu()
        elif ch == "4":
            watch_tools_menu()
        elif ch == "5":
            android_menu()
        elif ch in ("0", ""):
            print("Bye!")
            return


if __name__ == "__main__":
    main()
