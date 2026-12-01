"""Web backend + API for CMF Watchface Studio & Watch Control Center on port 12000."""

from __future__ import annotations

import argparse
import base64
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
import json
from pathlib import Path
import shutil
import subprocess
import sys
import threading
import traceback
from urllib.parse import parse_qs, unquote, urlparse

from . import cmf_watch as cw
from . import wf_lang
from .paths import REPO_ROOT, TOOLS_DIR
from .wf_dsl import (
    AssetRef,
    Bind,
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
)

UI_HTML = Path(__file__).with_name("wf_studio_ui.html")
FIRMWARE_STOCK_DIR = REPO_ROOT / "firmware" / "backup-stock"
FIRMWARE_CUSTOM_DIR = REPO_ROOT / "firmware" / "custom"
WATCH_APPS_PREBUILT = REPO_ROOT / "watch-apps" / "prebuilt"

_JOBS_LOCK = threading.Lock()
_JOBS: dict[str, dict] = {}
_JOB_SEQ = 0


def _start_job(title: str, cmd: list[str], cwd: Path | None = None) -> str:
    global _JOB_SEQ
    with _JOBS_LOCK:
        _JOB_SEQ += 1
        jid = f"job-{_JOB_SEQ}"
        _JOBS[jid] = {"id": jid, "title": title, "status": "running", "log": f"$ {' '.join(cmd)}\n", "rc": None}

    def runner() -> None:
        try:
            proc = subprocess.Popen(
                cmd,
                cwd=str(cwd or TOOLS_DIR),
                stdout=subprocess.PIPE,
                stderr=subprocess.STDOUT,
                text=True,
                bufsize=1,
            )
            assert proc.stdout is not None
            for line in proc.stdout:
                with _JOBS_LOCK:
                    _JOBS[jid]["log"] += line
            rc = proc.wait()
            with _JOBS_LOCK:
                _JOBS[jid]["rc"] = rc
                _JOBS[jid]["status"] = "done" if rc == 0 else "failed"
        except Exception as exc:
            with _JOBS_LOCK:
                _JOBS[jid]["log"] += f"\nError: {exc}\n"
                _JOBS[jid]["rc"] = -1
                _JOBS[jid]["status"] = "failed"

    threading.Thread(target=runner, daemon=True).start()
    return jid


def _safe_child(parent: Path, name: str) -> Path:
    if not name or "/" in name or "\\" in name or name in (".", ".."):
        raise ValueError(f"Invalid name: {name!r}")
    p = (parent / name).resolve()
    if p.parent != parent.resolve():
        raise ValueError(f"Invalid path: {name!r}")
    return p


def _safe_rel(parent: Path, rel: str) -> Path:
    p = (parent / rel).resolve()
    root = parent.resolve()
    if root not in p.parents and p != root:
        raise ValueError(f"Invalid relative path: {rel!r}")
    return p


# ---------------------------------------------------------------------------
# Built-in Asset Generator (Pillow)
# ---------------------------------------------------------------------------

def _hex_rgba(hex_color: str, alpha: int = 255) -> tuple[int, int, int, int]:
    h = hex_color.strip().lstrip("#")
    if len(h) == 6:
        return int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16), alpha
    if len(h) == 8:
        return int(h[0:2], 16), int(h[2:4], 16), int(h[4:6], 16), int(h[6:8], 16)
    raise ValueError(f"Invalid hex color: {hex_color!r}")


def _pick_font(size: int):
    from PIL import ImageFont
    for fp in (
        "/usr/share/fonts/opentype/cantarell/Cantarell-ExtraBold.otf",
        "/usr/share/fonts/opentype/fira/FiraSans-SemiBold.otf",
        "/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf",
    ):
        if Path(fp).is_file():
            return ImageFont.truetype(fp, size)
    return ImageFont.load_default()


