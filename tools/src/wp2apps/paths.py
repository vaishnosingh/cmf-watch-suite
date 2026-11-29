import hashlib
import os
from pathlib import Path
import subprocess
import sys
import tempfile

TOOLS_ROOT = Path(__file__).resolve().parents[2]
SUITE_ROOT = TOOLS_ROOT.parent
ROOT = TOOLS_ROOT
FIRMWARE = Path("firmware/backup-stock/JX402_V1.0.0.73.bin")
FIRMWARE_WP3 = Path("firmware/backup-stock/JX402_w3pro_V1.0.1.77.bin")


def cmf_watch_utils() -> Path:
    custom = os.environ.get("CMF_WATCH_UTILS")
    if custom:
        path = Path(custom).expanduser().resolve()
        if path.is_dir():
            return path
    return SUITE_ROOT


def firmware(name: Path = FIRMWARE) -> Path:
    candidates = [
        SUITE_ROOT / name,
        cmf_watch_utils() / name,
        cmf_watch_utils() / "dumps/binaries/firmware" / Path(name).name,
    ]
    for path in candidates:
        if path.is_file() and path.stat().st_size >= (1 << 20):
            return path
    raise FileNotFoundError(
        f"Stock firmware not found (checked {candidates[0]}); place {Path(name).name} in firmware/backup-stock/"
    )


def fwkit(*args) -> str:
    try:
        return subprocess.run(
            [sys.executable, "-m", "fwkit.cli", *map(str, args)],
            cwd=TOOLS_ROOT,
            check=True,
            capture_output=True,
            text=True,
        ).stdout
    except subprocess.CalledProcessError as error:
        raise ValueError(f"fwkit {args[0]} failed: {error.stderr.strip() or error.stdout.strip() or error}") from None


def app_from(image: Path) -> bytes:
    """app.bin from a full firmware image (outer AOTA -> TEMP.bin -> app.bin)."""
    with tempfile.TemporaryDirectory() as tmp:
        outer, inner = Path(tmp) / "image", Path(tmp) / "temp"
        fwkit("unpack", image, outer)
        fwkit("unpack", "--no-raw", outer / "raw/TEMP.bin.bin", inner)
        return (inner / "parts/app.bin.part").read_bytes()


def stock_app() -> bytes:
    data = app_from(firmware())
    if not hashlib.sha256(data).hexdigest().startswith("30e7978c39d8fb79"):
        raise ValueError("app.bin does not match JX402 1.0.0.73")
    return data


def stock_app_wp3() -> bytes:
    data = app_from(firmware(FIRMWARE_WP3))
    if not hashlib.sha256(data).hexdigest().startswith("815a21fc80aa3941"):
        raise ValueError("app.bin does not match Watch 3 Pro jx402_08 1.0.1.77")
    return data
