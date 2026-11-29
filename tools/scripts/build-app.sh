#!/usr/bin/env bash
set -euo pipefail

if [ "$#" -lt 1 ]; then
    echo "Usage: $0 <crate-name> [version] [output-wp2app]" >&2
    exit 1
fi

NAME="$1"
VERSION="${2:-1}"
SUITE_ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
TOOLS_ROOT="$SUITE_ROOT/tools"
SDK_ROOT="$SUITE_ROOT/watch-apps/src"
OUT_BIN="$TOOLS_ROOT/build/apps"
OUT_WP2APP="${3:-$SUITE_ROOT/watch-apps/prebuilt/$NAME.wp2app}"

export PATH="$HOME/.cargo/bin:$HOME/.local/bin:/opt/homebrew/opt/llvm/bin:/usr/local/opt/llvm/bin:$PATH"
[ -f "$HOME/.cargo/env" ] && . "$HOME/.cargo/env" || true

if ! command -v cargo >/dev/null 2>&1; then
    echo "Error: Rust (cargo) is not installed. Run './setup.sh' first." >&2
    exit 1
fi
if command -v rustup >/dev/null 2>&1 && ! rustup target list --installed | grep -qx "thumbv7em-none-eabi"; then
    echo "==> Installing missing Rust target thumbv7em-none-eabi..."
    rustup target add thumbv7em-none-eabi
fi

find_objcopy() {
    if command -v llvm-objcopy >/dev/null 2>&1; then command -v llvm-objcopy; return 0; fi
    for c in /usr/bin/llvm-objcopy-* /usr/lib/llvm-*/bin/llvm-objcopy; do
        [ -x "$c" ] && { echo "$c"; return 0; }
    done
    return 1
}
OBJCOPY="$(find_objcopy || true)"
if [ -z "$OBJCOPY" ]; then
    echo "Error: llvm-objcopy not found. Run './setup.sh' or install llvm." >&2
    exit 1
fi

if [ ! -x "$TOOLS_ROOT/.venv/bin/python" ]; then
    if command -v uv >/dev/null 2>&1; then
        (cd "$TOOLS_ROOT" && uv sync)
    else
        python3 -m venv "$TOOLS_ROOT/.venv"
        "$TOOLS_ROOT/.venv/bin/pip" install -r "$SUITE_ROOT/requirements.txt"
    fi
fi
PY="$TOOLS_ROOT/.venv/bin/python"

mkdir -p "$OUT_BIN" "$(dirname "$OUT_WP2APP")"

if [ -d "$SDK_ROOT/$NAME" ]; then
    CRATE_DIR="$SDK_ROOT/$NAME"
elif [ -d "$SDK_ROOT/examples/$NAME" ]; then
    CRATE_DIR="$SDK_ROOT/examples/$NAME"
else
    echo "Crate '$NAME' not found in $SDK_ROOT or $SDK_ROOT/examples" >&2
    exit 1
fi

if [ -f "$CRATE_DIR/icon.svg" ]; then
    if ! command -v resvg >/dev/null 2>&1; then
        echo "Error: resvg not found (required for icon.svg). Run './setup.sh' or 'cargo install resvg --locked'." >&2
        exit 1
    fi
    ICON_DIR="$OUT_BIN/icons"
    mkdir -p "$ICON_DIR"
    ICON_PNG="$ICON_DIR/$NAME.png"
    ICON_BIN="$ICON_DIR/$NAME.wp2icon"
    resvg -w 96 -h 96 "$CRATE_DIR/icon.svg" "$ICON_PNG"
    (cd "$TOOLS_ROOT" && "$PY" -m wp2apps.icon "$ICON_PNG" "$ICON_BIN")
    export WP2_ICON="$ICON_BIN"
fi

pack_icons=()
if [ -d "$CRATE_DIR/widget-icons" ] && compgen -G "$CRATE_DIR/widget-icons/*.svg" >/dev/null; then
    if ! command -v resvg >/dev/null 2>&1; then
        echo "Error: resvg not found (required for widget-icons/*.svg). Run './setup.sh'." >&2
        exit 1
    fi
    WICON_OUT="$OUT_BIN/widget-icons/$NAME"
    rm -rf "$WICON_OUT" && mkdir -p "$WICON_OUT"
    for svg in "$CRATE_DIR/widget-icons"/*.svg; do
        resvg -w 40 -h 40 "$svg" "$WICON_OUT/$(basename "${svg%.svg}").png"
    done
    pack_icons=(--widget-icons "$WICON_OUT")
fi

echo "==> Building watch app '$NAME' (Cargo release)..."
(cd "$SDK_ROOT" && cargo build --release -p "$NAME")

ELF_PATH="$SDK_ROOT/target/thumbv7em-none-eabi/release/$NAME"
BIN_PATH="$OUT_BIN/$NAME.bin"
"$OBJCOPY" -O binary --set-section-flags .data=alloc,load,contents "$ELF_PATH" "$BIN_PATH"

echo "==> Packing $OUT_WP2APP (version=$VERSION)..."
rm -f "$OUT_WP2APP"
(cd "$TOOLS_ROOT" && "$PY" -m wp2apps.cli pack "$BIN_PATH" \
    --elf "$ELF_PATH" \
    --name "$NAME" \
    --version "$VERSION" \
    --output "$OUT_WP2APP" \
    ${pack_icons[@]+"${pack_icons[@]}"})

(cd "$TOOLS_ROOT" && "$PY" -m wp2apps.cli info "$OUT_WP2APP")
echo "DONE: $OUT_WP2APP"
