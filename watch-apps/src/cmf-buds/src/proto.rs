//! Shared state, NAND persistence, widget summary formatting, and BLE protocol
//! for controlling CMF Buds 2 Plus (`B184`) via an Android / host PairFree bridge.
//!
//! ## Protocol frames (watch <-> phone)  -- WIRE FORMAT UNCHANGED (backward compatible)
//!
//! Phone -> Watch:
//! - `CB1=` 22-byte extended status (or legacy 12-byte):
//!   [0..4]="CB1=", [4]=seq,
//!   [5]=flags (bit0 connected, bit1 low_latency, bit2 spatial, bit3 in_ear,
//!              bits5:4 ring_mask, bit6 media_active, bit7 playing)
//!   [6]=anc [7]=eq [8]=bass [9]=bat_l [10]=bat_r [11]=bat_c
//!   [12]=volume [13]=max_volume [14..16]=pos_sec LE [16..18]=dur_sec LE [18..22]=art_gen LE
//! - `CB1T` [seq, title_len, ...title..., artist_len, ...artist...]
//! - `CB1P` [art_gen: u32le, chunk_idx: u8, total: u8, ...RGB332 data...]
//!
//! Watch -> Phone:
//! - `CB1?` hello / re-sync request
//! - `CB1A` [seq, anc_mode]   `CB1B` [seq, bass]   `CB1E` [seq, eq]
//! - `CB1L` [seq, 0|1] low latency   `CB1S` [seq, 0|1] spatial   `CB1I` [seq, 0|1] in-ear
//! - `CB1F` [seq, ring_mask] find-my-buds
//! - `CB1M` [seq, op] media key, op values are the `media_op` constants below
//! - `CB1V` [seq, vol]   `CB1K` [seq, pos_lo, pos_hi]   `CB1R` [seq, art_gen u32le]

pub const MSG_HELLO: &[u8; 4] = b"CB1?";
pub const SAVE_MAGIC: [u8; 3] = *b"CB1";
pub const SAVE_LEN: usize = 12;

/// Media key opcodes sent in CB1M frames.
/// Must match `BudsWatchProtocol` constants in the Android bridge.
/// NOTE: values kept exactly as before. (The old header comment listed a different
/// order; the constants below are what the code has always sent.)
pub mod media_op {
    pub const TOGGLE: u8 = 0;
    pub const PLAY: u8 = 1;
    pub const PAUSE: u8 = 2;
    pub const PREV: u8 = 3;
    pub const NEXT: u8 = 4;
    pub const VOL_DOWN: u8 = 5;
    pub const VOL_UP: u8 = 6;
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
#[repr(u8)]
pub enum AncMode {
    Off = 0,
    Transparency = 1,
    AncHigh = 2,
    AncMid = 3,
    AncLow = 4,
    AncAdaptive = 5,
}

impl AncMode {
    pub fn from_byte(b: u8) -> Self {
        match b {
            0 => Self::Off,
            1 => Self::Transparency,
            2 => Self::AncHigh,
            3 => Self::AncMid,
            4 => Self::AncLow,
            _ => Self::AncAdaptive,
        }
    }

    pub fn is_anc(self) -> bool {
        matches!(self, Self::AncHigh | Self::AncMid | Self::AncLow | Self::AncAdaptive)
    }

    pub fn short_label(self) -> &'static str {
        match self {
            Self::Off => "ANC Off",
            Self::Transparency => "Transp",
            Self::AncHigh => "ANC High",
            Self::AncMid => "ANC Mid",
            Self::AncLow => "ANC Low",
            Self::AncAdaptive => "ANC Adapt",
        }
    }

    pub fn widget_icon(self) -> u8 {
        match self {
            Self::Off => 2,
            Self::Transparency => 1,
            _ => 0,
        }
    }
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
#[repr(u8)]
pub enum EqPreset {
    Rock = 1,
    Electronic = 2,
    Pop = 3,
    Vocals = 4,
    Classical = 5,
    Custom = 6,
}

impl EqPreset {
    pub fn from_byte(b: u8) -> Self {
        match b {
            1 => Self::Rock,
            2 => Self::Electronic,
            3 => Self::Pop,
            4 => Self::Vocals,
            5 => Self::Classical,
            6 => Self::Custom,
            _ => Self::Pop,
        }
    }

