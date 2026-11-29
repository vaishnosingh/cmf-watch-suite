#!/usr/bin/env bash
set -euo pipefail

SUITE_ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
TOOLS_ROOT="$SUITE_ROOT/tools"
FW_DIR="$TOOLS_ROOT/fw"
OUT_TARGET="$FW_DIR/target/thumbv7em-none-eabi/release"
BUILD_OUT="$TOOLS_ROOT/build"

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

VERSION_CODE="${1:-0x10003}"
OUT_APP="${2:-$BUILD_OUT/app-wp2-built.bin}"
OUT_OTA="${3:-$SUITE_ROOT/firmware/custom/fw_built.bin}"

mkdir -p "$BUILD_OUT" "$(dirname "$OUT_APP")" "$(dirname "$OUT_OTA")"

echo "==> Building wp2-stub and wp2-loader..."
(cd "$FW_DIR" && cargo build --release -p wp2-stub -p wp2-loader)

echo "==> Extracting flat binaries with $OBJCOPY..."
"$OBJCOPY" -O binary "$OUT_TARGET/wp2-stub" "$BUILD_OUT/wp2-stub.bin"
"$OBJCOPY" -O binary --set-section-flags .data=alloc,load,contents "$OUT_TARGET/wp2-loader" "$BUILD_OUT/loader.bin"

echo "==> Packing loader.wp2app -> $BUILD_OUT/loader.wp2app"
rm -f "$BUILD_OUT/loader.wp2app"
(cd "$TOOLS_ROOT" && "$PY" -m wp2apps.cli pack "$BUILD_OUT/loader.bin" \
    --elf "$OUT_TARGET/wp2-loader" \
    --kind loader \
    --name loader \
    --version "${WP2_LOADER_VERSION:-1}" \
    --output "$BUILD_OUT/loader.wp2app")

echo "==> Patching stock firmware app.bin -> $OUT_APP"
rm -f "$OUT_APP"
(cd "$TOOLS_ROOT" && "$PY" -m wp2apps.cli firmware \
    --stub "$BUILD_OUT/wp2-stub.bin" \
    --output "$OUT_APP")

echo "==> Building full OTA firmware image (VERSION_CODE=$VERSION_CODE) -> $OUT_OTA"
rm -f "$OUT_OTA"
(cd "$TOOLS_ROOT" && "$PY" -m wp2apps.cli ota-image \
    --app "$OUT_APP" \
    --version-code "$VERSION_CODE" \
    --output "$OUT_OTA")

echo "==> Verifying generated OTA image..."
(cd "$TOOLS_ROOT" && "$PY" -m fwkit.cli verify "$OUT_OTA")
echo "DONE: $OUT_OTA"
