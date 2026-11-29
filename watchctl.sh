#!/usr/bin/env bash
set -euo pipefail

SUITE_ROOT="$(cd "$(dirname "$0")" && pwd)"
TOOLS_ROOT="$SUITE_ROOT/tools"

export PATH="$HOME/.local/bin:$HOME/.cargo/bin:$PATH"

if [ ! -d "$TOOLS_ROOT/.venv" ]; then
    echo "==> First-time setup: initializing Python environment in tools/.venv..."
    (cd "$TOOLS_ROOT" && uv sync)
fi

case "${1:-menu}" in
    menu|"")
        exec "$TOOLS_ROOT/.venv/bin/python" -m cmf_watch_utils.menu
        ;;
    ota)
        shift
        exec "$TOOLS_ROOT/.venv/bin/python" -m cmf_watch_utils.ota_client "$@"
        ;;
    watch)
        shift
        exec "$TOOLS_ROOT/.venv/bin/python" -m cmf_watch_utils.cmf_watch "$@"
        ;;
    apps)
        shift
        exec "$TOOLS_ROOT/.venv/bin/python" -m wp2apps.cli "$@"
        ;;
    fwkit)
        shift
        exec "$TOOLS_ROOT/.venv/bin/python" -m fwkit.cli "$@"
        ;;
    build-fw)
        shift
        exec "$TOOLS_ROOT/scripts/build-fw.sh" "$@"
        ;;
    build-app)
        shift
        exec "$TOOLS_ROOT/scripts/build-app.sh" "$@"
        ;;
    *)
        echo "Usage: $0 [menu | ota ... | watch ... | apps ... | fwkit ... | build-fw ... | build-app ...]" >&2
        exit 1
        ;;
esac
