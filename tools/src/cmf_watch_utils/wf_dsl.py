"""High-level Python DSL for CMF Watch Pro 2 (.bin / WFDL) watchfaces.

Example ``watchface.py``::

    from cmf_watch_utils.wf_dsl import *

    watchface = Watchface(
        name="Singularity",
        main=Screen(
            preview="assets/000_preview_RGB565+A8.png",
            elements=[
                Image(x=0, y=0, w=466, h=466, src="assets/001_image_RGB565.png"),
                Number(
                    x=148, y=164,
                    source="hour", fmt="02d", param=12,
                    digits=[f"assets/{i:03d}_digit_RGB565+A8.png" for i in range(4, 14)],
                    bind=Bind(Cond("is_24h", "==", 0)),
                ),
                Hand(
                    x=115, y=114, source="second", param=60,
                    pivot=(118, 119),
                    src="assets/032_hand_RGB565+A8.png",
                ),
            ],
        ),
    )
"""

from __future__ import annotations

from dataclasses import dataclass, field
from typing import Sequence

# Known data sources in struct[13]
SOURCE_NAMES: dict[int, str] = {
    0: "static",
    1: "hour",
    4: "minute",
    7: "month",
    11: "day",
    14: "hand_minute",
    17: "weather_temp",
    18: "hand_second",
    20: "is_24h",
    23: "battery",
    24: "weekday",
    25: "steps",
    26: "calories",
    36: "distance",
}
SOURCE_IDS: dict[str, int] = {v: k for k, v in SOURCE_NAMES.items()}

# Known bind comparison operators
OP_NAMES: dict[int, str] = {
    1: "==",
    2: "!=",
    3: ">",
    4: "<=",
    5: ">=",
    6: "<",
}
OP_IDS: dict[str, int] = {v: k for k, v in OP_NAMES.items()}

# Color format names matching fwkit.wfdl.CF_NAMES
CF_IDS: dict[str, int] = {
    "JPEG": 1,
    "RGB565": 4,
    "RGB565+A8": 5,
    "A4": 13,
    "A8": 14,
    "BGRA8888": 24,
    "ETC2": 28,
}
CF_NAMES: dict[int, str] = {v: k for k, v in CF_IDS.items()}


def resolve_source(src: int | str) -> int:
    if isinstance(src, int):
        return src
    if src in SOURCE_IDS:
        return SOURCE_IDS[src]
    if src.startswith("0x"):
        return int(src, 16)
    raise ValueError(f"Unknown data source {src!r}; use an int or one of {sorted(SOURCE_IDS)}")


def resolve_op(op: int | str) -> int:
    if isinstance(op, int):
        return op
    if op in OP_IDS:
        return OP_IDS[op]
    raise ValueError(f"Unknown bind op {op!r}; use an int or one of {sorted(OP_IDS)}")


def resolve_cf(cf: int | str | None) -> int | None:
    if cf is None or isinstance(cf, int):
        return cf
    key = cf.upper()
    if key in CF_IDS:
        return CF_IDS[key]
    raise ValueError(f"Unknown color format {cf!r}; use an int or one of {sorted(CF_IDS)}")


def encode_fmt(fmt: int | str) -> int:
    """Convert '02d' -> 0x82, '3d' -> 0x03, or pass raw int through."""
    if isinstance(fmt, int):
        return fmt
    s = fmt.strip()
    if not s.endswith("d"):
        raise ValueError(f"Invalid number fmt {fmt!r}; expected e.g. '02d' or '3d'")
    body = s[:-1]
    zero_pad = body.startswith("0") and len(body) > 1
    digits = int(body)
    if not 1 <= digits <= 15:
        raise ValueError(f"Digit count must be 1..15 in {fmt!r}")
    return (0x80 if zero_pad else 0x00) | digits


def decode_fmt(val: int) -> str:
    digits = val & 0x0F
    if val & 0x80:
        return f"0{digits}d"
    return f"{digits}d"


@dataclass
class Cond:
    source: int | str
    op: int | str
    value: int


@dataclass
class Bind:
    conditions: list[Cond] = field(default_factory=list)

    def __init__(self, *conditions: Cond):
        self.conditions = list(conditions)


@dataclass
class AssetRef:
    """Explicit image path with optional color format override."""
    path: str
    cf: int | str | None = None


@dataclass
class Image:
    x: int
    y: int
    src: str | AssetRef | Sequence[str | AssetRef]
    w: int = 0
    h: int = 0
    source: int | str = "static"
    param: int = 0
    flags: int = 0
    align: int = 0
    f9: int = 0
    f12: int = 0
    ref_kind: int = 0x61
    bind: Bind | None = None
    cf: int | str | None = None


@dataclass
class Number:
    x: int
    y: int
    digits: Sequence[str | AssetRef]
    source: int | str
    fmt: int | str = "02d"
    w: int = 0
    h: int = 0
    param: int = 60
    flags: int = 0
    align: int = 0
    f9: int = 0
    f12: int = 0
    ref_kind: int = 0x61
    bind: Bind | None = None
    cf: int | str | None = None


@dataclass
class Hand:
    x: int
    y: int
    src: str | AssetRef
    pivot: tuple[int, int]
    source: int | str = "hand_second"
    w: int = 0
    h: int = 0
    param: int = 60
    flags: int = 1
    align: int = 4
    f9: int = 0
    f12: int = 0
    pivot_mode: int = 1
    ref_kind: int = 0x61
    bind: Bind | None = None
    cf: int | str | None = None


@dataclass
class Group:
    frame: tuple[int, int, int, int]
    elements: list[object] = field(default_factory=list)
    frame_extra_hex: str = ""


@dataclass
class RawNode:
    """Lossless fallback for rare/unknown TLV nodes (e.g. arc, slot)."""
    tag: int
    value_hex: str = ""
    children: list[object] = field(default_factory=list)
    refs: list[str | AssetRef] = field(default_factory=list)
    ref_tail: int = 0
    ref_kind: int = 0x61


@dataclass
class Screen:
    preview: str | AssetRef | None = None
    preview_cf: int | str | None = None
    preview_prefix_hex: str = "0000000000"
    preview_ref_kind: int = 0x61
    elements: list[object] = field(default_factory=list)


@dataclass
class Watchface:
    name: str
    main: Screen
    aod: Screen | None = None
    header_flags: int = 0x01000000
    id_byte: int = 0x0A
