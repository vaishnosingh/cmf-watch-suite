//! 3-page LVGL UI for CMF Buds 2 Plus on the CMF Watch Pro 2 (466 x 466 round AMOLED).
//!
//! - Page 0  MEDIA : dot-matrix album cover, song title only, big prev / play-pause / next
//! - Page 1  SEEK  : volume up on top, big seek bar in the middle, volume down at the bottom
//! - Page 2  BUDS  : battery (L / case / R) on top, big ANC buttons, Find My Buds below
//!
//! Round-screen rule used for every placement: at vertical distance `d` from the centre
//! (233 px) the visible chord is `2*sqrt(233^2 - d^2)`; each row is sized so its top and
//! bottom edges fit inside that chord.
//!
//! Battery notes: nothing animates or redraws on a timer. `page_sig()` lets the app skip
//! redraws when nothing visible changed, and only the page on screen is ever updated.
//!
//! Icons are drawn from plain rounded rectangles (triangles are stacks of thin bars), so
//! they never depend on a font having symbol glyphs.

use crate::proto::{self, AncMode, BudsState};
use cmf_wp2_app::lv::{
    Align, BUF, Batch, Class, CONTENT, Ev, Flag, FlexAlign, Flow, LongMode, LvError, Obj, Prop,
    ROOT, StockFont,
};
use cmf_wp2_app::stock::{self, Pager};
use core::cell::Cell;

pub const FONT_LG: u8 = 0;
pub const FONT_MD: u8 = 1;
pub const FONT_SM: u8 = 2;

// ── Palette (RGB565) ────────────────────────────────────────────────────────
const BG_CARD: i32 = 0x18E3;
const BG_PILL: i32 = 0x2966;
const BG_PILL_PRESS: i32 = 0x4229;
const ACCENT: i32 = stock::ACCENT;
const ACCENT_BLUE: i32 = 0x2D7F;
const TEXT_MUTED: i32 = stock::GREY;
const WHITE: i32 = stock::WHITE;
const OFF_GREY: i32 = 0x52AB;
const GREEN: i32 = 0x364B;
const AMBER: i32 = 0xFD84;
const RED: i32 = 0xFA27;
const CELL_A: i32 = 0x2104; // empty-cover checker colours
const CELL_B: i32 = 0x18C3;

// ── Geometry ────────────────────────────────────────────────────────────────
/// Cover mosaic: GRID x GRID dots (6x6 aligns cleanly with 48x48 RGB332 blocks).
const GRID: usize = 6;
const CELL: i32 = 33;
const GAP: i32 = 2;
const COVER: i32 = GRID as i32 * CELL + (GRID as i32 - 1) * GAP; // 208

const SEEK_W: i32 = 360;
const SEEK_H: i32 = 44;
const KNOB: i32 = 38;
const VOL_W: i32 = 200;
const VOL_H: i32 = 10;
const BAT_W: i32 = 60;
const BAT_H: i32 = 8;
const ROW_H: i32 = 6; // thickness of the bars that make up a triangle icon

/// Clear both Clickable and Scrollable on passive decorations so swipes chain directly to Pager.
const PASSIVE: &[Flag] = &[Flag::Clickable, Flag::Scrollable];

/// Actions fired by user interaction.
#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Action {
    AncMode(AncMode),
    PlayPause,
    Prev,
    Next,
    VolDown,
    VolUp,
    /// Seek to this position in seconds (from slider drag).
    SeekChanged(u16),
    /// Ring both buds, or stop ringing if they are already ringing.
    FindToggle,
}

#[derive(Clone, Copy)]
struct Parts {
    o: [Obj; 16],
    n: usize,
}

impl Parts {
    fn new() -> Self {
        Parts { o: [ROOT; 16], n: 0 }
    }
    fn push(&mut self, obj: Obj) {
        if self.n < self.o.len() {
            self.o[self.n] = obj;
            self.n += 1;
        }
    }
}

#[derive(Clone, Copy)]
struct BatCard {
    val: Obj,
    fill: Obj,
}

/// A button built from a visual face + icon parts + a transparent hit-button on top.
#[derive(Clone, Copy)]
struct Shape {
    wrap: Obj,
}

pub struct Screen {
    pub pager: Pager<3>,
    // ── Page 0: Media ───────────────────────────────────────────
    cells: [Obj; GRID * GRID],
    lbl_title: Obj,
    btn_prev: Obj,
    btn_play: Obj,
    btn_next: Obj,
    play_icon: Parts,
    pause_icon: Parts,
    // ── Page 1: Seek + volume ───────────────────────────────────
    btn_vol_up: Obj,
    btn_vol_down: Obj,
    lbl_vol: Obj,
    vol_fill: Obj,
    pub seek_slider: Obj,
    seek_fill: Obj,
    seek_knob: Obj,
    lbl_time: Obj,
    // ── Page 2: Buds ────────────────────────────────────────────
    lbl_status: Obj,
    bat: [BatCard; 3], // left, case, right
    btn_anc: Obj,
    lbl_anc: Obj,
    btn_transp: Obj,
    btn_off: Obj,
    btn_find: Obj,
    lbl_find: Obj,
    // Redraw gates (interior mutability: `update*` take &self)
    art_key: Cell<u32>,
    shown_playing: Cell<u8>,
}

pub fn load_fonts(b: &mut Batch) -> Result<(), LvError> {
    b.font(FONT_LG, StockFont::F28M)?;
    b.font(FONT_MD, StockFont::F24M)?;
    b.font(FONT_SM, StockFont::F18M)
}

/// Flush the batch if it is full before retrying a single operation.
fn step<F>(b: &mut Batch, flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>, mut f: F) -> Result<(), LvError>
where
    F: FnMut(&mut Batch) -> Result<(), LvError>,
{
    match f(b) {
        Err(LvError::Full) => {
            flush(b)?;
            f(b)
        }
        other => other,
    }
}