    pub fn next(self) -> Self {
        match self {
            Self::Pop => Self::Rock,
            Self::Rock => Self::Electronic,
            Self::Electronic => Self::Vocals,
            Self::Vocals => Self::Classical,
            Self::Classical => Self::Custom,
            Self::Custom => Self::Pop,
        }
    }

    pub fn name(self) -> &'static str {
        match self {
            Self::Rock => "Rock",
            Self::Electronic => "Elec",
            Self::Pop => "Pop",
            Self::Vocals => "Vocals",
            Self::Classical => "Classic",
            Self::Custom => "Custom",
        }
    }
}

/// 48x48 RGB332 artwork: 2304 bytes.
pub const ART_W: usize = 48;
pub const ART_H: usize = 48;
pub const ART_BYTES: usize = ART_W * ART_H; // 2304

/// Maximum track title / artist stored (UTF-8 bytes).
pub const TRACK_MAX: usize = 56;

// NOTE: `Copy` was removed on purpose. The struct holds a 2.3 KB artwork buffer and an
// accidental copy on a small watch stack is expensive. Nothing in the app relied on it.
#[derive(Clone, Debug, PartialEq, Eq)]
pub struct BudsState {
    // Connectivity
    pub bridge_online: bool,
    pub buds_connected: bool,
    // Audio settings
    pub anc: AncMode,
    pub last_anc: AncMode,
    pub eq: EqPreset,
    pub bass: u8,
    pub low_latency: bool,
    pub spatial: bool,
    pub in_ear: bool,
    pub ring_mask: u8, // 0=off, 1=L, 2=R, 3=both
    // Battery (0..=100, 255=unknown)
    pub bat_left: u8,
    pub bat_right: u8,
    pub bat_case: u8,
    // Media playback state
    pub volume: u8,
    pub max_volume: u8,
    pub pos_sec: u16,
    pub dur_sec: u16,
    pub art_gen: u32, // artwork generation counter (0 = no art)
    pub playing: bool,
    pub media_active: bool,
    /// While the user is dragging the seek bar, incoming status frames must not
    /// overwrite the position (it made the slider jump back). Set/cleared by main.rs.
    pub seek_lock: bool,
    // Track info (from CB1T)
    pub track_title: [u8; TRACK_MAX],
    pub title_len: u8,
    pub track_artist: [u8; TRACK_MAX],
    pub artist_len: u8,
    // Artwork (from CB1P chunks)
    pub art_buf: [u8; ART_BYTES],
    pub art_ready: bool,
    pub art_chunks_received: u8,
    pub art_total_chunks: u8,
    /// Bitmask of received chunk indexes (duplicates can no longer complete the image early).
    pub art_mask: u64,
    /// Average artwork colour as RGB565, used to tint the art tile (valid when art_ready).
    pub art_tint: u16,
    // Error tracking
    pub media_available: bool,
    pub media_rc: i32,
    pub send_rc: i32,
}

impl Default for BudsState {
    fn default() -> Self {
        Self::new()
    }
}

/// Longest valid UTF-8 prefix (a title cut mid-character used to become "Unknown").
fn utf8_prefix(b: &[u8]) -> &str {
    match core::str::from_utf8(b) {
        Ok(s) => s,
        Err(e) => core::str::from_utf8(&b[..e.valid_up_to()]).unwrap_or(""),
    }
}

impl BudsState {
    pub const fn new() -> Self {
        Self {
            bridge_online: false,
            buds_connected: false,
            anc: AncMode::AncAdaptive,
            last_anc: AncMode::AncAdaptive,
            eq: EqPreset::Pop,
            bass: 2,
            low_latency: false,
            spatial: false,
            in_ear: true,
            ring_mask: 0,
            bat_left: 255,
            bat_right: 255,
            bat_case: 255,
            volume: 0,
            max_volume: 15,
            pos_sec: 0,
            dur_sec: 0,
            art_gen: 0,
            playing: false,
            media_active: false,
            seek_lock: false,
            track_title: [0u8; TRACK_MAX],
            title_len: 0,
            track_artist: [0u8; TRACK_MAX],
            artist_len: 0,
            art_buf: [0u8; ART_BYTES],
            art_ready: false,
            art_chunks_received: 0,
            art_total_chunks: 0,
            art_mask: 0,
            art_tint: 0,
            media_available: false,
            media_rc: 0,
            send_rc: 0,
        }
    }

