"""Decompiler & compiler between CMF Watch Pro 2 .bin (WFDL) and high-level watchface.py projects."""

from __future__ import annotations

import argparse
import importlib.util
from pathlib import Path
import re
import struct
import sys

from .paths import REPO_ROOT, TOOLS_DIR
from .wf_dsl import (
    AssetRef,
    Bind,
    CF_IDS,
    CF_NAMES,
    Cond,
    Group,
    Hand,
    Image,
    Number,
    OP_NAMES,
    RawNode,
    SOURCE_NAMES,
    Screen,
    Watchface,
    decode_fmt,
    encode_fmt,
    resolve_cf,
    resolve_op,
    resolve_source,
)

_TOOLING_SRC = str(TOOLS_DIR / "tooling" / "src")
if _TOOLING_SRC not in sys.path:
    sys.path.insert(0, _TOOLING_SRC)

from fwkit import lz4, png, wfdl  # noqa: E402

WATCH_FACES_PREBUILT = REPO_ROOT / "watch-faces" / "prebuilt"
WATCH_FACES_PROJECTS = REPO_ROOT / "watch-faces" / "projects"

_CF_SUFFIX_RE = re.compile(r"_(RGB565\+A8|RGB565|BGRA8888|A4|A8|JPEG|ETC2)$", re.IGNORECASE)


# ---------------------------------------------------------------------------
# Helpers: PNG / Resource encoding & decoding
# ---------------------------------------------------------------------------

def _decode_png_rgba(blob: bytes) -> tuple[int, int, bytes]:
    try:
        return png.decode_rgba(blob)
    except Exception:
        try:
            from PIL import Image as PilImage
            import io
            im = PilImage.open(io.BytesIO(blob)).convert("RGBA")
            return im.width, im.height, im.tobytes()
        except ImportError as exc:
            raise ValueError(f"Unsupported PNG format for built-in decoder (install Pillow for indexed/16-bit PNGs): {exc}") from exc


def _infer_cf(path: Path, explicit_cf: int | str | None, rgba: bytes) -> int:
    if explicit_cf is not None:
        cf = resolve_cf(explicit_cf)
        assert cf is not None
        return cf
    m = _CF_SUFFIX_RE.search(path.stem)
    if m:
        return CF_IDS[m.group(1).upper()]
    # Check if any pixel has non-opaque alpha
    has_alpha = any(rgba[i] < 255 for i in range(3, len(rgba), 4))
    return 5 if has_alpha else 4


def _pack_resource(path: Path, explicit_cf: int | str | None) -> wfdl.Resource:
    blob = path.read_bytes()
    if path.suffix.lower() != ".png":
        # Raw JPEG / ETC2 blob
        raise ValueError(f"Unsupported asset extension {path.suffix!r} for {path}; expected .png")
    w, h, rgba = _decode_png_rgba(blob)
    cf = _infer_cf(path, explicit_cf, rgba)
    raw = wfdl.encode_pixels(rgba, cf, w, h)
    compressed = lz4.compress(raw)
    return wfdl.Resource(cf=cf, w=w, h=h, data=compressed)


# ---------------------------------------------------------------------------
# Decompiler: .bin -> watchface.py + assets/*.png
# ---------------------------------------------------------------------------

def _role_for_resources(wf: wfdl.Watchface) -> dict[int, str]:
    roles: dict[int, str] = {}
    for n in wf.nodes():
        if n.tag == 0x28 and n.children:
            for c in n.children:
                if c.ref:
                    for idx in c.ref.images:
                        roles.setdefault(idx, "preview")
        elif n.tag == 0x60 and n.children:
            for c in n.children:
                if c.ref:
                    for idx in c.ref.images:
                        roles.setdefault(idx, "digit")
        elif n.tag == 0x70 and n.children:
            for c in n.children:
                if c.ref:
                    for idx in c.ref.images:
                        roles.setdefault(idx, "hand")
        elif n.tag == 0x30 and n.children:
            for c in n.children:
                if c.ref:
                    for idx in c.ref.images:
                        roles.setdefault(idx, "image")
    return roles


def _fmt_source(src: int) -> str:
    return repr(SOURCE_NAMES[src]) if src in SOURCE_NAMES else repr(src)


def _fmt_op(op: int) -> str:
    return repr(OP_NAMES[op]) if op in OP_NAMES else repr(op)