/// Like `step`, but for closures that CREATE a widget and then style it.
///
/// `step` retries the whole closure on `Full`; if that happens halfway through a widget
/// the retry creates it a second time and the first copy stays on screen as an orphan.
/// Flushing when the batch is more than half full guarantees a widget (a few hundred
/// bytes) always starts with room to finish.
fn create_step<F>(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    f: F,
) -> Result<(), LvError>
where
    F: FnMut(&mut Batch) -> Result<(), LvError>,
{
    if b.bytes().len() > BUF / 2 {
        flush(b)?;
    }
    step(b, flush, f)
}

/// Rounded pill button with a centred text label. Returns `(button, label)`.
fn pill(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    font: u8,
    text: &str,
) -> Result<(Obj, Obj), LvError> {
    let mut btn = ROOT;
    create_step(b, flush, |b| {
        btn = b.create(Class::Btn, parent)?;
        b.size(btn, w, h)?;
        b.style(btn, Prop::Radius, 0, h / 2)?;
        b.style(btn, Prop::BgColor, 0, BG_PILL)?;
        b.style(btn, Prop::BgOpa, 0, 255)?;
        b.style(btn, Prop::BgColor, stock::PRESSED, BG_PILL_PRESS)?;
        b.style(btn, Prop::BorderWidth, 0, 0)?;
        for p in [Prop::PadTop, Prop::PadBottom, Prop::PadLeft, Prop::PadRight] {
            b.style(btn, p, 0, 0)?;
        }
        b.flags(btn, &[], &[Flag::Scrollable])?;
        b.events(btn, &[Ev::Clicked])
    })?;
    let mut lbl = ROOT;
    create_step(b, flush, |b| {
        lbl = b.create(Class::Label, btn)?;
        b.style(lbl, Prop::TextFont, 0, font as i32)?;
        b.style(lbl, Prop::TextColor, 0, WHITE)?;
        b.style(lbl, Prop::TextAlign, 0, 2)?;
        b.flags(lbl, &[], PASSIVE)?;
        b.text(lbl, text)?;
        b.align(lbl, Align::Center, 0, 0)
    })?;
    Ok((btn, lbl))
}

/// Horizontal flex row. `bg = Some(colour)` draws a rounded card behind it.
fn row_box(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    bg: Option<i32>,
) -> Result<Obj, LvError> {
    let mut box_obj = ROOT;
    create_step(b, flush, |b| {
        box_obj = b.create(Class::Obj, parent)?;
        b.size(box_obj, w, h)?;
        b.style(box_obj, Prop::Radius, 0, h / 2)?;
        if let Some(c) = bg {
            b.style(box_obj, Prop::BgColor, 0, c)?;
            b.style(box_obj, Prop::BgOpa, 0, 255)?;
        } else {
            b.style(box_obj, Prop::BgOpa, 0, 0)?;
        }
        b.style(box_obj, Prop::BorderWidth, 0, 0)?;
        for p in [Prop::PadTop, Prop::PadBottom, Prop::PadLeft, Prop::PadRight] {
            b.style(box_obj, p, 0, 0)?;
        }
        b.flex(box_obj, Flow::Row, FlexAlign::SpaceEvenly, FlexAlign::Center, FlexAlign::Center)?;
        b.flags(box_obj, &[], PASSIVE)
    })?;
    Ok(box_obj)
}

/// Centered passive text label with given font/colour.
fn text_label(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    font: u8,
    color: i32,
    text: &str,
) -> Result<Obj, LvError> {
    let mut l = ROOT;
    create_step(b, flush, |b| {
        l = b.create(Class::Label, parent)?;
        b.size(l, w, h)?;
        b.style(l, Prop::TextFont, 0, font as i32)?;
        b.style(l, Prop::TextColor, 0, color)?;
        b.style(l, Prop::TextAlign, 0, 2)?;
        b.flags(l, &[], PASSIVE)?;
        b.text(l, text)
    })?;
    Ok(l)
}

/// Strip tile padding/border/background so fixed-position children align cleanly inside `466x466`.
fn init_page(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    page: Obj,
) -> Result<(), LvError> {
    step(b, flush, |b| {
        for p in [
            Prop::PadTop,
            Prop::PadBottom,
            Prop::PadLeft,
            Prop::PadRight,
            Prop::BorderWidth,
            Prop::Radius,
            Prop::BgOpa,
        ] {
            b.style(page, p, 0, 0)?;
        }
        Ok(())
    })
}

// ── Shape-built icons ───────────────────────────────────────────────────────

/// A rounded bar placed relative to the CENTRE of `parent` (no layout, plain offsets).
fn bar(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    dx: i32,
    dy: i32,
    radius: i32,
    color: i32,
) -> Result<Obj, LvError> {
    let mut o = ROOT;
    create_step(b, flush, |b| {
        o = b.create(Class::Obj, parent)?;
        b.size(o, w, h)?;
        b.style(o, Prop::Radius, 0, radius)?;
        b.style(o, Prop::BgColor, 0, color)?;
        b.style(o, Prop::BgOpa, 0, 255)?;
        b.style(o, Prop::BorderWidth, 0, 0)?;
        b.flags(o, &[], PASSIVE)?;
        b.align(o, Align::Center, dx as _, dy as _)
    })?;
    Ok(o)
}

/// Solid triangle made of thin bars. `right` = point faces right (play / next).
/// `cx`,`cy` = centre of the triangle's bounding box relative to `parent`'s centre.
fn triangle(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    cx: i32,
    cy: i32,
    right: bool,
    color: i32,
    parts: &mut Parts,
) -> Result<(), LvError> {
    let n = (h / ROW_H).max(1);
    for i in 0..n {
        let t = ((2 * i + 1) - n).abs(); // distance from the middle, in half rows
        let rw = ((w * (n - t + 1)) / n).clamp(4, w);
        let dy = cy + i * ROW_H + ROW_H / 2 - n * ROW_H / 2;
        let off = (w - rw) / 2;
        let dx = if right { cx - off } else { cx + off };
        let o = bar(b, flush, parent, rw, ROW_H, dx, dy, 0, color)?;
        parts.push(o);
    }
    Ok(())
}