    pub fn set_anc(&mut self, mode: AncMode) {
        self.anc = mode;
        if mode.is_anc() {
            self.last_anc = mode;
        }
    }

    pub fn track_title_str(&self) -> &str {
        utf8_prefix(&self.track_title[..(self.title_len as usize).min(TRACK_MAX)])
    }

    pub fn track_artist_str(&self) -> &str {
        utf8_prefix(&self.track_artist[..(self.artist_len as usize).min(TRACK_MAX)])
    }

    pub fn encode_save(&self) -> [u8; SAVE_LEN] {
        let flags = (self.low_latency as u8)
            | ((self.spatial as u8) << 1)
            | ((self.in_ear as u8) << 2);
        [
            SAVE_MAGIC[0],
            SAVE_MAGIC[1],
            SAVE_MAGIC[2],
            1,
            self.anc as u8,
            self.last_anc as u8,
            self.eq as u8,
            self.bass.min(5),
            flags,
            self.bat_left,
            self.bat_right,
            self.bat_case,
        ]
    }

    pub fn load_save(&mut self, data: &[u8]) {
        if data.len() < SAVE_LEN || data[..3] != SAVE_MAGIC || data[3] != 1 {
            return;
        }
        self.anc = AncMode::from_byte(data[4]);
        let la = AncMode::from_byte(data[5]);
        self.last_anc = if la.is_anc() { la } else { AncMode::AncAdaptive };
        self.eq = EqPreset::from_byte(data[6]);
        self.bass = data[7].min(5);
        self.low_latency = data[8] & 1 != 0;
        self.spatial = data[8] & 2 != 0;
        self.in_ear = data[8] & 4 != 0;
        self.bat_left = data[9];
        self.bat_right = data[10];
        self.bat_case = data[11];
    }

    /// Parse incoming BLE message from the PairFree/companion bridge.
    /// Supported: `CB1=` (22 or 12 bytes), `CB1T`, `CB1P`, and the `!state` text helper.
    pub fn apply_msg(&mut self, msg: &[u8]) -> bool {
        if msg.len() >= 4 && &msg[..3] == b"CB1" {
            match msg[3] {
                b'=' => {
                    if msg.len() >= 22 {
                        return self.apply_status_22(msg);
                    } else if msg.len() >= 12 {
                        return self.apply_status_12(msg);
                    }
                }
                b'T' => return self.apply_track(msg),
                b'P' => return self.apply_art_chunk(msg),
                _ => {}
            }
        }
        if let Ok(text) = core::str::from_utf8(msg) {
            if let Some(rest) = text.strip_prefix("!state ") {
                let mut parts = rest.split_ascii_whitespace();
                let conn = parts.next().and_then(parse_u8).unwrap_or(1);
                let anc = parts.next().and_then(parse_u8).unwrap_or(5);
                let bl = parts.next().and_then(parse_u8).unwrap_or(85);
                let br = parts.next().and_then(parse_u8).unwrap_or(80);
                let bc = parts.next().and_then(parse_u8).unwrap_or(60);
                self.bridge_online = true;
                self.buds_connected = conn != 0;
                self.set_anc(AncMode::from_byte(anc));
                self.bat_left = bl;
                self.bat_right = br;
                self.bat_case = bc;
                return true;
            }
        }
        false
    }