def _parse_bind(val: bytes) -> Bind:
    count = val[0]
    conds: list[Cond] = []
    for i in range(count):
        off = 1 + i * 5
        src, op = val[off], val[off + 1]
        v = val[off + 2] | (val[off + 3] << 8) | (val[off + 4] << 16)
        conds.append(Cond(SOURCE_NAMES.get(src, src), OP_NAMES.get(op, op), v))
    return Bind(*conds)


def _render_bind(bind: Bind) -> str:
    parts = [f"Cond({_fmt_source(resolve_source(c.source))}, {_fmt_op(resolve_op(c.op))}, {c.value})" for c in bind.conditions]
    return f"Bind({', '.join(parts)})"


def _parse_struct_prefix(val: bytes) -> tuple[int, int, int, int, int, int, int, int, int, int]:
    return struct.unpack_from("<hhHHBHBBBI", val, 0)


def _parse_element(node: wfdl.Node, asset_paths: dict[int, str], res_cfs: dict[int, int]):
    if node.tag == 0x68 and node.children:  # group
        frame_node = next((c for c in node.children if c.tag == 0x48), None)
        if frame_node and len(frame_node.value) >= 8:
            fx, fy, fw, fh = struct.unpack_from("<hhHH", frame_node.value, 0)
            extra = frame_node.value[8:]
            extra_hex = extra.hex() if any(extra) else ""
            children = [
                _parse_element(c, asset_paths, res_cfs)
                for c in node.children
                if c.tag != 0x48
            ]
            return Group(frame=(fx, fy, fw, fh), elements=children, frame_extra_hex=extra_hex)

    if node.tag in (0x30, 0x60, 0x70) and node.children:
        st = next((c for c in node.children if c.tag == 0x01), None)
        if st and st.ref is not None and len(st.value) >= 18:
            x, y, w, h, f8, f9, f11, f12, src_id, raw_param = _parse_struct_prefix(st.value)
            param = raw_param >> 8 if (raw_param & 0xFF) == 0 else raw_param
            bind_node = next((c for c in node.children if c.tag == 0x02), None)
            bind = _parse_bind(bind_node.value) if bind_node else None
            src_val = SOURCE_NAMES.get(src_id, src_id)
            imgs = [asset_paths[i] for i in st.ref.images]
            cfs = {res_cfs[i] for i in st.ref.images}
            cf_name = CF_NAMES.get(next(iter(cfs)), next(iter(cfs))) if len(cfs) == 1 else None

            if node.tag == 0x30:
                src_arg = imgs[0] if len(imgs) == 1 else imgs
                return Image(
                    x=x, y=y, src=src_arg, w=w, h=h,
                    source=src_val, param=param, flags=f8, align=f11, f9=f9, f12=f12,
                    ref_kind=st.ref.kind, bind=bind, cf=cf_name,
                )
            if node.tag == 0x60:
                fmt_node = next((c for c in node.children if c.tag == 0x40), None)
                fmt_val = decode_fmt(fmt_node.value[0]) if (fmt_node and len(fmt_node.value) == 1) else 0x82
                return Number(
                    x=x, y=y, digits=imgs, source=src_val, fmt=fmt_val,
                    w=w, h=h, param=param, flags=f8, align=f11, f9=f9, f12=f12,
                    ref_kind=st.ref.kind, bind=bind, cf=cf_name,
                )
            if node.tag == 0x70:
                pv = next((c for c in node.children if c.tag == 0x05), None)
                if pv and len(pv.value) == 5:
                    pmode, px, py = struct.unpack_from("<Bhh", pv.value, 0)
                    return Hand(
                        x=x, y=y, src=imgs[0], pivot=(px, py),
                        source=src_val, w=w, h=h, param=param, flags=f8, align=f11,
                        f9=f9, f12=f12, pivot_mode=pmode, ref_kind=st.ref.kind,
                        bind=bind, cf=cf_name,
                    )

    # Lossless fallback
    children = [_parse_element(c, asset_paths, res_cfs) for c in (node.children or [])] if node.tag not in wfdl.LEAF and node.ref is None else []
    refs = [asset_paths[i] for i in node.ref.images] if node.ref else []
    return RawNode(
        tag=node.tag,
        value_hex=node.value.hex() if not children else "",
        children=children,
        refs=refs,
        ref_tail=node.ref.tail if node.ref else 0,
        ref_kind=node.ref.kind if node.ref else 0x61,
    )