/// Visual part of a button: wrapper + coloured face. Icons are added as children of the
/// wrapper afterwards, then `shape_hit` adds the transparent clickable button on top.
fn shape_base(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    bg: i32,
) -> Result<Shape, LvError> {
    let mut wrap = ROOT;
    create_step(b, flush, |b| {
        wrap = b.create(Class::Obj, parent)?;
        b.size(wrap, w, h)?;
        b.style(wrap, Prop::BgOpa, 0, 0)?;
        b.style(wrap, Prop::BorderWidth, 0, 0)?;
        for p in [Prop::PadTop, Prop::PadBottom, Prop::PadLeft, Prop::PadRight] {
            b.style(wrap, p, 0, 0)?;
        }
        b.flags(wrap, &[], PASSIVE)
    })?;
    create_step(b, flush, |b| {
        let face = b.create(Class::Obj, wrap)?;
        b.size(face, w, h)?;
        b.style(face, Prop::Radius, 0, h / 2)?;
        b.style(face, Prop::BgColor, 0, bg)?;
        b.style(face, Prop::BgOpa, 0, 255)?;
        b.style(face, Prop::BorderWidth, 0, 0)?;
        b.flags(face, &[], PASSIVE)?;
        b.align(face, Align::Center, 0, 0)
    })?;
    Ok(Shape { wrap })
}

/// Transparent button on top of a shape. Flashes a translucent white while pressed.
fn shape_hit(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    shape: Shape,
    w: i32,
    h: i32,
) -> Result<Obj, LvError> {
    let mut hit = ROOT;
    create_step(b, flush, |b| {
        hit = b.create(Class::Btn, shape.wrap)?;
        b.size(hit, w, h)?;
        b.style(hit, Prop::Radius, 0, h / 2)?;
        b.style(hit, Prop::BgColor, 0, WHITE)?;
        b.style(hit, Prop::BgOpa, 0, 0)?;
        b.style(hit, Prop::BgOpa, stock::PRESSED, 60)?;
        b.style(hit, Prop::BorderWidth, 0, 0)?;
        for p in [Prop::PadTop, Prop::PadBottom, Prop::PadLeft, Prop::PadRight] {
            b.style(hit, p, 0, 0)?;
        }
        b.flags(hit, &[], &[Flag::Scrollable])?;
        b.events(hit, &[Ev::Clicked])?;
        b.align(hit, Align::Center, 0, 0)
    })?;
    Ok(hit)
}

fn set_hidden(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parts: &Parts,
    hidden: bool,
) -> Result<(), LvError> {
    for i in 0..parts.n {
        let o = parts.o[i];
        step(b, flush, |b| {
            b.flags(
                o,
                if hidden { &[Flag::Hidden] } else { &[] },
                if hidden { &[] } else { &[Flag::Hidden] },
            )
        })?;
    }
    Ok(())
}

/// Plain "track + rounded fill" bar (no touch input). Returns `(track, fill)`.
fn track_fill(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    fill_color: i32,
) -> Result<(Obj, Obj), LvError> {
    let mut track = ROOT;
    create_step(b, flush, |b| {
        track = b.create(Class::Obj, parent)?;
        b.size(track, w, h)?;
        b.style(track, Prop::Radius, 0, h / 2)?;
        b.style(track, Prop::BgColor, 0, BG_PILL)?;
        b.style(track, Prop::BgOpa, 0, 255)?;
        b.style(track, Prop::BorderWidth, 0, 0)?;
        for p in [Prop::PadTop, Prop::PadBottom, Prop::PadLeft, Prop::PadRight] {
            b.style(track, p, 0, 0)?;
        }
        b.flags(track, &[], PASSIVE)
    })?;
    let mut fill = ROOT;
    create_step(b, flush, |b| {
        fill = b.create(Class::Obj, track)?;
        b.size(fill, h, h)?;
        b.style(fill, Prop::Radius, 0, h / 2)?;
        b.style(fill, Prop::BgColor, 0, fill_color)?;
        b.style(fill, Prop::BgOpa, 0, 255)?;
        b.style(fill, Prop::BorderWidth, 0, 0)?;
        b.flags(fill, &[], PASSIVE)?;
        b.align(fill, Align::Center, (-(w - h) / 2) as _, 0)
    })?;
    Ok((track, fill))
}

/// Touch seek bar: track + visible fill + white knob, with an invisible slider on top that
/// only receives the finger. (The stock slider's filled part is not visible on this
/// firmware, which is why the old bar never looked filled.) Returns `(track, fill, knob, slider)`.
fn progress_bar(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    w: i32,
    h: i32,
    range_max: i32,
) -> Result<(Obj, Obj, Obj, Obj), LvError> {
    let (track, fill) = track_fill(b, flush, parent, w, h, ACCENT)?;
    let mut knob = ROOT;
    create_step(b, flush, |b| {
        knob = b.create(Class::Obj, track)?;
        b.size(knob, KNOB, KNOB)?;
        b.style(knob, Prop::Radius, 0, KNOB / 2)?;
        b.style(knob, Prop::BgColor, 0, WHITE)?;
        b.style(knob, Prop::BgOpa, 0, 255)?;
        b.style(knob, Prop::BorderWidth, 0, 0)?;
        b.flags(knob, &[], PASSIVE)?;
        b.align(knob, Align::Center, (-(w - h) / 2) as _, 0)
    })?;
    let mut slider = ROOT;
    create_step(b, flush, |b| {
        slider = b.create(Class::Slider, track)?;
        b.size(slider, w, h)?;
        b.style(slider, Prop::BgOpa, 0, 0)?; // invisible; touch input only
        b.style(slider, Prop::BorderWidth, 0, 0)?;
        b.range(slider, 0, range_max)?;
        b.events(slider, &[Ev::ValueChanged])
    })?;
    Ok((track, fill, knob, slider))
}