    /// Parse 22-byte `CB1=` extended status frame (layout in module docs).
    fn apply_status_22(&mut self, msg: &[u8]) -> bool {
        let flags = msg[5];
        self.bridge_online = true;
        self.buds_connected = (flags & 1) != 0;
        self.low_latency = (flags & 2) != 0;
        self.spatial = (flags & 4) != 0;
        self.in_ear = (flags & 8) != 0;
        self.ring_mask = (flags >> 4) & 3;
        self.media_active = (flags & 0x40) != 0;
        self.playing = (flags & 0x80) != 0;
        self.set_anc(AncMode::from_byte(msg[6]));
        self.eq = EqPreset::from_byte(msg[7]);
        self.bass = msg[8].min(5);
        self.bat_left = msg[9];
        self.bat_right = msg[10];
        self.bat_case = msg[11];
        self.volume = msg[12];
        self.max_volume = if msg[13] > 0 { msg[13] } else { 15 };
        if !self.seek_lock {
            self.pos_sec = u16::from_le_bytes([msg[14], msg[15]]);
        }
        self.dur_sec = u16::from_le_bytes([msg[16], msg[17]]);
        let new_gen = u32::from_le_bytes([msg[18], msg[19], msg[20], msg[21]]);
        if new_gen != self.art_gen {
            self.art_gen = new_gen;
            self.reset_art();
        }
        if !self.media_active && !self.playing && self.dur_sec == 0 && self.art_gen == 0 {
            // Player really went away (no flags, no duration, no artwork): forget the stale
            // title so UI shows "No media". A paused/idle session that still reports a
            // duration or artwork keeps its title.
            self.title_len = 0;
            self.artist_len = 0;
        }
        true
    }

    fn reset_art(&mut self) {
        self.art_ready = false;
        self.art_chunks_received = 0;
        self.art_total_chunks = 0;
        self.art_mask = 0;
        self.art_tint = 0;
    }

    /// Parse legacy 12-byte `CB1=` status frame (no media fields).
    fn apply_status_12(&mut self, msg: &[u8]) -> bool {
        let flags = msg[5];
        self.bridge_online = true;
        self.buds_connected = (flags & 1) != 0;
        self.low_latency = (flags & 2) != 0;
        self.spatial = (flags & 4) != 0;
        self.in_ear = (flags & 8) != 0;
        self.ring_mask = (flags >> 4) & 3;
        self.set_anc(AncMode::from_byte(msg[6]));
        self.eq = EqPreset::from_byte(msg[7]);
        self.bass = msg[8].min(5);
        self.bat_left = msg[9];
        self.bat_right = msg[10];
        self.bat_case = msg[11];
        true
    }

    /// Track frame. Two layouts exist on the wire and both are accepted:
    ///
    /// - Android bridge (PairFree): `CB1T [title_len] [artist_len] [title...] [artist...]`
    /// - Older/simulator:           `CB1T [seq] [title_len] [title...] [artist_len] [artist...]`
    ///
    /// The bridge layout is recognised by its exact length: 6 + title_len + artist_len.
    fn apply_track(&mut self, msg: &[u8]) -> bool {
        if msg.len() < 6 {
            return false;
        }
        // Bridge layout (no seq byte).
        let t_len = msg[4] as usize;
        let a_len = msg[5] as usize;
        if msg.len() == 6 + t_len + a_len && t_len <= TRACK_MAX && a_len <= TRACK_MAX {
            let t_end = 6 + t_len;
            self.track_title[..t_len].copy_from_slice(&msg[6..t_end]);
            self.title_len = t_len as u8;
            self.track_artist[..a_len].copy_from_slice(&msg[t_end..t_end + a_len]);
            self.artist_len = a_len as u8;
            return true;
        }

        // Seq layout.
        let title_len = (msg[5] as usize).min(TRACK_MAX);
        let title_start = 6;
        let title_end = title_start + title_len;
        if msg.len() < title_end {
            return false;
        }
        self.track_title[..title_len].copy_from_slice(&msg[title_start..title_end]);
        self.title_len = title_len as u8;

        // Artist is optional; clear the previous one if this frame has none.
        self.artist_len = 0;
        if msg.len() > title_end {
            let artist_len = (msg[title_end] as usize).min(TRACK_MAX);
            let artist_start = title_end + 1;
            let artist_end = artist_start + artist_len;
            if msg.len() >= artist_end {
                self.track_artist[..artist_len].copy_from_slice(&msg[artist_start..artist_end]);
                self.artist_len = artist_len as u8;
            }
        }
        true
    }