def _parse_screen(node: wfdl.Node, asset_paths: dict[int, str], res_cfs: dict[int, int]) -> Screen:
    preview = None
    preview_cf = None
    preview_prefix_hex = "0000000000"
    preview_ref_kind = 0x61
    elements = []
    for c in node.children or []:
        if c.tag == 0x86:
            continue
        if c.tag == 0x28 and c.children:
            pv = next((x for x in c.children if x.tag == 0x08), None)
            if pv and pv.ref and pv.ref.images:
                idx = pv.ref.images[0]
                preview = asset_paths[idx]
                preview_cf = CF_NAMES.get(res_cfs[idx], res_cfs[idx])
                preview_prefix_hex = pv.value[:pv.ref.tail].hex()
                preview_ref_kind = pv.ref.kind
                continue
        elements.append(_parse_element(c, asset_paths, res_cfs))
    return Screen(
        preview=preview,
        preview_cf=preview_cf,
        preview_prefix_hex=preview_prefix_hex,
        preview_ref_kind=preview_ref_kind,
        elements=elements,
    )


def _emit_element(el: object, indent: int = 12) -> str:
    pad = " " * indent
    if isinstance(el, Image):
        args = [f"x={el.x}, y={el.y}"]
        if el.w or el.h:
            args.append(f"w={el.w}, h={el.h}")
        args.append(f"src={el.src!r}")
        if el.source not in ("static", 0):
            args.append(f"source={el.source!r}")
        if el.param:
            args.append(f"param={el.param}")
        if el.flags:
            args.append(f"flags={el.flags}")
        if el.align:
            args.append(f"align={el.align}")
        if el.f9:
            args.append(f"f9={el.f9}")
        if el.f12:
            args.append(f"f12={el.f12}")
        if el.ref_kind != 0x61:
            args.append(f"ref_kind={el.ref_kind:#x}")
        if el.cf:
            args.append(f"cf={el.cf!r}")
        if el.bind:
            args.append(f"bind={_render_bind(el.bind)}")
        return f"{pad}Image({', '.join(args)}),"

    if isinstance(el, Number):
        args = [
            f"x={el.x}, y={el.y}",
            f"source={el.source!r}",
            f"fmt={el.fmt!r}",
        ]
        if el.w or el.h:
            args.append(f"w={el.w}, h={el.h}")
        if el.param != 60:
            args.append(f"param={el.param}")
        if el.flags:
            args.append(f"flags={el.flags}")
        if el.align:
            args.append(f"align={el.align}")
        if el.f9:
            args.append(f"f9={el.f9}")
        if el.f12:
            args.append(f"f12={el.f12}")
        if el.ref_kind != 0x61:
            args.append(f"ref_kind={el.ref_kind:#x}")
        if el.cf:
            args.append(f"cf={el.cf!r}")
        if el.bind:
            args.append(f"bind={_render_bind(el.bind)}")
        digits_str = ", ".join(repr(d) for d in el.digits)
        args.append(f"digits=[{digits_str}]")
        return f"{pad}Number({', '.join(args)}),"

    if isinstance(el, Hand):
        args = [
            f"x={el.x}, y={el.y}",
            f"source={el.source!r}",
            f"pivot={el.pivot!r}",
            f"src={el.src!r}",
        ]
        if el.w or el.h:
            args.append(f"w={el.w}, h={el.h}")
        if el.param != 60:
            args.append(f"param={el.param}")
        if el.flags != 1:
            args.append(f"flags={el.flags}")
        if el.align != 4:
            args.append(f"align={el.align}")
        if el.f9:
            args.append(f"f9={el.f9}")
        if el.f12:
            args.append(f"f12={el.f12}")
        if el.pivot_mode != 1:
            args.append(f"pivot_mode={el.pivot_mode}")
        if el.ref_kind != 0x61:
            args.append(f"ref_kind={el.ref_kind:#x}")
        if el.cf:
            args.append(f"cf={el.cf!r}")
        if el.bind:
            args.append(f"bind={_render_bind(el.bind)}")
        return f"{pad}Hand({', '.join(args)}),"

    if isinstance(el, Group):
        lines = [f"{pad}Group("]
        lines.append(f"{pad}    frame={el.frame!r},")
        if el.frame_extra_hex:
            lines.append(f"{pad}    frame_extra_hex={el.frame_extra_hex!r},")
        lines.append(f"{pad}    elements=[")
        for child in el.elements:
            lines.append(_emit_element(child, indent + 8))
        lines.append(f"{pad}    ],")
        lines.append(f"{pad}),")
        return "\n".join(lines)

    assert isinstance(el, RawNode)
    args = [f"tag={el.tag:#x}"]
    if el.value_hex:
        args.append(f"value_hex={el.value_hex!r}")
    if el.refs:
        args.append(f"refs={el.refs!r}, ref_tail={el.ref_tail}, ref_kind={el.ref_kind:#x}")
    if el.children:
        child_str = "\n".join(_emit_element(c, indent + 8) for c in el.children)
        return f"{pad}RawNode({', '.join(args)}, children=[\n{child_str}\n{pad}]),"
    return f"{pad}RawNode({', '.join(args)}),"