fn battery_card(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
    caption: &str,
) -> Result<BatCard, LvError> {
    let mut card = ROOT;
    create_step(b, flush, |b| {
        card = b.create(Class::Obj, parent)?;
        b.size(card, 96, 96)?;
        b.style(card, Prop::Radius, 0, 26)?;
        b.style(card, Prop::BgColor, 0, BG_CARD)?;
        b.style(card, Prop::BgOpa, 0, 255)?;
        b.style(card, Prop::BorderWidth, 0, 0)?;
        b.flags(card, &[], PASSIVE)
    })?;
    create_step(b, flush, |b| {
        let c = b.create(Class::Label, card)?;
        b.size(c, 90, CONTENT)?;
        b.style(c, Prop::TextFont, 0, FONT_SM as i32)?;
        b.style(c, Prop::TextColor, 0, TEXT_MUTED)?;
        b.style(c, Prop::TextAlign, 0, 2)?;
        b.flags(c, &[], PASSIVE)?;
        b.text(c, caption)?;
        b.align(c, Align::Center, 0, -30)
    })?;
    let mut val = ROOT;
    create_step(b, flush, |b| {
        val = b.create(Class::Label, card)?;
        b.size(val, 90, CONTENT)?;
        b.style(val, Prop::TextFont, 0, FONT_MD as i32)?;
        b.style(val, Prop::TextColor, 0, WHITE)?;
        b.style(val, Prop::TextAlign, 0, 2)?;
        b.flags(val, &[], PASSIVE)?;
        b.text(val, "--")?;
        b.align(val, Align::Center, 0, -2)
    })?;
    let (track, fill) = track_fill(b, flush, card, BAT_W, BAT_H, GREEN)?;
    create_step(b, flush, |b| b.align(track, Align::Center, 0, 30))?;
    Ok(BatCard { val, fill })
}

/// Dot-matrix cover: GRID x GRID dots placed directly in `cover` (no intermediate flex rows).
fn build_cover(
    b: &mut Batch,
    flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    parent: Obj,
) -> Result<(Obj, [Obj; GRID * GRID]), LvError> {
    let mut cover = ROOT;
    create_step(b, flush, |b| {
        cover = b.create(Class::Obj, parent)?;
        b.size(cover, COVER, COVER)?;
        b.style(cover, Prop::BgOpa, 0, 0)?;
        b.style(cover, Prop::BorderWidth, 0, 0)?;
        for p in [Prop::PadTop, Prop::PadBottom, Prop::PadLeft, Prop::PadRight] {
            b.style(cover, p, 0, 0)?;
        }
        b.flags(cover, &[], PASSIVE)
    })?;
    let mut cells = [ROOT; GRID * GRID];
    for gy in 0..GRID {
        for gx in 0..GRID {
            let mut c = ROOT;
            let col = if (gx + gy) % 2 == 0 { CELL_A } else { CELL_B };
            let px = (gx as i32 * (CELL + GAP)) as i16;
            let py = (gy as i32 * (CELL + GAP)) as i16;
            create_step(b, flush, |b| {
                c = b.create(Class::Obj, cover)?;
                b.size(c, CELL, CELL)?;
                b.style(c, Prop::Radius, 0, 6)?;
                b.style(c, Prop::BgColor, 0, col)?;
                b.style(c, Prop::BgOpa, 0, 255)?;
                b.style(c, Prop::BorderWidth, 0, 0)?;
                b.flags(c, &[], PASSIVE)?;
                b.align(c, Align::TopLeft, px, py)
            })?;
            cells[gy * GRID + gx] = c;
        }
    }
    Ok((cover, cells))
}

// ── Text helpers ────────────────────────────────────────────────────────────

/// Format seconds as `M:SS` (capped at 99:59). Returns bytes written.
fn fmt_time(buf: &mut [u8; 8], secs: u16) -> usize {
    let secs = secs.min(99 * 60 + 59);
    let m = secs / 60;
    let s = secs % 60;
    let mut n = 0usize;
    if m >= 10 {
        buf[n] = b'0' + (m / 10) as u8;
        n += 1;
    }
    buf[n] = b'0' + (m % 10) as u8;
    n += 1;
    buf[n] = b':';
    n += 1;
    buf[n] = b'0' + (s / 10) as u8;
    n += 1;
    buf[n] = b'0' + (s % 10) as u8;
    n += 1;
    n
}

/// Shorten `src` to at most `max` characters, adding "..." when cut.
fn ellipsize<'a>(src: &'a str, max: usize, buf: &'a mut [u8; 80]) -> &'a str {
    if src.chars().count() <= max {
        return src;
    }
    let end = src.char_indices().nth(max).map(|(i, _)| i).unwrap_or(src.len());
    let end = end.min(buf.len() - 3);
    buf[..end].copy_from_slice(&src.as_bytes()[..end]);
    buf[end..end + 3].copy_from_slice(b"...");
    core::str::from_utf8(&buf[..end + 3]).unwrap_or("")
}

fn put_bytes(buf: &mut [u8], n: &mut usize, src: &[u8]) {
    let take = src.len().min(buf.len() - *n);
    buf[*n..*n + take].copy_from_slice(&src[..take]);
    *n += take;
}

fn put_u(buf: &mut [u8], n: &mut usize, mut v: u32) {
    let mut tmp = [0u8; 10];
    let mut i = tmp.len();
    loop {
        i -= 1;
        tmp[i] = b'0' + (v % 10) as u8;
        v /= 10;
        if v == 0 {
            break;
        }
    }
    put_bytes(buf, n, &tmp[i..]);
}

/// Next ANC strength when the ANC button is tapped while ANC is already on.
fn next_strength(m: AncMode) -> AncMode {
    match m {
        AncMode::AncAdaptive => AncMode::AncHigh,
        AncMode::AncHigh => AncMode::AncMid,
        AncMode::AncMid => AncMode::AncLow,
        _ => AncMode::AncAdaptive,
    }
}