    /// `CB1P [art_gen u32le] [chunk_idx] [total] [RGB332 data...]`
    ///
    /// The phone's chunk size is not fixed in the protocol docs (docs said 118, the old
    /// code assumed ceil(2304/total) = 116). To work with either, every non-last chunk is
    /// placed at `idx * data.len()` and the last chunk is right-aligned to the end of the image.
    fn apply_art_chunk(&mut self, msg: &[u8]) -> bool {
        if msg.len() < 10 {
            return false;
        }
        let art_gen_recv = u32::from_le_bytes([msg[4], msg[5], msg[6], msg[7]]);
        let idx = msg[8] as usize;
        let total = msg[9] as usize;
        if art_gen_recv != self.art_gen || total == 0 || total > 64 || idx >= total {
            return false;
        }
        let data = &msg[10..];
        if data.is_empty() || data.len() > ART_BYTES {
            return false;
        }
        if self.art_total_chunks as usize != total {
            self.art_mask = 0;
            self.art_ready = false;
            self.art_total_chunks = total as u8;
        }
        let offset = if idx + 1 == total {
            ART_BYTES - data.len()
        } else {
            idx * data.len()
        };
        if offset + data.len() > ART_BYTES {
            return false;
        }
        self.art_buf[offset..offset + data.len()].copy_from_slice(data);
        self.art_mask |= 1u64 << idx;
        self.art_chunks_received = self.art_mask.count_ones() as u8;
        let full = if total == 64 { u64::MAX } else { (1u64 << total) - 1 };
        if self.art_mask == full && !self.art_ready {
            self.art_ready = true;
            self.art_tint = self.compute_art_tint();
        }
        true
    }

    /// Average colour of the RGB332 artwork converted to RGB565.
    fn compute_art_tint(&self) -> u16 {
        let (mut r, mut g, mut b, mut n) = (0u32, 0u32, 0u32, 0u32);
        let mut i = 0;
        while i < ART_BYTES {
            let v = self.art_buf[i];
            let r3 = ((v >> 5) & 7) as u32;
            let g3 = ((v >> 2) & 7) as u32;
            let b2 = (v & 3) as u32;
            r += (r3 << 2) | (r3 >> 1); // 5 bit
            g += (g3 << 3) | g3; // 6 bit
            b += (b2 << 3) | (b2 << 1) | (b2 >> 1); // 5 bit
            n += 1;
            i += 5;
        }
        if n == 0 {
            return 0;
        }
        let (r, g, b) = (r / n, g / n, b / n);
        // Keep the tile readable against the dark UI: lift very dark covers slightly.
        let r = r.max(3);
        let g = g.max(6);
        let b = b.max(3);
        ((r << 11) | (g << 5) | b) as u16
    }

    /// Average colour (RGB565) of one cell of a `grid` x `grid` mosaic of the artwork.
    /// Used by the watch UI to draw the cover as a dot-matrix picture.
    pub fn art_cell(&self, gx: usize, gy: usize, grid: usize) -> u16 {
        if grid == 0 || gx >= grid || gy >= grid {
            return 0;
        }
        let x0 = gx * ART_W / grid;
        let x1 = (((gx + 1) * ART_W) / grid).max(x0 + 1).min(ART_W);
        let y0 = gy * ART_H / grid;
        let y1 = (((gy + 1) * ART_H) / grid).max(y0 + 1).min(ART_H);
        let (mut r, mut g, mut b, mut n) = (0u32, 0u32, 0u32, 0u32);
        for y in y0..y1 {
            for x in x0..x1 {
                let v = self.art_buf[y * ART_W + x];
                let r3 = ((v >> 5) & 7) as u32;
                let g3 = ((v >> 2) & 7) as u32;
                let b2 = (v & 3) as u32;
                r += (r3 << 2) | (r3 >> 1);
                g += (g3 << 3) | g3;
                b += (b2 << 3) | (b2 << 1) | (b2 >> 1);
                n += 1;
            }
        }
        if n == 0 {
            return 0;
        }
        (((r / n) << 11) | ((g / n) << 5) | (b / n)) as u16
    }