def _emit_screen(name: str, scr: Screen) -> list[str]:
    lines = [f"    {name}=Screen("]
    if scr.preview:
        lines.append(f"        preview={scr.preview!r},")
    if scr.preview_cf:
        lines.append(f"        preview_cf={scr.preview_cf!r},")
    if scr.preview_prefix_hex != "0000000000":
        lines.append(f"        preview_prefix_hex={scr.preview_prefix_hex!r},")
    if scr.preview_ref_kind != 0x61:
        lines.append(f"        preview_ref_kind={scr.preview_ref_kind:#x},")
    lines.append("        elements=[")
    for el in scr.elements:
        lines.append(_emit_element(el, 12))
    lines.append("        ],")
    lines.append("    ),")
    return lines


def emit_watchface_py(wf_def: Watchface) -> str:
    """Format a Watchface DSL object into a clean watchface.py source string."""
    out = [
        '"""High-level watchface definition (auto-decompiled from .bin).',
        "",
        "Edit coordinates, sources, bindings, or swap PNGs in assets/, then compile back to .bin.",
        '"""',
        "",
        "from cmf_watch_utils.wf_dsl import (",
        "    AssetRef, Bind, Cond, Group, Hand, Image, Number, RawNode, Screen, Watchface,",
        ")",
        "",
        "watchface = Watchface(",
        f"    name={wf_def.name!r},",
    ]
    if wf_def.header_flags != 0x01000000:
        out.append(f"    header_flags={wf_def.header_flags:#010x},")
    if wf_def.id_byte != 0x0A:
        out.append(f"    id_byte={wf_def.id_byte:#04x},")
    out.extend(_emit_screen("main", wf_def.main))
    if wf_def.aod is not None:
        out.extend(_emit_screen("aod", wf_def.aod))
    out.append(")")
    out.append("")
    return "\n".join(out)


def decompile_bin(bin_path: Path, project_dir: Path) -> Path:
    """Decompile a .bin watchface into ``project_dir/{watchface.py, assets/*.png}``."""
    blob = bin_path.read_bytes()
    wf = wfdl.parse(blob)
    assets_dir = project_dir / "assets"
    assets_dir.mkdir(parents=True, exist_ok=True)

    roles = _role_for_resources(wf)
    asset_paths: dict[int, str] = {}
    res_cfs: dict[int, int] = {}

    for idx, res in enumerate(wf.resources):
        cf_name = wfdl.CF_NAMES.get(res.cf, f"cf{res.cf}")
        role = roles.get(idx, "res")
        fname = f"{idx:03d}_{role}_{cf_name}.png"
        rgba = res.decode_rgba()
        (assets_dir / fname).write_bytes(png.encode(res.w, res.h, rgba, alpha=True))
        asset_paths[idx] = f"assets/{fname}"
        res_cfs[idx] = res.cf

    main_node = next((n for n in wf.tree if n.tag == 0x21), None)
    if main_node is None:
        raise ValueError(f"{bin_path} has no main (0x21) screen")
    aod_node = next((n for n in wf.tree if n.tag == 0x22), None)

    name_node = next((c for c in (main_node.children or []) if c.tag == 0x86), None)
    wf_name = name_node.value.split(b"\0")[0].decode("utf-8", "replace") if name_node else wf.name

    header_flags = struct.unpack_from("<I", wf.header, 4)[0]
    id_byte = wf.header[0x17]

    main_scr = _parse_screen(main_node, asset_paths, res_cfs)
    aod_scr = _parse_screen(aod_node, asset_paths, res_cfs) if aod_node else None

    wf_def = Watchface(
        name=wf_name,
        main=main_scr,
        aod=aod_scr,
        header_flags=header_flags,
        id_byte=id_byte,
    )
    wf_py = project_dir / "watchface.py"
    wf_py.write_text(emit_watchface_py(wf_def), encoding="utf-8")
    return wf_py


