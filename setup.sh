#!/usr/bin/env bash
set -euo pipefail

SUITE_ROOT="$(cd "$(dirname "$0")" && pwd)"
TOOLS_ROOT="$SUITE_ROOT/tools"

AUTO_YES=0
CHECK_ONLY=0
for arg in "$@"; do
    case "$arg" in
        -y|--yes) AUTO_YES=1 ;;
        --check)  CHECK_ONLY=1 ;;
        -h|--help)
            echo "Usage: $0 [--yes|-y] [--check]"
            echo "  --yes, -y   Automatically install missing dependencies without prompting"
            echo "  --check     Only inspect dependencies and print status without modifying anything"
            exit 0
            ;;
        *)
            echo "Unknown option: $arg" >&2
            exit 1
            ;;
    esac
done

export PATH="$HOME/.local/bin:$HOME/.cargo/bin:/opt/homebrew/opt/llvm/bin:/usr/local/opt/llvm/bin:$PATH"
[ -f "$HOME/.cargo/env" ] && . "$HOME/.cargo/env" || true

ask_install() {
    local prompt="$1"
    if [ "$CHECK_ONLY" -eq 1 ]; then
        return 1
    fi
    if [ "$AUTO_YES" -eq 1 ]; then
        return 0
    fi
    read -r -p "$prompt [Y/n]: " ans || true
    case "${ans:-Y}" in
        y|Y|yes|YES|"") return 0 ;;
        *) return 1 ;;
    esac
}

detect_pkg_mgr() {
    if command -v apt-get >/dev/null 2>&1; then echo "apt"
    elif command -v dnf >/dev/null 2>&1; then echo "dnf"
    elif command -v pacman >/dev/null 2>&1; then echo "pacman"
    elif command -v zypper >/dev/null 2>&1; then echo "zypper"
    elif command -v brew >/dev/null 2>&1; then echo "brew"
    else echo "unknown"
    fi
}

find_llvm_objcopy() {
    if command -v llvm-objcopy >/dev/null 2>&1; then
        command -v llvm-objcopy
        return 0
    fi
    for candidate in /usr/bin/llvm-objcopy-* /usr/lib/llvm-*/bin/llvm-objcopy; do
        if [ -x "$candidate" ]; then
            echo "$candidate"
            return 0
        fi
    done
    return 1
}

echo "============================================================"
echo "        CMF Watch Pro 2 Unified Suite — Setup Check"
echo "============================================================"

PKG_MGR="$(detect_pkg_mgr)"
echo "OS: $(uname -s) ($(uname -m)) | Package manager: $PKG_MGR"
echo

# 1. Python 3.12+
echo "[1/6] Checking Python (>= 3.12)..."
if command -v python3 >/dev/null 2>&1; then
    PY_VER="$(python3 -c 'import sys; print(f"{sys.version_info.major}.{sys.version_info.minor}")')"
    PY_OK="$(python3 -c 'import sys; print(1 if sys.version_info >= (3, 12) else 0)')"
    if [ "$PY_OK" -eq 1 ]; then
        echo "  OK: python3 $PY_VER ($(command -v python3))"
    else
        echo "  WARN: python3 $PY_VER found, but >= 3.12 is recommended."
    fi
else
    echo "  MISSING: python3 not found. Please install Python 3.12+ first."
    exit 1
fi

# 2. Python virtual environment (uv or pip + requirements.txt)
echo "[2/6] Setting up Python environment in tools/.venv..."
if [ "$CHECK_ONLY" -eq 1 ]; then
    if [ -x "$TOOLS_ROOT/.venv/bin/python" ]; then
        echo "  OK: tools/.venv exists"
    else
        echo "  MISSING: tools/.venv not initialized (run ./setup.sh)"
    fi
else
    if command -v uv >/dev/null 2>&1; then
        echo "  Using uv ($(command -v uv))..."
        (cd "$TOOLS_ROOT" && uv sync)
    else
        echo "  uv not found; using standard python3 -m venv + requirements.txt..."
        if [ ! -d "$TOOLS_ROOT/.venv" ]; then
            python3 -m venv "$TOOLS_ROOT/.venv"
        fi
        "$TOOLS_ROOT/.venv/bin/pip" install --upgrade pip
        "$TOOLS_ROOT/.venv/bin/pip" install -r "$SUITE_ROOT/requirements.txt"
    fi
    echo "  OK: Python tools ready in tools/.venv"