    pub fn fmt_battery_line<'a>(&self, buf: &'a mut [u8; 32]) -> &'a str {
        let mut n = 0usize;
        n = push_bytes(buf, n, b"L:");
        n = push_bat(buf, n, self.bat_left);
        n = push_bytes(buf, n, b"  R:");
        n = push_bat(buf, n, self.bat_right);
        n = push_bytes(buf, n, b"  C:");
        n = push_bat(buf, n, self.bat_case);
        core::str::from_utf8(&buf[..n]).unwrap_or("")
    }

    pub fn fmt_widget_value<'a>(&self, buf: &'a mut [u8; 40]) -> &'a str {
        let mut n = 0usize;
        n = push_bytes(buf, n, self.anc.short_label().as_bytes());
        n = push_bytes(buf, n, b"\n");
        if self.buds_connected && (self.bat_left <= 100 || self.bat_right <= 100) {
            n = push_bytes(buf, n, b"L:");
            n = push_bat(buf, n, self.bat_left);
            n = push_bytes(buf, n, b" R:");
            n = push_bat(buf, n, self.bat_right);
            if self.bat_case <= 100 {
                n = push_bytes(buf, n, b" C:");
                n = push_bat(buf, n, self.bat_case);
            }
        } else if self.bridge_online {
            n = push_bytes(buf, n, b"Buds disconnected");
        } else {
            n = push_bytes(buf, n, b"Tap to open controls");
        }
        core::str::from_utf8(&buf[..n]).unwrap_or("")
    }

    /// Compact signature for widget deduplication.
    pub fn widget_sig(&self) -> u32 {
        ((self.bridge_online as u32) << 31)
            | ((self.buds_connected as u32) << 30)
            | ((self.anc as u32) << 24)
            | ((self.bat_left as u32) << 16)
            | ((self.bat_right as u32) << 8)
            | (self.bat_case as u32)
    }
}

/// Build a 6-byte command frame: `CB1<kind><seq><arg>`.
pub fn cmd_frame(kind: u8, seq: u8, arg: u8) -> [u8; 6] {
    [b'C', b'B', b'1', kind, seq, arg]
}

/// `CB1M<seq><op>`
pub fn cmd_media(seq: u8, op: u8) -> [u8; 6] {
    [b'C', b'B', b'1', b'M', seq, op]
}

/// `CB1V<seq><vol>`
pub fn cmd_set_volume(seq: u8, vol: u8) -> [u8; 6] {
    [b'C', b'B', b'1', b'V', seq, vol]
}

/// `CB1K<seq><pos_lo><pos_hi>`
pub fn cmd_seek(seq: u8, pos_sec: u16) -> [u8; 7] {
    let [lo, hi] = pos_sec.to_le_bytes();
    [b'C', b'B', b'1', b'K', seq, lo, hi]
}

/// `CB1R<seq><gen: u32le>`
pub fn cmd_art_request(seq: u8, art_gen: u32) -> [u8; 9] {
    let [a, b, c, d] = art_gen.to_le_bytes();
    [b'C', b'B', b'1', b'R', seq, a, b, c, d]
}

fn parse_u8(s: &str) -> Option<u8> {
    if s.is_empty() {
        return None;
    }
    let mut v = 0u16;
    for b in s.bytes() {
        if !b.is_ascii_digit() {
            return None;
        }
        v = v * 10 + (b - b'0') as u16;
        if v > 255 {
            return None;
        }
    }
    Some(v as u8)
}

fn push_bytes(buf: &mut [u8], pos: usize, src: &[u8]) -> usize {
    let take = src.len().min(buf.len().saturating_sub(pos));
    buf[pos..pos + take].copy_from_slice(&src[..take]);
    pos + take
}

pub fn push_pct(buf: &mut [u8], pos: usize, val: u8) -> usize {
    let v = val.min(100);
    let mut tmp = [0u8; 4];
    let n = if v >= 100 {
        tmp[..3].copy_from_slice(b"100");
        3
    } else if v >= 10 {
        tmp[0] = b'0' + v / 10;
        tmp[1] = b'0' + v % 10;
        2
    } else {
        tmp[0] = b'0' + v;
        1
    };
    tmp[n] = b'%';
    push_bytes(buf, pos, &tmp[..n + 1])
}

pub fn push_pct_opt(buf: &mut [u8], val: u8) -> usize {
    push_bat(buf, 0, val)
}