# ---------------------------------------------------------------------------
# Compiler: watchface.py + assets/*.png -> .bin
# ---------------------------------------------------------------------------

def _tlv(tag: int, payload: bytes) -> bytes:
    return bytes([tag]) + struct.pack("<H", len(payload)) + payload


def _encode_ref_placeholder(kind: int, indices: list[int]) -> bytes:
    if kind == 0x01:
        return bytes([kind]) + struct.pack("<H", len(indices)) + (b"\0\0\0\0" * len(indices))
    if kind in (0x61, 0x71):
        return bytes([kind]) + struct.pack("<HI", len(indices), 0) + (b"\0\0" * len(indices))
    raise ValueError(f"Unsupported ref kind {kind:#x}")


def _encode_bind(bind: Bind) -> bytes:
    buf = bytearray([len(bind.conditions)])
    for c in bind.conditions:
        src = resolve_source(c.source)
        op = resolve_op(c.op)
        buf.extend((src & 0xFF, op & 0xFF, c.value & 0xFF, (c.value >> 8) & 0xFF, (c.value >> 16) & 0xFF))
    return _tlv(0x02, bytes(buf))


def _encode_struct_node(
    x: int, y: int, w: int, h: int, flags: int, f9: int, align: int, f12: int,
    source: int | str, param: int, ref_kind: int, indices: list[int],
) -> wfdl.Node:
    src_id = resolve_source(source)
    raw_param = param << 8 if param <= 0xFFFFFF else param
    prefix = struct.pack("<hhHHBHBBBI", x, y, w, h, flags, f9, align, f12, src_id, raw_param)
    val = prefix + _encode_ref_placeholder(ref_kind, indices)
    return wfdl.Node(tag=0x01, value=val, ref=wfdl.Ref(tail=18, kind=ref_kind, images=indices))