/// Cheap fingerprint of everything page `page` shows. The app redraws a page only when
/// this changes, so playback-position ticks do not wake the display pipeline on pages
/// where they are invisible.
pub fn page_sig(s: &BudsState, page: usize) -> u32 {
    let mut h: u32 = 0x811C_9DC5;
    let mut mix = |v: u32| {
        h ^= v;
        h = h.wrapping_mul(16_777_619);
    };
    match page {
        0 => {
            mix(s.media_active as u32);
            mix(s.playing as u32);
            mix(s.art_ready as u32);
            mix(s.art_gen);
            let len = (s.title_len as usize).min(s.track_title.len());
            mix(len as u32);
            for &c in &s.track_title[..len] {
                mix(c as u32);
            }
            let alen = (s.artist_len as usize).min(s.track_artist.len());
            mix(alen as u32);
            for &c in &s.track_artist[..alen] {
                mix(c as u32);
            }
        }
        1 => {
            mix(s.pos_sec as u32);
            mix(s.dur_sec as u32);
            mix(s.volume as u32);
            mix(s.max_volume as u32);
            mix(s.seek_lock as u32);
        }
        _ => {
            mix(s.bridge_online as u32);
            mix(s.buds_connected as u32);
            mix(s.anc as u32);
            mix(s.bat_left as u32);
            mix(s.bat_right as u32);
            mix(s.bat_case as u32);
            mix(s.ring_mask as u32);
        }
    }
    h
}

impl Screen {
    pub fn build(
        b: &mut Batch,
        s: &BudsState,
        flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    ) -> Result<Self, LvError> {
        step(b, flush, |b| {
            b.style(ROOT, Prop::TextFont, 0, FONT_MD as i32)?;
            b.style(ROOT, Prop::TextColor, 0, WHITE)
        })?;

        let mut pager = Pager {
            root: ROOT,
            obj: ROOT,
            pages: [ROOT; 3],
            dots: [ROOT; 3],
            at: 0,
            n: 3,
        };
        create_step(b, flush, |b| {
            pager = stock::pager::<3>(b, 3)?;
            Ok(())
        })?;

        // ═══ Page 0 - Media ══════════════════════════════════════════════════
        // Fixed single-line title & direct TopMid placement keep Page 0 <= 410 px (< 466)
        // so vertical swipes chain straight to Pager without inner scroll or flex overhead.
        let p0 = pager.pages[0];
        init_page(b, flush, p0)?;

        let (cover, cells) = build_cover(b, flush, p0)?;
        step(b, flush, |b| b.align(cover, Align::TopMid, 0, 34))?;

        let lbl_title = text_label(b, flush, p0, 380, 36, FONT_LG, WHITE, "No media")?;
        step(b, flush, |b| {
            b.long_mode(lbl_title, LongMode::Dot)?;
            b.align(lbl_title, Align::TopMid, 0, 252)
        })?;

        let r_tr = row_box(b, flush, p0, 340, 112, None)?;
        step(b, flush, |b| b.align(r_tr, Align::TopMid, 0, 298))?;

        // Prev: bar + left-pointing triangle
        let prev = shape_base(b, flush, r_tr, 84, 84, BG_PILL)?;
        let mut tmp = Parts::new();
        bar(b, flush, prev.wrap, 5, 30, -13, 0, 2, WHITE)?;
        triangle(b, flush, prev.wrap, 22, 30, 5, 0, false, WHITE, &mut tmp)?;
        let btn_prev = shape_hit(b, flush, prev, 84, 84)?;

        // Play / pause: big accent circle; triangle and pause bars are swapped by update
        let play = shape_base(b, flush, r_tr, 112, 112, ACCENT)?;
        let mut play_icon = Parts::new();
        triangle(b, flush, play.wrap, 32, 42, 3, 0, true, WHITE, &mut play_icon)?;
        let mut pause_icon = Parts::new();
        pause_icon.push(bar(b, flush, play.wrap, 12, 42, -13, 0, 4, WHITE)?);
        pause_icon.push(bar(b, flush, play.wrap, 12, 42, 13, 0, 4, WHITE)?);
        let btn_play = shape_hit(b, flush, play, 112, 112)?;

        // Next: right-pointing triangle + bar
        let next = shape_base(b, flush, r_tr, 84, 84, BG_PILL)?;
        let mut tmp2 = Parts::new();
        triangle(b, flush, next.wrap, 22, 30, -5, 0, true, WHITE, &mut tmp2)?;
        bar(b, flush, next.wrap, 5, 30, 13, 0, 2, WHITE)?;
        let btn_next = shape_hit(b, flush, next, 84, 84)?;

        // ═══ Page 1 - Seek + volume ══════════════════════════════════════════
        flush(b)?;
        let p1 = pager.pages[1];
        init_page(b, flush, p1)?;

        let up = shape_base(b, flush, p1, 240, 76, BG_PILL)?;
        step(b, flush, |b| b.align(up.wrap, Align::TopMid, 0, 34))?;
        bar(b, flush, up.wrap, 36, 8, 0, 0, 4, WHITE)?;
        bar(b, flush, up.wrap, 8, 36, 0, 0, 4, WHITE)?;
        let btn_vol_up = shape_hit(b, flush, up, 240, 76)?;

        let lbl_vol = text_label(b, flush, p1, 300, CONTENT, FONT_MD, WHITE, "Volume")?;
        step(b, flush, |b| b.align(lbl_vol, Align::TopMid, 0, 118))?;
        let (vt, vol_fill) = track_fill(b, flush, p1, VOL_W, VOL_H, ACCENT_BLUE)?;
        step(b, flush, |b| b.align(vt, Align::TopMid, 0, 152))?;

        let (st_track, seek_fill, seek_knob, seek_slider) =
            progress_bar(b, flush, p1, SEEK_W, SEEK_H, 1000)?;
        step(b, flush, |b| b.align(st_track, Align::TopMid, 0, 198))?;

        let lbl_time = text_label(b, flush, p1, 300, CONTENT, FONT_MD, TEXT_MUTED, "0:00 / 0:00")?;
        step(b, flush, |b| b.align(lbl_time, Align::TopMid, 0, 250))?;

        let down = shape_base(b, flush, p1, 240, 76, BG_PILL)?;
        step(b, flush, |b| b.align(down.wrap, Align::TopMid, 0, 304))?;
        bar(b, flush, down.wrap, 36, 8, 0, 0, 4, WHITE)?;
        let btn_vol_down = shape_hit(b, flush, down, 240, 76)?;

        // ═══ Page 2 - Buds ═══════════════════════════════════════════════════
        flush(b)?;
        let p2 = pager.pages[2];
        init_page(b, flush, p2)?;

        let lbl_status = text_label(b, flush, p2, 260, CONTENT, FONT_SM, TEXT_MUTED, "")?;
        step(b, flush, |b| b.align(lbl_status, Align::TopMid, 0, 34))?;

        let r_bat = row_box(b, flush, p2, 320, 96, None)?;
        step(b, flush, |b| b.align(r_bat, Align::TopMid, 0, 70))?;
        let bat = [
            battery_card(b, flush, r_bat, "LEFT")?,
            battery_card(b, flush, r_bat, "CASE")?,
            battery_card(b, flush, r_bat, "RIGHT")?,
        ];

        let r_anc = row_box(b, flush, p2, 400, 96, None)?;
        step(b, flush, |b| b.align(r_anc, Align::TopMid, 0, 180))?;
        let (btn_anc, lbl_anc) = pill(b, flush, r_anc, 144, 88, FONT_MD, "ANC")?;
        let (btn_transp, _) = pill(b, flush, r_anc, 120, 88, FONT_MD, "Transp")?;
        let (btn_off, _) = pill(b, flush, r_anc, 96, 88, FONT_MD, "Off")?;

        let (btn_find, lbl_find) = pill(b, flush, p2, 300, 88, FONT_LG, "Find My Buds")?;
        step(b, flush, |b| b.align(btn_find, Align::TopMid, 0, 290))?;

        let scr = Self {
            pager,
            cells,
            lbl_title,
            btn_prev,
            btn_play,
            btn_next,
            play_icon,
            pause_icon,
            btn_vol_up,
            btn_vol_down,
            lbl_vol,
            vol_fill,
            seek_slider,
            seek_fill,
            seek_knob,
            lbl_time,
            lbl_status,
            bat,
            btn_anc,
            lbl_anc,
            btn_transp,
            btn_off,
            btn_find,
            lbl_find,
            art_key: Cell::new(u32::MAX),
            shown_playing: Cell::new(2),
        };
        scr.update(b, s, flush)?;
        flush(b)?;
        Ok(scr)
    }