fn push_bat(buf: &mut [u8], pos: usize, val: u8) -> usize {
    if val <= 100 {
        push_pct(buf, pos, val)
    } else {
        push_bytes(buf, pos, b"--")
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn binary_status_12_roundtrip_and_persistence() {
        let mut s = BudsState::new();
        assert!(!s.bridge_online);
        let pkt = [
            b'C', b'B', b'1', b'=', 7, 27, AncMode::AncHigh as u8, EqPreset::Electronic as u8, 4,
            90, 85, 65,
        ];
        assert!(s.apply_msg(&pkt));
        assert!(s.bridge_online);
        assert!(s.buds_connected);
        assert_eq!(s.anc, AncMode::AncHigh);
        assert_eq!(s.eq, EqPreset::Electronic);
        assert_eq!(s.bass, 4);
        assert!(s.low_latency);
        assert!(!s.spatial);
        assert!(s.in_ear);
        assert_eq!(s.ring_mask, 1);
        assert_eq!((s.bat_left, s.bat_right, s.bat_case), (90, 85, 65));

        let saved = s.encode_save();
        let mut s2 = BudsState::new();
        s2.load_save(&saved);
        assert_eq!(s2.anc, AncMode::AncHigh);
        assert_eq!(s2.eq, EqPreset::Electronic);
        assert_eq!(s2.bass, 4);
        assert!(s2.low_latency);
        assert!(!s2.spatial);
        assert!(s2.in_ear);
    }

    fn status22(flags: u8, pos: u16) -> [u8; 22] {
        let mut pkt = [0u8; 22];
        pkt[0..4].copy_from_slice(b"CB1=");
        pkt[4] = 1;
        pkt[5] = flags;
        pkt[6] = AncMode::AncMid as u8;
        pkt[7] = EqPreset::Rock as u8;
        pkt[8] = 3;
        pkt[9] = 80;
        pkt[10] = 75;
        pkt[11] = 50;
        pkt[12] = 8;
        pkt[13] = 15;
        pkt[14..16].copy_from_slice(&pos.to_le_bytes());
        pkt[16..18].copy_from_slice(&210u16.to_le_bytes());
        pkt[18..22].copy_from_slice(&42u32.to_le_bytes());
        pkt
    }

    #[test]
    fn binary_status_22_parses_media_fields() {
        let mut s = BudsState::new();
        assert!(s.apply_msg(&status22(0xC1, 90)));
        assert!(s.bridge_online && s.buds_connected && s.media_active && s.playing);
        assert_eq!(s.anc, AncMode::AncMid);
        assert_eq!(s.volume, 8);
        assert_eq!(s.max_volume, 15);
        assert_eq!(s.pos_sec, 90);
        assert_eq!(s.dur_sec, 210);
        assert_eq!(s.art_gen, 42);
        assert!(!s.art_ready);
    }

    #[test]
    fn seek_lock_keeps_user_position() {
        let mut s = BudsState::new();
        s.apply_msg(&status22(0xC1, 90));
        s.seek_lock = true;
        s.pos_sec = 120;
        s.apply_msg(&status22(0xC1, 91));
        assert_eq!(s.pos_sec, 120);
        s.seek_lock = false;
        s.apply_msg(&status22(0xC1, 91));
        assert_eq!(s.pos_sec, 91);
    }

    #[test]
    fn track_frame_parses_title_and_artist() {
        let mut s = BudsState::new();
        let title = b"Never Gonna Give You Up";
        let artist = b"Rick Astley";
        let mut pkt = vec![b'C', b'B', b'1', b'T', 1u8, title.len() as u8];
        pkt.extend_from_slice(title);
        pkt.push(artist.len() as u8);
        pkt.extend_from_slice(artist);
        assert!(s.apply_msg(&pkt));
        assert_eq!(s.track_title_str(), "Never Gonna Give You Up");
        assert_eq!(s.track_artist_str(), "Rick Astley");
    }

    #[test]
    fn bridge_track_frame_without_seq_parses() {
        // Exactly what the Android bridge sends: CB1T [title_len] [artist_len] title artist
        let (title, artist) = (b"Dooriyan", b"Pritam");
        let mut pkt = vec![b'C', b'B', b'1', b'T', title.len() as u8, artist.len() as u8];
        pkt.extend_from_slice(title);
        pkt.extend_from_slice(artist);
        let mut s = BudsState::new();
        assert!(s.apply_msg(&pkt));
        assert_eq!(s.track_title_str(), "Dooriyan");
        assert_eq!(s.track_artist_str(), "Pritam");
    }

    #[test]
    fn title_cut_mid_utf8_is_trimmed_not_unknown() {
        let mut s = BudsState::new();
        // "é" is 2 bytes; cut after the first byte
        s.track_title[..3].copy_from_slice(&[b'a', 0xC3, 0xA9]);
        s.title_len = 2;
        assert_eq!(s.track_title_str(), "a");
    }

    fn art_pkt(art_gen: u32, idx: u8, total: u8, fill: u8, len: usize) -> Vec<u8> {
        let mut p = vec![b'C', b'B', b'1', b'P'];
        p.extend_from_slice(&art_gen.to_le_bytes());
        p.push(idx);
        p.push(total);
        p.extend(core::iter::repeat(fill).take(len));
        p
    }

    #[test]
    fn artwork_chunks_accumulate() {
        let mut s = BudsState::new();
        s.art_gen = 7;
        let half = ART_BYTES / 2;
        assert!(s.apply_msg(&art_pkt(7, 0, 2, 0xAA, half)));
        assert!(!s.art_ready);
        assert!(s.apply_msg(&art_pkt(7, 1, 2, 0xBB, half)));
        assert!(s.art_ready);
        assert_eq!(s.art_buf[0], 0xAA);
        assert_eq!(s.art_buf[half], 0xBB);
    }

    #[test]
    fn artwork_duplicate_chunk_does_not_complete_early() {
        let mut s = BudsState::new();
        s.art_gen = 7;
        let half = ART_BYTES / 2;
        s.apply_msg(&art_pkt(7, 0, 2, 0xAA, half));
        s.apply_msg(&art_pkt(7, 0, 2, 0xAA, half));
        assert!(!s.art_ready);
    }

    #[test]
    fn artwork_118_byte_chunks_assemble_correctly() {
        let mut s = BudsState::new();
        s.art_gen = 9;
        let total = ART_BYTES.div_ceil(118) as u8; // 20
        for i in 0..total {
            let len = if i + 1 == total { ART_BYTES - 118 * (total as usize - 1) } else { 118 };
            assert!(s.apply_msg(&art_pkt(9, i, total, i + 1, len)));
        }
        assert!(s.art_ready);
        assert_eq!(s.art_buf[0], 1);
        assert_eq!(s.art_buf[118], 2);
        assert_eq!(s.art_buf[ART_BYTES - 1], total);
    }

    #[test]
    fn art_cell_averages_blocks() {
        let mut s = BudsState::new();
        // left half pure red (RGB332 0xE0), right half pure blue (0x03)
        for y in 0..ART_H {
            for x in 0..ART_W {
                s.art_buf[y * ART_W + x] = if x < ART_W / 2 { 0xE0 } else { 0x03 };
            }
        }
        let red = s.art_cell(0, 0, 4);
        let blue = s.art_cell(3, 3, 4);
        assert_eq!(red >> 11, 31); // full red, no blue
        assert_eq!(red & 0x1F, 0);
        assert_eq!(blue & 0x1F, 31);
        assert_eq!(blue >> 11, 0);
        assert_eq!(s.art_cell(9, 0, 4), 0); // out of range is safe
    }

    #[test]
    fn simulator_text_and_widget_format() {
        let mut s = BudsState::new();
        assert!(s.apply_msg(b"!state 1 1 88 92 100"));
        assert_eq!(s.anc, AncMode::Transparency);
        let mut line = [0u8; 32];
        assert_eq!(s.fmt_battery_line(&mut line), "L:88%  R:92%  C:100%");
        let mut wbuf = [0u8; 40];
        assert_eq!(s.fmt_widget_value(&mut wbuf), "Transp\nL:88% R:92% C:100%");
    }

    #[test]
    fn cmd_frames_encode_correctly() {
        assert_eq!(cmd_media(3, media_op::NEXT), [b'C', b'B', b'1', b'M', 3, 4]);
        assert_eq!(cmd_set_volume(5, 10), [b'C', b'B', b'1', b'V', 5, 10]);
        let seek = cmd_seek(1, 90);
        assert_eq!(&seek[..4], b"CB1K");
        assert_eq!(seek[5], 90);
        assert_eq!(seek[6], 0);
        let art = cmd_art_request(2, 42);
        assert_eq!(&art[..4], b"CB1R");
        assert_eq!(u32::from_le_bytes([art[5], art[6], art[7], art[8]]), 42);
    }
}