class _Compiler:
    def __init__(self, project_dir: Path):
        self.project_dir = project_dir
        self.resources: list[wfdl.Resource] = []
        self._cache: dict[tuple[Path, int | None], int] = {}

    def add_asset(self, ref: str | AssetRef, default_cf: int | str | None = None) -> int:
        if isinstance(ref, AssetRef):
            rel, cf = ref.path, ref.cf if ref.cf is not None else default_cf
        else:
            rel, cf = ref, default_cf
        p = (self.project_dir / rel).resolve()
        cf_id = resolve_cf(cf)
        key = (p, cf_id)
        if key not in self._cache:
            res = _pack_resource(p, cf_id)
            self._cache[key] = len(self.resources)
            self.resources.append(res)
        return self._cache[key]

    def build_element(self, el: object) -> wfdl.Node:
        if isinstance(el, Image):
            srcs = [el.src] if isinstance(el.src, (str, AssetRef)) else list(el.src)
            indices = [self.add_asset(s, el.cf) for s in srcs]
            children = [_encode_struct_node(
                el.x, el.y, el.w, el.h, el.flags, el.f9, el.align, el.f12,
                el.source, el.param, el.ref_kind, indices,
            )]
            if el.bind:
                children.append(wfdl.Node(0x02, _encode_bind(el.bind)[3:]))
            return wfdl.Node(0x30, b"".join(_tlv(c.tag, c.value) for c in children), children=children)

        if isinstance(el, Number):
            indices = [self.add_asset(d, el.cf) for d in el.digits]
            children = [_encode_struct_node(
                el.x, el.y, el.w, el.h, el.flags, el.f9, el.align, el.f12,
                el.source, el.param, el.ref_kind, indices,
            )]
            if el.bind:
                children.append(wfdl.Node(0x02, _encode_bind(el.bind)[3:]))
            children.append(wfdl.Node(0x40, bytes([encode_fmt(el.fmt)])))
            return wfdl.Node(0x60, b"".join(_tlv(c.tag, c.value) for c in children), children=children)

        if isinstance(el, Hand):
            indices = [self.add_asset(el.src, el.cf)]
            children = [_encode_struct_node(
                el.x, el.y, el.w, el.h, el.flags, el.f9, el.align, el.f12,
                el.source, el.param, el.ref_kind, indices,
            )]
            if el.bind:
                children.append(wfdl.Node(0x02, _encode_bind(el.bind)[3:]))
            children.append(wfdl.Node(0x05, struct.pack("<Bhh", el.pivot_mode, el.pivot[0], el.pivot[1])))
            return wfdl.Node(0x70, b"".join(_tlv(c.tag, c.value) for c in children), children=children)

        if isinstance(el, Group):
            fx, fy, fw, fh = el.frame
            extra = bytes.fromhex(el.frame_extra_hex) if el.frame_extra_hex else b"\0" * 13
            frame_val = struct.pack("<hhHH", fx, fy, fw, fh) + extra
            children = [wfdl.Node(0x48, frame_val)]
            children.extend(self.build_element(c) for c in el.elements)
            return wfdl.Node(0x68, b"".join(_tlv(c.tag, c.value) for c in children), children=children)

        if isinstance(el, RawNode):
            if el.children:
                children = [self.build_element(c) for c in el.children]
                return wfdl.Node(el.tag, b"".join(_tlv(c.tag, c.value) for c in children), children=children)
            ref = None
            if el.refs:
                indices = [self.add_asset(r) for r in el.refs]
                ref = wfdl.Ref(el.ref_tail, el.ref_kind, indices)
            return wfdl.Node(el.tag, bytes.fromhex(el.value_hex), ref=ref)

        raise TypeError(f"Unsupported watchface element: {type(el).__name__}")

    def build_screen(self, tag: int, scr: Screen, wf_name: str | None = None) -> wfdl.Node:
        children: list[wfdl.Node] = []
        if wf_name is not None:
            raw_name = wf_name.encode("utf-8")[:64].ljust(64, b"\0")
            children.append(wfdl.Node(0x86, raw_name))
        if scr.preview is not None:
            idx = self.add_asset(scr.preview, scr.preview_cf)
            prefix = bytes.fromhex(scr.preview_prefix_hex)
            pv_val = prefix + _encode_ref_placeholder(scr.preview_ref_kind, [idx])
            pv_struct = wfdl.Node(0x08, pv_val, ref=wfdl.Ref(len(prefix), scr.preview_ref_kind, [idx]))
            children.append(wfdl.Node(0x28, _tlv(0x08, pv_val), children=[pv_struct]))
        for el in scr.elements:
            children.append(self.build_element(el))
        return wfdl.Node(tag, b"".join(_tlv(c.tag, c.value) for c in children), children=children)


def load_watchface_py(project_dir: Path) -> Watchface:
    wf_py = project_dir / "watchface.py"
    if not wf_py.is_file():
        raise FileNotFoundError(f"Missing {wf_py}")
    tools_src = str(TOOLS_DIR / "src")
    if tools_src not in sys.path:
        sys.path.insert(0, tools_src)
    spec = importlib.util.spec_from_file_location(f"wf_project_{project_dir.name}", str(wf_py))
    if spec is None or spec.loader is None:
        raise RuntimeError(f"Cannot load {wf_py}")
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    wf = getattr(mod, "watchface", None)
    if not isinstance(wf, Watchface):
        raise ValueError(f"{wf_py} must define a `watchface = Watchface(...)` object")
    return wf