    /// Map a fired widget handle to an `Action`.
    pub fn action_for(&self, handle: u16, slider_value: i32, s: &BudsState) -> Option<Action> {
        let h = Obj(handle);
        if h == self.btn_play { return Some(Action::PlayPause); }
        if h == self.btn_prev { return Some(Action::Prev); }
        if h == self.btn_next { return Some(Action::Next); }
        if h == self.btn_vol_down { return Some(Action::VolDown); }
        if h == self.btn_vol_up { return Some(Action::VolUp); }
        if h == self.seek_slider {
            let dur = s.dur_sec as i32;
            let pos = if dur > 0 { ((slider_value * dur) / 1000) as u16 } else { 0 };
            return Some(Action::SeekChanged(pos));
        }
        if h == self.btn_anc {
            // Tap while ANC is on: cycle Adaptive -> High -> Mid -> Low.
            // Tap while off / transparency: go back to the last ANC strength.
            let mode = if s.anc.is_anc() {
                next_strength(s.anc)
            } else if s.last_anc.is_anc() {
                s.last_anc
            } else {
                AncMode::AncAdaptive
            };
            return Some(Action::AncMode(mode));
        }
        if h == self.btn_transp { return Some(Action::AncMode(AncMode::Transparency)); }
        if h == self.btn_off { return Some(Action::AncMode(AncMode::Off)); }
        if h == self.btn_find { return Some(Action::FindToggle); }
        None
    }

    /// Redraw everything (used once at build and after a pause/resume).
    pub fn update(
        &self,
        b: &mut Batch,
        s: &BudsState,
        flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    ) -> Result<(), LvError> {
        self.update_media(b, s, flush)?;
        self.update_progress(b, s, flush)?;
        self.update_buds(b, s, flush)
    }

    /// Redraw only one page. The app calls this for the page that is on screen.
    pub fn update_page(
        &self,
        b: &mut Batch,
        s: &BudsState,
        flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
        page: usize,
    ) -> Result<(), LvError> {
        match page {
            0 => self.update_media(b, s, flush),
            1 => self.update_progress(b, s, flush),
            _ => self.update_buds(b, s, flush),
        }
    }

    fn update_media(
        &self,
        b: &mut Batch,
        s: &BudsState,
        flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    ) -> Result<(), LvError> {
        // Cover dots: only repainted when artwork (or the playing state) changed.
        let key = (s.art_gen << 2) | ((s.art_ready as u32) << 1) | ((s.media_active || s.title_len > 0) as u32);
        if self.art_key.get() != key {
            for gy in 0..GRID {
                for gx in 0..GRID {
                    let color = if s.art_ready {
                        s.art_cell(gx, gy, GRID) as i32
                    } else if (gx + gy) % 2 == 0 {
                        CELL_A
                    } else {
                        CELL_B
                    };
                    let cell = self.cells[gy * GRID + gx];
                    step(b, flush, |b| b.style(cell, Prop::BgColor, 0, color))?;
                }
            }
            self.art_key.set(key);
        }

        // "Title, Artist" on one line (artist omitted when the phone did not send one).
        // A title that has arrived proves media exists, even if the status flags lag behind.
        let mut cb = [0u8; proto::TRACK_MAX * 2 + 2];
        let mut n = 0usize;
        let title_s = s.track_title_str();
        let artist_s = s.track_artist_str();
        put_bytes(&mut cb, &mut n, title_s.as_bytes());
        if !title_s.is_empty() && !artist_s.is_empty() {
            put_bytes(&mut cb, &mut n, b", ");
            put_bytes(&mut cb, &mut n, artist_s.as_bytes());
        }
        let combined = core::str::from_utf8(&cb[..n]).unwrap_or("");
        let mut tb = [0u8; 80];
        let title = if !combined.is_empty() {
            ellipsize(combined, 24, &mut tb)
        } else if s.media_active || s.playing {
            "Playing"
        } else {
            "No media"
        };
        step(b, flush, |b| b.text(self.lbl_title, title))?;

        // Play <-> pause icon.
        let pv = s.playing as u8;
        if self.shown_playing.get() != pv {
            set_hidden(b, flush, &self.play_icon, s.playing)?;
            set_hidden(b, flush, &self.pause_icon, !s.playing)?;
            self.shown_playing.set(pv);
        }
        Ok(())
    }