fi

# 3. Rust + thumbv7em-none-eabi target (handles both installed and uninstalled cases)
echo "[3/6] Checking Rust toolchain (cargo, rustc, rustup)..."
if command -v cargo >/dev/null 2>&1 && command -v rustc >/dev/null 2>&1; then
    echo "  OK: $(rustc --version)"
else
    echo "  MISSING: Rust (cargo/rustc) is not installed."
    if ask_install "  Install Rust via official rustup installer now?"; then
        curl --proto '=https' --tlsv1.2 -sSf https://sh.rustup.rs | sh -s -- -y
        [ -f "$HOME/.cargo/env" ] && . "$HOME/.cargo/env"
        echo "  OK: Installed $(rustc --version)"
    else
        echo "  SKIPPED: Rust install skipped (needed only to build firmware/apps from source; prebuilt binaries work without Rust)."
    fi
fi

if command -v rustup >/dev/null 2>&1; then
    if rustup target list --installed | grep -qx "thumbv7em-none-eabi"; then
        echo "  OK: Rust target thumbv7em-none-eabi is installed"
    else
        echo "  MISSING: Rust target thumbv7em-none-eabi"
        if ask_install "  Add Rust target thumbv7em-none-eabi now?"; then
            rustup target add thumbv7em-none-eabi
            echo "  OK: Added thumbv7em-none-eabi target"
        fi
    fi
fi

# 4. LLVM (llvm-objcopy) for firmware & app binary extraction
echo "[4/6] Checking llvm-objcopy..."
if OBJCOPY="$(find_llvm_objcopy)"; then
    echo "  OK: $OBJCOPY"
else
    echo "  MISSING: llvm-objcopy not found (needed to build firmware/apps from Rust source)."
    if ask_install "  Install llvm via $PKG_MGR?"; then
        case "$PKG_MGR" in
            apt)    sudo apt-get update && sudo apt-get install -y llvm ;;
            dnf)    sudo dnf install -y llvm ;;
            pacman) sudo pacman -S --needed llvm ;;
            zypper) sudo zypper install -y llvm ;;
            brew)   brew install llvm ;;
            *)      echo "  Please install 'llvm' with your system package manager." ;;
        esac
    fi
fi

# 5. resvg (SVG -> PNG icon rasterizer for watch apps)
echo "[5/6] Checking resvg..."
if command -v resvg >/dev/null 2>&1; then
    echo "  OK: $(command -v resvg)"
else
    echo "  MISSING: resvg not found (needed only when building watch apps with SVG icons)."
    if command -v cargo >/dev/null 2>&1 && ask_install "  Install resvg (via $PKG_MGR or cargo install resvg --locked)?"; then
        case "$PKG_MGR" in
            dnf)    sudo dnf install -y resvg || cargo install resvg --locked ;;
            pacman) sudo pacman -S --needed resvg ;;
            brew)   brew install resvg ;;
            *)      cargo install resvg --locked ;;
        esac
    fi
fi

# 6. Bluetooth & Optional Android tooling
echo "[6/6] Checking Bluetooth & optional Android tools..."
if [ "$(uname -s)" = "Linux" ]; then
    if command -v bluetoothctl >/dev/null 2>&1; then
        echo "  OK: BlueZ / bluetoothctl present"
    else
        echo "  WARN: bluetoothctl not found; install 'bluez' for BLE flashing on Linux."
    fi
fi

if command -v adb >/dev/null 2>&1 || [ -x "$HOME/Android/Sdk/platform-tools/adb" ]; then
    echo "  OK: adb found"
else
    echo "  INFO: adb not found (optional; needed only for USB APK install)."
fi

if [ -n "${ANDROID_HOME:-}" ] || [ -d "$HOME/Android/Sdk" ]; then
    echo "  OK: Android SDK detected (optional for local APK builds; GitHub Actions also builds APKs)."
else
    echo "  INFO: Android SDK not found locally (use GitHub Actions workflow or install Android SDK platform-37)."
fi

echo
echo "Setup complete! Launch the menu anytime with:"
echo "  ./watchctl.sh"
