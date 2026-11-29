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

export PATH="$HOME/.cargo/bin:$HOME/.local/bin:$PATH"

mkdir -p "$OUT_BIN" "$(dirname "$OUT_WP2APP")"

# Find crate directory (direct under watch-apps/src/<name> or examples/<name>)
if [ -d "$SDK_ROOT/$NAME" ]; then
    CRATE_DIR="$SDK_ROOT/$NAME"
elif [ -d "$SDK_ROOT/examples/$NAME" ]; then
    CRATE_DIR="$SDK_ROOT/examples/$NAME"
else
    echo "Crate '$NAME' not found in $SDK_ROOT or $SDK_ROOT/examples" >&2
    exit 1
fi

export_icon_env=()
if [ -f "$CRATE_DIR/icon.svg" ]; then
    ICON_DIR="$OUT_BIN/icons"
    mkdir -p "$ICON_DIR"
    ICON_PNG="$ICON_DIR/$NAME.png"
    ICON_BIN="$ICON_DIR/$NAME.wp2icon"
    resvg -w 96 -h 96 "$CRATE_DIR/icon.svg" "$ICON_PNG"
    (cd "$TOOLS_ROOT" && uv run python -m wp2apps.icon "$ICON_PNG" "$ICON_BIN")
    export WP2_ICON="$ICON_BIN"
fi

pack_icons=()
if [ -d "$CRATE_DIR/widget-icons" ] && compgen -G "$CRATE_DIR/widget-icons/*.svg" >/dev/null; then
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
llvm-objcopy -O binary --set-section-flags .data=alloc,load,contents "$ELF_PATH" "$BIN_PATH"

# Read display name from store.toml if available, otherwise crate name
PKG_NAME="$NAME"
if [ -f "$CRATE_DIR/store.toml" ]; then
    PKG_NAME="$(python3 -c 'import tomllib,sys; d=tomllib.load(open(sys.argv[1],"rb")); print(d.get("name", sys.argv[2]))' "$CRATE_DIR/store.toml" "$NAME" || echo "$NAME")"
fi
# wp2apps store uses crate slug for `name` (matches prebuilt cmf-buds)
PKG_NAME="$NAME"

echo "==> Packing $OUT_WP2APP (version=$VERSION)..."
rm -f "$OUT_WP2APP"
(cd "$TOOLS_ROOT" && uv run wp2apps pack "$BIN_PATH" \
    --elf "$ELF_PATH" \
    --name "$PKG_NAME" \
    --version "$VERSION" \
    --output "$OUT_WP2APP" \
    ${pack_icons[@]+"${pack_icons[@]}"})

(cd "$TOOLS_ROOT" && uv run wp2apps info "$OUT_WP2APP")
echo "DONE: $OUT_WP2APP"