    /// Page 1: seek bar + time + volume readout. Cheap enough to call on every drag event.
    pub fn update_progress(
        &self,
        b: &mut Batch,
        s: &BudsState,
        flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    ) -> Result<(), LvError> {
        // Seek: knob centre travels the bar; the fill ends under the knob.
        let frac = if s.dur_sec > 0 {
            ((s.pos_sec as u32 * 1000) / s.dur_sec as u32).min(1000) as i32
        } else {
            0
        };
        let travel = SEEK_W - SEEK_H;
        let center = SEEK_H / 2 + travel * frac / 1000;
        step(b, flush, |b| {
            b.size(self.seek_fill, center, SEEK_H)?;
            b.align(self.seek_fill, Align::Center, ((center - SEEK_W) / 2) as _, 0)?;
            b.align(self.seek_knob, Align::Center, (center - SEEK_W / 2) as _, 0)
        })?;
        if !s.seek_lock {
            // Not while dragging: the transparent slider already holds the finger position.
            step(b, flush, |b| {
                b.range(self.seek_slider, 0, 1000)?;
                b.value(self.seek_slider, frac, false)
            })?;
        }

        // "1:23 / 3:45"
        let mut tbuf = [0u8; 20];
        let mut tmp = [0u8; 8];
        let pos_n = fmt_time(&mut tmp, s.pos_sec);
        tbuf[..pos_n].copy_from_slice(&tmp[..pos_n]);
        tbuf[pos_n..pos_n + 3].copy_from_slice(b" / ");
        let dur_n = fmt_time(&mut tmp, s.dur_sec);
        tbuf[pos_n + 3..pos_n + 3 + dur_n].copy_from_slice(&tmp[..dur_n]);
        let time_str = core::str::from_utf8(&tbuf[..pos_n + 3 + dur_n]).unwrap_or("0:00 / 0:00");
        step(b, flush, |b| b.text(self.lbl_time, time_str))?;

        // "Volume 8/15" + level bar
        let vmax = s.max_volume.max(1) as i32;
        let vval = s.volume.min(s.max_volume) as i32;
        let mut vb = [0u8; 24];
        let mut n = 0usize;
        put_bytes(&mut vb, &mut n, b"Volume ");
        put_u(&mut vb, &mut n, vval as u32);
        put_bytes(&mut vb, &mut n, b"/");
        put_u(&mut vb, &mut n, vmax as u32);
        let vtxt = core::str::from_utf8(&vb[..n]).unwrap_or("Volume");
        step(b, flush, |b| b.text(self.lbl_vol, vtxt))?;

        let vw = (VOL_W * vval / vmax).max(VOL_H);
        step(b, flush, |b| {
            b.size(self.vol_fill, vw, VOL_H)?;
            b.align(self.vol_fill, Align::Center, ((vw - VOL_W) / 2) as _, 0)
        })
    }

    /// Page 2: connection, battery, ANC mode, find-my-buds.
    fn update_buds(
        &self,
        b: &mut Batch,
        s: &BudsState,
        flush: &mut impl FnMut(&mut Batch) -> Result<(), LvError>,
    ) -> Result<(), LvError> {
        let (stxt, scol) = if !s.bridge_online {
            ("Phone bridge offline", TEXT_MUTED)
        } else if !s.buds_connected {
            ("Buds disconnected", AMBER)
        } else {
            ("Connected", GREEN)
        };
        step(b, flush, |b| {
            b.text(self.lbl_status, stxt)?;
            b.style(self.lbl_status, Prop::TextColor, 0, scol)
        })?;

        let vals = [s.bat_left, s.bat_case, s.bat_right];
        for (card, v) in self.bat.iter().zip(vals) {
            let mut tb = [0u8; 5];
            let n = proto::push_pct_opt(&mut tb, v);
            let txt = core::str::from_utf8(&tb[..n]).unwrap_or("--");
            let (fw, col) = if v <= 100 {
                let c = if v >= 40 { GREEN } else if v >= 15 { AMBER } else { RED };
                ((BAT_W * v as i32 / 100).max(BAT_H), c)
            } else {
                (BAT_H, BG_PILL_PRESS)
            };
            step(b, flush, |b| b.text(card.val, txt))?;
            step(b, flush, |b| {
                b.size(card.fill, fw, BAT_H)?;
                b.style(card.fill, Prop::BgColor, 0, col)?;
                b.align(card.fill, Align::Center, (-(BAT_W - fw) / 2) as _, 0)
            })?;
        }

        let anc_on = s.anc.is_anc();
        let anc_txt = if anc_on { s.anc.short_label() } else { "ANC" };
        step(b, flush, |b| {
            b.style(self.btn_anc, Prop::BgColor, 0, if anc_on { ACCENT } else { BG_PILL })?;
            b.text(self.lbl_anc, anc_txt)
        })?;
        step(b, flush, |b| {
            b.style(
                self.btn_transp,
                Prop::BgColor,
                0,
                if s.anc == AncMode::Transparency { ACCENT_BLUE } else { BG_PILL },
            )
        })?;
        step(b, flush, |b| {
            b.style(
                self.btn_off,
                Prop::BgColor,
                0,
                if s.anc == AncMode::Off { OFF_GREY } else { BG_PILL },
            )
        })?;

        let ringing = s.ring_mask != 0;
        step(b, flush, |b| {
            b.style(self.btn_find, Prop::BgColor, 0, if ringing { RED } else { ACCENT_BLUE })?;
            b.text(self.lbl_find, if ringing { "Stop Ringing" } else { "Find My Buds" })
        })
    }
}

#[cfg(test)]
mod tests {
    extern crate std;
    use super::*;
    use cmf_wp2_app::lv::BUF;
    use std::boxed::Box;
    use wp2_core::lvcmd::{self, Table};

    const FONTS: u8 = (1 << FONT_LG) | (1 << FONT_MD) | (1 << FONT_SM);