def compile_project(project_dir: Path, output_bin: Path | None = None) -> Path:
    """Compile ``project_dir/watchface.py`` + ``assets/*.png`` into a validated ``.bin`` watchface."""
    wf_def = load_watchface_py(project_dir)
    compiler = _Compiler(project_dir)

    tree = [compiler.build_screen(0x21, wf_def.main, wf_name=wf_def.name)]
    if wf_def.aod is not None:
        tree.append(compiler.build_screen(0x22, wf_def.aod))

    # Build initial tree_sec (offsets will be patched by wfdl.Watchface.build())
    body = b"".join(_tlv(n.tag, n.value) for n in tree)
    tree_sec = bytes([0x20]) + struct.pack("<H", len(body)) + body

    hdr = bytearray(wfdl.HDR)
    struct.pack_into("<I", hdr, 4, wf_def.header_flags)
    raw_name = wf_def.name.encode("utf-8")[:14].ljust(15, b"\0")
    hdr[8:0x17] = raw_name
    hdr[0x17] = wf_def.id_byte & 0xFF

    pkg = wfdl.Watchface(
        header=bytes(hdr),
        tree=tree,
        tree_sec=tree_sec,
        resources=compiler.resources,
    )
    pkg.validate(max_dim=1024)
    blob = pkg.build(validate=False)
    # Re-parse to guarantee 100% structural + CRC validity
    wfdl.parse(blob)

    if output_bin is None:
        WATCH_FACES_PREBUILT.mkdir(parents=True, exist_ok=True)
        output_bin = WATCH_FACES_PREBUILT / f"{project_dir.name}.bin"
    else:
        output_bin.parent.mkdir(parents=True, exist_ok=True)
    output_bin.write_bytes(blob)
    return output_bin


def decompile_all(src_dir: Path = WATCH_FACES_PREBUILT, out_root: Path = WATCH_FACES_PROJECTS) -> list[Path]:
    bins = sorted(src_dir.glob("*.bin"))
    results = []
    for b in bins:
        proj = out_root / b.stem
        results.append(decompile_bin(b, proj))
    return results


def compile_all(projects_root: Path = WATCH_FACES_PROJECTS, out_dir: Path = WATCH_FACES_PREBUILT) -> list[Path]:
    results = []
    if not projects_root.is_dir():
        return results
    for proj in sorted(projects_root.iterdir()):
        if proj.is_dir() and (proj / "watchface.py").is_file():
            results.append(compile_project(proj, out_dir / f"{proj.name}.bin"))
    return results


# ---------------------------------------------------------------------------
# CLI
# ---------------------------------------------------------------------------

def main(argv: list[str] | None = None) -> int:
    ap = argparse.ArgumentParser(description="Decompile/compile CMF Watch Pro 2 .bin watchfaces <-> high-level watchface.py")
    sub = ap.add_subparsers(dest="cmd", required=True)

    p_dec = sub.add_parser("decompile", help="Convert .bin watchface(s) to watchface.py + PNG assets")
    p_dec.add_argument("target", nargs="?", help="Path to .bin file (omit or use --all for all in watch-faces/prebuilt/)")
    p_dec.add_argument("--all", action="store_true", help="Convert all .bin files in watch-faces/prebuilt/")
    p_dec.add_argument("--out", help="Output project directory (or parent directory for --all)")

    p_cmp = sub.add_parser("compile", help="Compile watchface.py project(s) into watch-faces/prebuilt/*.bin")
    p_cmp.add_argument("target", nargs="?", help="Path to project directory (omit or use --all for all in watch-faces/projects/)")
    p_cmp.add_argument("--all", action="store_true", help="Compile all projects in watch-faces/projects/")
    p_cmp.add_argument("--out", help="Output .bin file (or output directory for --all)")

    args = ap.parse_args(argv)
    if args.cmd == "decompile":
        if args.all or not args.target:
            out_root = Path(args.out) if args.out else WATCH_FACES_PROJECTS
            done = decompile_all(WATCH_FACES_PREBUILT, out_root)
            for p in done:
                print(f"Decompiled -> {p}")
            print(f"Done ({len(done)} watchfaces).")
            return 0
        src = Path(args.target)
        out_dir = Path(args.out) if args.out else (WATCH_FACES_PROJECTS / src.stem)
        res = decompile_bin(src, out_dir)
        print(f"Decompiled {src.name} -> {res}")
        return 0

    if args.cmd == "compile":
        if args.all or not args.target:
            out_dir = Path(args.out) if args.out else WATCH_FACES_PREBUILT
            done = compile_all(WATCH_FACES_PROJECTS, out_dir)
            for p in done:
                print(f"Compiled -> {p} ({p.stat().st_size} bytes)")
            print(f"Done ({len(done)} watchfaces).")
            return 0
        proj = Path(args.target)
        out_bin = Path(args.out) if args.out else (WATCH_FACES_PREBUILT / f"{proj.name}.bin")
        res = compile_project(proj, out_bin)
        print(f"Compiled {proj.name} -> {res} ({res.stat().st_size} bytes)")
        return 0

    return 1


if __name__ == "__main__":
    raise SystemExit(main())
