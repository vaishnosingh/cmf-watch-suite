#!/usr/bin/env bash
set -euo pipefail

SUITE_ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
TOOLS_ROOT="$SUITE_ROOT/tools"
FW_DIR="$TOOLS_ROOT/fw"
OUT_TARGET="$FW_DIR/target/thumbv7em-none-eabi/release"
BUILD_OUT="$TOOLS_ROOT/build"

export PATH="$HOME/.cargo/bin:$HOME/.local/bin:$PATH"

VERSION_CODE="${1:-0x10003}"
OUT_APP="${2:-$BUILD_OUT/app-wp2-built.bin}"
OUT_OTA="${3:-$SUITE_ROOT/firmware/custom/fw_built.bin}"

mkdir -p "$BUILD_OUT" "$(dirname "$OUT_APP")" "$(dirname "$OUT_OTA")"

echo "==> Building wp2-stub and wp2-loader..."
(cd "$FW_DIR" && cargo build --release -p wp2-stub -p wp2-loader)

echo "==> Extracting flat binaries with llvm-objcopy..."
llvm-objcopy -O binary "$OUT_TARGET/wp2-stub" "$BUILD_OUT/wp2-stub.bin"
llvm-objcopy -O binary --set-section-flags .data=alloc,load,contents "$OUT_TARGET/wp2-loader" "$BUILD_OUT/loader.bin"

echo "==> Packing loader.wp2app -> $BUILD_OUT/loader.wp2app"
rm -f "$BUILD_OUT/loader.wp2app"
(cd "$TOOLS_ROOT" && uv run wp2apps pack "$BUILD_OUT/loader.bin" \
    --elf "$OUT_TARGET/wp2-loader" \
    --kind loader \
    --name loader \
    --version "${WP2_LOADER_VERSION:-1}" \
    --output "$BUILD_OUT/loader.wp2app")

echo "==> Patching stock firmware app.bin -> $OUT_APP"
rm -f "$OUT_APP"
(cd "$TOOLS_ROOT" && uv run wp2apps firmware \
    --stub "$BUILD_OUT/wp2-stub.bin" \
    --output "$OUT_APP")

echo "==> Building full OTA firmware image (VERSION_CODE=$VERSION_CODE) -> $OUT_OTA"
rm -f "$OUT_OTA"
(cd "$TOOLS_ROOT" && uv run wp2apps ota-image \
    --app "$OUT_APP" \
    --version-code "$VERSION_CODE" \
    --output "$OUT_OTA")

echo "==> Verifying generated OTA image..."
(cd "$TOOLS_ROOT" && uv run fwkit verify "$OUT_OTA")
echo "DONE: $OUT_OTA"