    fn validate_and_apply(b: &mut Batch, table: &mut Table) -> Result<(), LvError> {
        lvcmd::validate(b.bytes(), table, FONTS).expect("lvcmd validate");
        for record in lvcmd::records(b.bytes()) {
            lvcmd::apply(table, &record.unwrap());
        }
        b.clear();
        Ok(())
    }

    fn build_screen(s: &BudsState) -> (Batch, Table, Screen) {
        let mut batch = Batch::with_buf(Box::leak(Box::new([0; BUF])));
        load_fonts(&mut batch).unwrap();
        batch.clear();
        let mut table = Table::new();
        let scr = Screen::build(&mut batch, s, &mut |b| validate_and_apply(b, &mut table)).unwrap();
        (batch, table, scr)
    }

    #[test]
    fn ellipsize_cuts_on_char_boundary() {
        let mut buf = [0u8; 80];
        assert_eq!(ellipsize("short", 24, &mut buf), "short");
        let mut buf = [0u8; 80];
        assert_eq!(ellipsize("abcdefghij", 4, &mut buf), "abcd...");
        let mut buf = [0u8; 80];
        assert_eq!(ellipsize("ééééé", 2, &mut buf), "éé...");
    }

    #[test]
    fn fmt_time_caps_and_formats() {
        let mut t = [0u8; 8];
        let n = fmt_time(&mut t, 83);
        assert_eq!(&t[..n], b"1:23");
        let n = fmt_time(&mut t, u16::MAX);
        assert_eq!(&t[..n], b"99:59");
    }

    #[test]
    fn screen_build_and_update_pass_lvcmd_validator() {
        let mut s = BudsState::new();
        s.apply_msg(b"!state 1 5 95 90 70");
        let (mut batch, table, scr) = build_screen(&s);
        let table = core::cell::RefCell::new(table);

        assert_eq!(scr.action_for(scr.btn_prev.0, 0, &s), Some(Action::Prev));
        assert_eq!(scr.action_for(scr.btn_next.0, 0, &s), Some(Action::Next));
        assert_eq!(scr.action_for(scr.btn_play.0, 0, &s), Some(Action::PlayPause));
        assert_eq!(scr.action_for(scr.btn_vol_down.0, 0, &s), Some(Action::VolDown));
        assert_eq!(scr.action_for(scr.btn_vol_up.0, 0, &s), Some(Action::VolUp));
        assert_eq!(scr.action_for(scr.btn_find.0, 0, &s), Some(Action::FindToggle));
        assert_eq!(scr.action_for(scr.btn_transp.0, 0, &s), Some(Action::AncMode(AncMode::Transparency)));
        assert_eq!(scr.action_for(scr.btn_off.0, 0, &s), Some(Action::AncMode(AncMode::Off)));

        s.set_anc(AncMode::AncHigh);
        s.playing = true;
        s.media_active = true;
        s.pos_sec = 42;
        s.dur_sec = 180;
        s.volume = 8;
        s.max_volume = 15;
        s.ring_mask = 3;
        for page in 0..3 {
            scr.update_page(&mut batch, &s, &mut |b| validate_and_apply(b, &mut table.borrow_mut()), page).unwrap();
        }
        scr.update(&mut batch, &s, &mut |b| validate_and_apply(b, &mut table.borrow_mut())).unwrap();
        validate_and_apply(&mut batch, &mut table.borrow_mut()).unwrap();
    }

    #[test]
    fn anc_button_cycles_strength_then_restores() {
        let mut s = BudsState::new();
        s.set_anc(AncMode::AncAdaptive);
        let (_b, _t, scr) = build_screen(&s);
        let tap = |s: &BudsState| scr.action_for(scr.btn_anc.0, 0, s);
        assert_eq!(tap(&s), Some(Action::AncMode(AncMode::AncHigh)));
        s.set_anc(AncMode::AncHigh);
        assert_eq!(tap(&s), Some(Action::AncMode(AncMode::AncMid)));
        s.set_anc(AncMode::AncLow);
        assert_eq!(tap(&s), Some(Action::AncMode(AncMode::AncAdaptive)));
        s.set_anc(AncMode::Off); // last_anc stays AncLow
        assert_eq!(tap(&s), Some(Action::AncMode(AncMode::AncLow)));
    }

    #[test]
    fn seek_slider_action_maps_to_seconds() {
        let mut s = BudsState::new();
        s.dur_sec = 200;
        let (_b, _t, scr) = build_screen(&s);
        let act = scr.action_for(scr.seek_slider.0, 500, &s);
        assert_eq!(act, Some(Action::SeekChanged(100)));
    }

    #[test]
    fn page_sig_only_changes_for_visible_data() {
        let mut s = BudsState::new();
        let (m0, p0, b0) = (page_sig(&s, 0), page_sig(&s, 1), page_sig(&s, 2));
        s.pos_sec = 5; // playback tick
        assert_eq!(page_sig(&s, 0), m0);
        assert_eq!(page_sig(&s, 2), b0);
        assert_ne!(page_sig(&s, 1), p0);
        s.bat_left = 50;
        assert_ne!(page_sig(&s, 2), b0);
        s.playing = true;
        assert_ne!(page_sig(&s, 0), m0);
    }

    #[test]
    fn artwork_and_long_title_redraw_ok() {
        let mut s = BudsState::new();
        let (mut batch, table, scr) = build_screen(&s);
        let table = core::cell::RefCell::new(table);
        s.media_active = true;
        s.track_title[..TRACK_LONG.len()].copy_from_slice(TRACK_LONG);
        s.title_len = TRACK_LONG.len() as u8;
        s.art_gen = 3;
        s.art_ready = true;
        s.art_buf = [0xE0; proto::ART_BYTES];
        s.seek_lock = true;
        s.dur_sec = 0; // unknown duration must not divide by zero
        scr.update(&mut batch, &s, &mut |b| validate_and_apply(b, &mut table.borrow_mut())).unwrap();
        validate_and_apply(&mut batch, &mut table.borrow_mut()).unwrap();
    }

    const TRACK_LONG: &[u8] = b"A Very Long Track Title That Will Not Fit Here";
}