def _generate_assets(proj_dir: Path, spec: dict) -> list[str]:
    from PIL import Image as PilImage, ImageDraw

    assets_dir = proj_dir / "assets"
    assets_dir.mkdir(parents=True, exist_ok=True)
    kind = spec.get("kind")
    prefix = (spec.get("prefix") or "custom").strip().replace(" ", "_")
    S = 4
    created: list[str] = []

    if kind == "shape":
        w = max(8, min(466, int(spec.get("w", 80))))
        h = max(8, min(466, int(spec.get("h", 80))))
        shape = spec.get("shape", "circle")
        fill = _hex_rgba(spec.get("fill", "#83D66A"), int(spec.get("alpha", 255)))
        border = _hex_rgba(spec.get("border", "#000000"), 255)
        bw = max(0, min(20, int(spec.get("border_width", 2))))

        im = PilImage.new("RGBA", (w * S, h * S), (0, 0, 0, 0))
        d = ImageDraw.Draw(im)
        pad = bw * S
        box = (pad, pad, w * S - pad - 1, h * S - pad - 1)
        if shape == "circle":
            d.ellipse(box, fill=fill, outline=border if bw > 0 else None, width=bw * S)
        else:
            rad = int(spec.get("radius", min(w, h) // 4)) * S
            d.rounded_rectangle(box, radius=rad, fill=fill, outline=border if bw > 0 else None, width=bw * S)
        out = im.resize((w, h), PilImage.Resampling.LANCZOS)
        fname = f"{prefix}_{shape}_RGB565+A8.png"
        out.save(_safe_child(assets_dir, fname))
        created.append(f"assets/{fname}")
        return created

    if kind in ("digits", "weekdays", "text"):
        w = max(8, min(466, int(spec.get("w", 24 if kind == "digits" else 68))))
        h = max(8, min(466, int(spec.get("h", 32 if kind == "digits" else 24))))
        font_size = max(6, min(300, int(spec.get("font_size", int(h * 0.85)))))
        fill = _hex_rgba(spec.get("fill", "#FFFFFF"), 255)
        stroke = _hex_rgba(spec.get("stroke", "#000000"), 255)
        sw = max(0, min(16, int(spec.get("stroke_width", 2))))

        if kind == "digits":
            items = [(str(i), f"{prefix}_{i}_RGB565+A8.png") for i in range(10)]
        elif kind == "weekdays":
            days = ["SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"]
            items = [(day, f"{prefix}_{day}_RGB565+A8.png") for day in days]
        else:
            txt = str(spec.get("text", "TEXT"))
            items = [(txt, f"{prefix}_text_RGB565+A8.png")]

        fnt = _pick_font(font_size * S)
        for label, fname in items:
            im = PilImage.new("RGBA", (w * S, h * S), (0, 0, 0, 0))
            d = ImageDraw.Draw(im)
            bbox = d.textbbox((0, 0), label, font=fnt, stroke_width=sw * S)
            tw, th = bbox[2] - bbox[0], bbox[3] - bbox[1]
            tx = (w * S - tw) / 2 - bbox[0]
            ty = (h * S - th) / 2 - bbox[1]
            if sw > 0:
                d.text((tx, ty), label, font=fnt, fill=fill, stroke_width=sw * S, stroke_fill=stroke)
            else:
                d.text((tx, ty), label, font=fnt, fill=fill)
            out = im.resize((w, h), PilImage.Resampling.LANCZOS)
            out.save(_safe_child(assets_dir, fname))
            created.append(f"assets/{fname}")
        return created

    raise ValueError(f"Unknown asset generator kind: {kind!r}")


# ---------------------------------------------------------------------------
# AST <-> JSON conversion
# ---------------------------------------------------------------------------

def _bind_to_json(bind: Bind | None) -> list[dict] | None:
    if bind is None:
        return None
    return [{"source": c.source, "op": c.op, "value": c.value} for c in bind.conditions]


def _bind_from_json(raw: list[dict] | None) -> Bind | None:
    if not raw:
        return None
    return Bind(*(Cond(c["source"], c["op"], int(c["value"])) for c in raw))


def _ref_to_json(ref: str | AssetRef) -> str:
    return ref.path if isinstance(ref, AssetRef) else ref


def _el_to_json(el: object) -> dict:
    if isinstance(el, Image):
        srcs = [_ref_to_json(el.src)] if isinstance(el.src, (str, AssetRef)) else [_ref_to_json(s) for s in el.src]
        return {
            "type": "Image",
            "x": el.x, "y": el.y, "w": el.w, "h": el.h,
            "srcs": srcs, "source": el.source, "param": el.param,
            "flags": el.flags, "align": el.align, "f9": el.f9, "f12": el.f12,
            "ref_kind": el.ref_kind, "cf": el.cf, "bind": _bind_to_json(el.bind),
        }
    if isinstance(el, Number):
        return {
            "type": "Number",
            "x": el.x, "y": el.y, "w": el.w, "h": el.h,
            "digits": [_ref_to_json(d) for d in el.digits],
            "source": el.source, "fmt": el.fmt, "param": el.param,
            "flags": el.flags, "align": el.align, "f9": el.f9, "f12": el.f12,
            "ref_kind": el.ref_kind, "cf": el.cf, "bind": _bind_to_json(el.bind),
        }
    if isinstance(el, Hand):
        return {
            "type": "Hand",
            "x": el.x, "y": el.y, "w": el.w, "h": el.h,
            "src": _ref_to_json(el.src),
            "pivot": list(el.pivot), "pivot_mode": el.pivot_mode,
            "source": el.source, "param": el.param,
            "flags": el.flags, "align": el.align, "f9": el.f9, "f12": el.f12,
            "ref_kind": el.ref_kind, "cf": el.cf, "bind": _bind_to_json(el.bind),
        }
    if isinstance(el, Group):
        return {
            "type": "Group",
            "frame": list(el.frame),
            "frame_extra_hex": el.frame_extra_hex,
            "elements": [_el_to_json(c) for c in el.elements],
        }
    assert isinstance(el, RawNode)
    return {
        "type": "RawNode",
        "tag": el.tag,
        "value_hex": el.value_hex,
        "children": [_el_to_json(c) for c in el.children],
        "refs": [_ref_to_json(r) for r in el.refs],
        "ref_tail": el.ref_tail,
        "ref_kind": el.ref_kind,
    }


def _el_from_json(d: dict) -> object:
    t = d["type"]
    if t == "Image":
        srcs = d.get("srcs") or []
        src = srcs[0] if len(srcs) == 1 else srcs
        return Image(
            x=int(d.get("x", 0)), y=int(d.get("y", 0)),
            src=src,
            w=int(d.get("w", 0)), h=int(d.get("h", 0)),
            source=d.get("source", "static"),
            param=int(d.get("param", 0)),
            flags=int(d.get("flags", 0)), align=int(d.get("align", 0)),
            f9=int(d.get("f9", 0)), f12=int(d.get("f12", 0)),
            ref_kind=int(d.get("ref_kind", 0x61)),
            bind=_bind_from_json(d.get("bind")),
            cf=d.get("cf"),
        )
    if t == "Number":
        return Number(
            x=int(d.get("x", 0)), y=int(d.get("y", 0)),
            digits=list(d.get("digits") or []),
            source=d.get("source", 1),
            fmt=d.get("fmt", "02d"),
            w=int(d.get("w", 0)), h=int(d.get("h", 0)),
            param=int(d.get("param", 60)),
            flags=int(d.get("flags", 0)), align=int(d.get("align", 0)),
            f9=int(d.get("f9", 0)), f12=int(d.get("f12", 0)),
            ref_kind=int(d.get("ref_kind", 0x61)),
            bind=_bind_from_json(d.get("bind")),
            cf=d.get("cf"),
        )
    if t == "Hand":
        pv = d.get("pivot") or [0, 0]
        return Hand(
            x=int(d.get("x", 0)), y=int(d.get("y", 0)),
            src=d.get("src", ""),
            pivot=(int(pv[0]), int(pv[1])),
            source=d.get("source", "hand_second"),
            w=int(d.get("w", 0)), h=int(d.get("h", 0)),
            param=int(d.get("param", 60)),
            flags=int(d.get("flags", 1)), align=int(d.get("align", 4)),
            f9=int(d.get("f9", 0)), f12=int(d.get("f12", 0)),
            pivot_mode=int(d.get("pivot_mode", 1)),
            ref_kind=int(d.get("ref_kind", 0x61)),
            bind=_bind_from_json(d.get("bind")),
            cf=d.get("cf"),
        )
    if t == "Group":
        fr = d.get("frame") or [0, 0, 466, 466]
        return Group(
            frame=(int(fr[0]), int(fr[1]), int(fr[2]), int(fr[3])),
            elements=[_el_from_json(c) for c in (d.get("elements") or [])],
            frame_extra_hex=d.get("frame_extra_hex", ""),
        )
    if t == "RawNode":
        return RawNode(
            tag=int(d["tag"]),
            value_hex=d.get("value_hex", ""),
            children=[_el_from_json(c) for c in (d.get("children") or [])],
            refs=list(d.get("refs") or []),
            ref_tail=int(d.get("ref_tail", 0)),
            ref_kind=int(d.get("ref_kind", 0x61)),
        )
    raise ValueError(f"Unknown element type: {t!r}")


def _screen_to_json(scr: Screen | None) -> dict | None:
    if scr is None:
        return None
    return {
        "preview": _ref_to_json(scr.preview) if scr.preview else None,
        "preview_cf": scr.preview_cf,
        "preview_prefix_hex": scr.preview_prefix_hex,
        "preview_ref_kind": scr.preview_ref_kind,
        "elements": [_el_to_json(e) for e in scr.elements],
    }


def _screen_from_json(d: dict | None) -> Screen | None:
    if d is None:
        return None
    return Screen(
        preview=d.get("preview"),
        preview_cf=d.get("preview_cf"),
        preview_prefix_hex=d.get("preview_prefix_hex", "0000000000"),
        preview_ref_kind=int(d.get("preview_ref_kind", 0x61)),
        elements=[_el_from_json(e) for e in (d.get("elements") or [])],
    )


def _wf_to_json(wf: Watchface) -> dict:
    return {
        "name": wf.name,
        "header_flags": wf.header_flags,
        "id_byte": wf.id_byte,
        "main": _screen_to_json(wf.main),
        "aod": _screen_to_json(wf.aod),
    }


def _wf_from_json(d: dict) -> Watchface:
    main_scr = _screen_from_json(d.get("main"))
    if main_scr is None:
        raise ValueError("main screen is required")
    return Watchface(
        name=str(d.get("name", "Watchface")),
        main=main_scr,
        aod=_screen_from_json(d.get("aod")),
        header_flags=int(d.get("header_flags", 0x01000000)),
        id_byte=int(d.get("id_byte", 0x0A)),
    )


def _project_payload(proj_dir: Path) -> dict:
    wf = wf_lang.load_watchface_py(proj_dir)
    assets_dir = proj_dir / "assets"
    assets = []
    if assets_dir.is_dir():
        for p in sorted(assets_dir.glob("*.png")):
            assets.append({"path": f"assets/{p.name}", "name": p.name, "size": p.stat().st_size})
    return {
        "project": proj_dir.name,
        "watchface": _wf_to_json(wf),
        "assets": assets,
        "raw_code": (proj_dir / "watchface.py").read_text(encoding="utf-8"),
    }


def _state_payload() -> dict:
    prebuilt = []
    if wf_lang.WATCH_FACES_PREBUILT.is_dir():
        for p in sorted(wf_lang.WATCH_FACES_PREBUILT.glob("*.bin")):
            prebuilt.append({"filename": p.name, "stem": p.stem, "size": p.stat().st_size})
    projects = []
    if wf_lang.WATCH_FACES_PROJECTS.is_dir():
        for p in sorted(wf_lang.WATCH_FACES_PROJECTS.iterdir()):
            if p.is_dir() and (p / "watchface.py").is_file():
                assets_cnt = len(list((p / "assets").glob("*.png"))) if (p / "assets").is_dir() else 0
                projects.append({"name": p.name, "assets_count": assets_cnt})

    firmwares = []
    for label, d in (("custom", FIRMWARE_CUSTOM_DIR), ("stock", FIRMWARE_STOCK_DIR)):
        if d.is_dir():
            for p in sorted(d.glob("*.bin")):
                firmwares.append({"kind": label, "filename": p.name, "path": str(p.relative_to(REPO_ROOT)), "size": p.stat().st_size})

    apps = []
    if WATCH_APPS_PREBUILT.is_dir():
        for p in sorted(WATCH_APPS_PREBUILT.glob("*.wp2app")):
            apps.append({"filename": p.name, "stem": p.stem, "size": p.stat().st_size})

    wstate = cw.load_state()
    return {
        "prebuilt": prebuilt,
        "projects": projects,
        "firmwares": firmwares,
        "apps": apps,
        "watch_target": {
            "pinned_address": wstate.get("pinned_address") or "",
            "has_authkey": bool(wstate.get("authkey")),
            "known_dials": cw._known_watchface_candidates([]),
        },
        "sources": {str(k): v for k, v in SOURCE_NAMES.items()},
        "ops": {str(k): v for k, v in OP_NAMES.items()},
        "cfs": {str(k): v for k, v in CF_NAMES.items()},
    }


# ---------------------------------------------------------------------------
# HTTP Handler
# ---------------------------------------------------------------------------

class StudioHandler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def log_message(self, fmt: str, *args) -> None:
        pass

    def _send(self, code: int, body: bytes, ctype: str = "application/json; charset=utf-8") -> None:
        self.send_response(code)
        self.send_header("Content-Type", ctype)
        self.send_header("Content-Length", str(len(body)))
        self.send_header("Cache-Control", "no-store")
        self.end_headers()
        self.wfile.write(body)

    def _json(self, code: int, obj: object) -> None:
        self._send(code, json.dumps(obj).encode("utf-8"))

    def _read_json(self) -> dict:
        ln = int(self.headers.get("Content-Length", "0"))
        raw = self.rfile.read(ln) if ln > 0 else b"{}"
        return json.loads(raw.decode("utf-8"))

    def do_GET(self) -> None:
        try:
            parsed = urlparse(self.path)
            path = unquote(parsed.path)

            if path == "/" or path == "/index.html":
                self._send(200, UI_HTML.read_bytes(), "text/html; charset=utf-8")
                return

            if path == "/api/state":
                self._json(200, _state_payload())
                return

            if path.startswith("/api/jobs/"):
                jid = path[len("/api/jobs/"):]
                with _JOBS_LOCK:
                    job = _JOBS.get(jid)
                if not job:
                    self._json(404, {"error": "Job not found"})
                    return
                self._json(200, job)
                return

            if path.startswith("/api/project/"):
                rest = path[len("/api/project/"):]
                parts = rest.split("/", 1)
                proj_dir = _safe_child(wf_lang.WATCH_FACES_PROJECTS, parts[0])
                if len(parts) == 1:
                    self._json(200, _project_payload(proj_dir))
                    return
                sub = parts[1]
                if sub.startswith("assets/"):
                    asset_file = _safe_rel(proj_dir, sub)
                    if not asset_file.is_file():
                        self._json(404, {"error": f"Asset not found: {sub}"})
                        return
                    self._send(200, asset_file.read_bytes(), "image/png")
                    return

            if path.startswith("/api/prebuilt/"):
                fname = path[len("/api/prebuilt/"):]
                bin_file = _safe_child(wf_lang.WATCH_FACES_PREBUILT, fname)
                if not bin_file.is_file():
                    self._json(404, {"error": "File not found"})
                    return
                self.send_response(200)
                self.send_header("Content-Type", "application/octet-stream")
                self.send_header("Content-Disposition", f'attachment; filename="{bin_file.name}"')
                self.send_header("Content-Length", str(bin_file.stat().st_size))
                self.end_headers()
                self.wfile.write(bin_file.read_bytes())
                return

            self._json(404, {"error": f"Not found: {path}"})
        except Exception as exc:
            traceback.print_exc()
            self._json(500, {"error": str(exc)})

    def do_POST(self) -> None:
        try:
            parsed = urlparse(self.path)
            path = unquote(parsed.path)
            data = self._read_json()

            if path == "/api/decompile":
                wf_lang.WATCH_FACES_PREBUILT.mkdir(parents=True, exist_ok=True)
                wf_lang.WATCH_FACES_PROJECTS.mkdir(parents=True, exist_ok=True)
                if data.get("all"):
                    done = wf_lang.decompile_all()
                    self._json(200, {"decompiled": [p.parent.name for p in done], "state": _state_payload()})
                    return
                fname = data.get("filename")
                if not fname:
                    raise ValueError("Provide filename or all=true")
                bin_file = _safe_child(wf_lang.WATCH_FACES_PREBUILT, fname)
                if data.get("data_b64"):
                    bin_file.write_bytes(base64.b64decode(data["data_b64"]))
                if not bin_file.is_file():
                    raise FileNotFoundError(f"Missing {bin_file.name}")
                proj_dir = wf_lang.WATCH_FACES_PROJECTS / bin_file.stem
                wf_lang.decompile_bin(bin_file, proj_dir)
                self._json(200, {"decompiled": [proj_dir.name], "state": _state_payload()})
                return

            if path == "/api/compile":
                if data.get("all"):
                    done = wf_lang.compile_all()
                    self._json(200, {
                        "compiled": [{"filename": p.name, "size": p.stat().st_size} for p in done],
                        "state": _state_payload(),
                    })
                    return
                proj_name = data.get("project")
                if not proj_name:
                    raise ValueError("Provide project or all=true")
                proj_dir = _safe_child(wf_lang.WATCH_FACES_PROJECTS, proj_name)
                out_bin = wf_lang.compile_project(proj_dir)
                self._json(200, {
                    "compiled": [{"filename": out_bin.name, "size": out_bin.stat().st_size}],
                    "state": _state_payload(),
                })
                return

            if path == "/api/project/create":
                name = data.get("name", "").strip()
                proj_dir = _safe_child(wf_lang.WATCH_FACES_PROJECTS, name)
                if proj_dir.exists():
                    raise ValueError(f"Project {name!r} already exists")
                (proj_dir / "assets").mkdir(parents=True, exist_ok=True)
                wf_def = Watchface(name=name, main=Screen(elements=[]))
                (proj_dir / "watchface.py").write_text(wf_lang.emit_watchface_py(wf_def), encoding="utf-8")
                self._json(200, {"project": _project_payload(proj_dir), "state": _state_payload()})
                return

            if path == "/api/watch/address":
                addr = (data.get("address") or "").strip().upper()
                st = cw.load_state()
                if addr:
                    st["pinned_address"] = addr
                else:
                    st.pop("pinned_address", None)
                cw.save_state(st)
                self._json(200, {"state": _state_payload()})
                return

            if path == "/api/watch/action":
                action = data.get("action")
                st = cw.load_state()
                addr = (data.get("address") or st.get("pinned_address") or "").strip()
                addr_args = ["--address", addr] if addr else []

                if action == "scan":
                    jid = _start_job("Scan BLE Watches", [sys.executable, "-m", "cmf_watch_utils.cmf_watch", "scan"])
                elif action == "pair":
                    jid = _start_job("Pair & Save Authkey", [sys.executable, "-m", "cmf_watch_utils.cmf_watch", *addr_args, "pair"])
                elif action == "wf-dials":
                    jid = _start_job("List Watch Face IDs", [sys.executable, "-m", "cmf_watch_utils.cmf_watch", *addr_args, "wf-dials"])
                elif action == "wf-flash":
                    fname = data.get("filename")
                    bin_file = _safe_child(wf_lang.WATCH_FACES_PREBUILT, fname)
                    old_id = str(data.get("old_id", "auto"))
                    jid = _start_job(
                        f"Flash Watch Face {fname}",
                        [sys.executable, "-m", "cmf_watch_utils.cmf_watch", *addr_args, "wf-flash", str(bin_file), "--old-id", old_id],
                    )
                elif action == "wf-delete":
                    did = str(data.get("dial_id") or "").strip()
                    if not did:
                        raise ValueError("dial_id is required")
                    jid = _start_job(
                        f"Delete Watch Face {did}",
                        [sys.executable, "-m", "cmf_watch_utils.cmf_watch", *addr_args, "wf-delete", "--id", did],
                    )
                elif action == "fw-flash":
                    rel = data.get("path", "")
                    fw_path = _safe_rel(REPO_ROOT / "firmware", rel.replace("firmware/", "", 1) if rel.startswith("firmware/") else rel)
                    if not fw_path.is_file():
                        raise FileNotFoundError(f"Firmware not found: {rel}")
                    jid = _start_job(
                        f"Flash Firmware {fw_path.name}",
                        [sys.executable, "-m", "cmf_watch_utils.ota_client", "--image", str(fw_path), *addr_args],
                    )
                elif action == "fw-build":
                    ver = str(data.get("version_code", "0x10003"))
                    jid = _start_job("Build Custom Firmware", [str(TOOLS_DIR / "scripts" / "build-fw.sh"), ver], cwd=REPO_ROOT)
                elif action == "apps-list":
                    jid = _start_job("List Watch Apps", [sys.executable, "-m", "wp2apps.cli", "list", *addr_args])
                elif action == "apps-install":
                    fname = data.get("filename")
                    app_file = _safe_child(WATCH_APPS_PREBUILT, fname)
                    extra = ["--slot", "loader"] if app_file.stem == "loader" else []
                    jid = _start_job(
                        f"Install App {fname}",
                        [sys.executable, "-m", "wp2apps.cli", "install", str(app_file), *extra, *addr_args],
                    )
                else:
                    raise ValueError(f"Unknown watch action: {action!r}")

                self._json(200, {"job_id": jid})
                return

            if path.startswith("/api/project/"):
                rest = path[len("/api/project/"):]
                parts = rest.split("/", 1)
                proj_dir = _safe_child(wf_lang.WATCH_FACES_PROJECTS, parts[0])
                action = parts[1] if len(parts) > 1 else ""

                if action == "save":
                    wf_py = proj_dir / "watchface.py"
                    old_text = wf_py.read_text(encoding="utf-8") if wf_py.is_file() else ""
                    if "raw_code" in data:
                        wf_py.write_text(data["raw_code"], encoding="utf-8")
                    elif "watchface" in data:
                        wf_def = _wf_from_json(data["watchface"])
                        wf_py.write_text(wf_lang.emit_watchface_py(wf_def), encoding="utf-8")
                    else:
                        raise ValueError("Expected watchface or raw_code")
                    try:
                        payload = _project_payload(proj_dir)
                    except Exception:
                        wf_py.write_text(old_text, encoding="utf-8")
                        raise
                    self._json(200, payload)
                    return

                if action == "asset":
                    fname = Path(data["filename"]).name
                    if not fname.lower().endswith(".png"):
                        fname += ".png"
                    assets_dir = proj_dir / "assets"
                    assets_dir.mkdir(parents=True, exist_ok=True)
                    dest = _safe_child(assets_dir, fname)
                    dest.write_bytes(base64.b64decode(data["data_b64"]))
                    self._json(200, _project_payload(proj_dir))
                    return

                if action == "generate_asset":
                    created = _generate_assets(proj_dir, data)
                    payload = _project_payload(proj_dir)
                    payload["created"] = created
                    self._json(200, payload)
                    return

            self._json(404, {"error": f"Not found: {path}"})
        except Exception as exc:
            traceback.print_exc()
            self._json(400, {"error": str(exc)})

    def do_DELETE(self) -> None:
        try:
            parsed = urlparse(self.path)
            path = unquote(parsed.path)
            qs = parse_qs(parsed.query)

            if path.startswith("/api/project/"):
                rest = path[len("/api/project/"):]
                parts = rest.split("/", 1)
                proj_dir = _safe_child(wf_lang.WATCH_FACES_PROJECTS, parts[0])
                if len(parts) == 1:
                    shutil.rmtree(proj_dir)
                    self._json(200, {"state": _state_payload()})
                    return
                if parts[1] == "asset":
                    rel = (qs.get("path") or [""])[0]
                    target = _safe_rel(proj_dir, rel)
                    if target.is_file():
                        target.unlink()
                    self._json(200, _project_payload(proj_dir))
                    return

            if path.startswith("/api/prebuilt/"):
                fname = path[len("/api/prebuilt/"):]
                target = _safe_child(wf_lang.WATCH_FACES_PREBUILT, fname)
                if target.is_file():
                    target.unlink()
                self._json(200, {"state": _state_payload()})
                return

            self._json(404, {"error": f"Not found: {path}"})
        except Exception as exc:
            traceback.print_exc()
            self._json(400, {"error": str(exc)})


def serve(host: str = "0.0.0.0", port: int = 12000) -> None:
    ThreadingHTTPServer.allow_reuse_address = True
    try:
        httpd = ThreadingHTTPServer((host, port), StudioHandler)
    except OSError as exc:
        if exc.errno == 98:
            print(f"Port {port} is already in use (Watchface Studio is likely already running at http://localhost:{port}).", flush=True)
            return
        raise
    print(f"CMF Watchface Studio running at http://localhost:{port} (bound to {host}:{port})", flush=True)
    try:
        httpd.serve_forever()
    except KeyboardInterrupt:
        print("\nShutting down Watchface Studio.")
    finally:
        httpd.server_close()


def main(argv: list[str] | None = None) -> int:
    ap = argparse.ArgumentParser(description="CMF Watchface Studio Web GUI")
    ap.add_argument("--host", default="0.0.0.0")
    ap.add_argument("--port", type=int, default=12000)
    args = ap.parse_args(argv)
    serve(args.host, args.port)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
