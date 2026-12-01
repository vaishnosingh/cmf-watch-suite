#!/usr/bin/env bash
set -euo pipefail

SUITE_ROOT="$(cd "$(dirname "$0")" && pwd)"
TOOLS_ROOT="$SUITE_ROOT/tools"

export PATH="$HOME/.local/bin:$HOME/.cargo/bin:/opt/homebrew/opt/llvm/bin:/usr/local/opt/llvm/bin:$PATH"
[ -f "$HOME/.cargo/env" ] && . "$HOME/.cargo/env" || true

if [ ! -x "$TOOLS_ROOT/.venv/bin/python" ]; then
    echo "==> First-time Python environment setup in tools/.venv..."
    if command -v uv >/dev/null 2>&1; then
        (cd "$TOOLS_ROOT" && uv sync)
    else
        python3 -m venv "$TOOLS_ROOT/.venv"
        "$TOOLS_ROOT/.venv/bin/pip" install --upgrade pip
        "$TOOLS_ROOT/.venv/bin/pip" install -r "$SUITE_ROOT/requirements.txt"
    fi
fi

PY="$TOOLS_ROOT/.venv/bin/python"

case "${1:-menu}" in
    menu|"")
        exec "$PY" -m cmf_watch_utils.menu
        ;;
    ota)
        shift
        exec "$PY" -m cmf_watch_utils.ota_client "$@"
        ;;
    watch)
        shift
        exec "$PY" -m cmf_watch_utils.cmf_watch "$@"
        ;;
    apps)
        shift
        exec "$PY" -m wp2apps.cli "$@"
        ;;
    fwkit)
        shift
        exec "$PY" -m fwkit.cli "$@"
        ;;
    wf-decompile)
        shift
        exec "$PY" -m cmf_watch_utils.wf_lang decompile "$@"
        ;;
    wf-compile)
        shift
        exec "$PY" -m cmf_watch_utils.wf_lang compile "$@"
        ;;
    studio)
        shift
        exec "$PY" -m cmf_watch_utils.wf_studio "$@"
        ;;
    build-fw)
        shift
        exec "$TOOLS_ROOT/scripts/build-fw.sh" "$@"
        ;;
    build-app)
        shift
        exec "$TOOLS_ROOT/scripts/build-app.sh" "$@"
        ;;
    setup)
        shift
        exec "$SUITE_ROOT/setup.sh" "$@"
        ;;
    *)
        echo "Usage: $0 [menu | setup | ota ... | watch ... | apps ... | fwkit ... | wf-decompile ... | wf-compile ... | studio ... | build-fw ... | build-app ...]" >&2
        exit 1
        ;;
esac
