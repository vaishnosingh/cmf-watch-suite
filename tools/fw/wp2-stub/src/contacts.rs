//! Caller-ID and contact name resolution fixes for stock 1.0.0.73.
//!
//! Ensures saved phonebook contacts (local Synced Contacts or Bluetooth PBAP)
//! always take priority over carrier-sent CNAP / SIM-registered names (`flag == 0`).

use core::mem::transmute;
use wp2_core::layout::{stub_ram, StubRam};
use wp2_core::stock::{LV_OBJ_ADD_FLAG, LV_OBJ_CLEAR_FLAG, LV_TIMER_CREATE, LV_TIMER_DEL, OS_SLEEP, SYS_CLOCK_TICK_GET};

const CALLER_NAME_BUF: *mut u8 = 0x3804_B314 as *mut u8;
const CALLER_NAME_MAX: usize = 32; // 33-byte buffer (32 chars + NUL)
const CALLER_NAME_FLAG: *mut u8 = 0x3804_B335 as *mut u8;
const PBAP_APP_ID: *mut u8 = 0x3804_B336 as *mut u8;
const PBAP_CONN_FLAG: *mut u8 = 0x3804_B337 as *mut u8;
const PBAP_SEARCHING: *mut u8 = 0x3804_B338 as *mut u8;
const HFP_NUM_BUF: *const u8 = 0x3800_CB3C as *const u8;
const BTCALL_CTX_PTR: *const *mut u8 = 0x3801_99C4 as *const *mut u8;

const CONTACTS_BASE: *const u8 = 0x3800_77F8 as *const u8;
const CONTACTS_COUNT_OFF: usize = 0x130;
const CONTACTS_NAME_OFF: usize = 0x134;
const CONTACTS_NUM_OFF: usize = 0x154;
const CONTACTS_STRIDE: usize = 0x39;
const CONTACTS_MAX: usize = 100;

const FLAG_NONE: u8 = 0;
const FLAG_PBAP_OR_ANCS: u8 = 1;
const FLAG_SYNCED_CONTACT: u8 = 2;
const FLAG_CNAP_FALLBACK: u8 = 3;

const MLANG_CONVERT: u32 = 0x100C_B56D;
const BT_GET_ADDR: u32 = 0x1015_C06D;
const PBAP_CONNECT: u32 = 0x1015_E739;
const PBAP_CB_TABLE: u32 = 0x101F_4AC8;
const PBAP_SEARCH: u32 = 0x101D_0D31;
const PBAP_ABORT: u32 = 0x101D_0D83;
const PBAP_DISCONNECT: u32 = 0x101D_0CB5;
const CLEAR_CALLER_NAME_STOCK: u32 = 0x100E_4F75;
const BTCALL_S1_SET_TEXT_STOCK: u32 = 0x1009_5CD1;
const BTCALL_S1_INIT_STOCK: u32 = 0x1009_5D29;
const BTCALL_S2_SET_TEXT_STOCK: u32 = 0x1009_7021;
const BTCALL_STATE_BYTE: *mut u8 = 0x3804_8570 as *mut u8;
const BTCALL_MSGBOX_SYNC: u32 = 0x1009_69C9;
const BTCALL_ACCEPT_STOCK: u32 = 0x1005_5B01;
const BTCALL_ACCEPT_POST_STOCK: u32 = 0x1009_6BA9;
const BTCALL_DECLINE_STOCK: u32 = 0x1005_5B51;
const WAKE_UNLOCK_STOCK: u32 = 0x100C_1859;
const UX2SYS_SET: u32 = 0x100E_08B9;
const LV_FLAG_HIDDEN: u32 = 1 << 0;
const WA_EVENT_SLOT: u8 = 0xFD;
const WA_ACTION_ACCEPT: u8 = 1;
const WA_ACTION_DECLINE: u8 = 2;
const MOTOR_PROP: u32 = 0x26;
const MOTOR_RING: u32 = 3;
const MOTOR_STOP: u32 = 0xFFF;

#[inline(always)]
unsafe fn call0<R>(addr: u32) -> R {
    let f: extern "C" fn() -> R = unsafe { transmute(addr as usize) };
    f()
}

#[inline(always)]
unsafe fn call1<A, R>(addr: u32, a: A) -> R {
    let f: extern "C" fn(A) -> R = unsafe { transmute(addr as usize) };
    f(a)
}

#[inline(always)]
unsafe fn call2<A, B, R>(addr: u32, a: A, b: B) -> R {
    let f: extern "C" fn(A, B) -> R = unsafe { transmute(addr as usize) };
    f(a, b)
}

#[inline(always)]
unsafe fn call3<A, B, C, R>(addr: u32, a: A, b: B, c: C) -> R {
    let f: extern "C" fn(A, B, C) -> R = unsafe { transmute(addr as usize) };
    f(a, b, c)
}

#[inline(never)]
unsafe fn call5<A, B, C, D, E, R>(addr: u32, a: A, b: B, c: C, d: D, e: E) -> R {
    let f: extern "C" fn(A, B, C, D, E) -> R = unsafe { transmute(addr as usize) };
    f(a, b, c, d, e)
}

#[inline(never)]
unsafe fn cstr_slice<'a>(ptr: *const u8, max: usize) -> &'a [u8] {
    if ptr.is_null() {
        return &[];
    }
    let mut n = 0usize;
    while n < max && unsafe { *ptr.add(n) } != 0 {
        n += 1;
    }
    unsafe { core::slice::from_raw_parts(ptr, n) }
}

fn normalize_phone(src: &[u8], dst: &mut [u8]) -> usize {
    let mut len = 0usize;
    for &b in src {
        if (b.is_ascii_digit() || b == b'*' || b == b'#') && len < dst.len() {
            dst[len] = b;
            len += 1;
        }
    }
    len
}

#[inline(never)]
fn eq_ignore_ascii_prefix(s: &[u8], prefix: &[u8]) -> bool {
    if s.len() < prefix.len() {
        return false;
    }
    for (i, &p) in prefix.iter().enumerate() {
        if s[i].to_ascii_lowercase() != p {
            return false;
        }
    }
    true
}

pub fn is_phone_like(s: &[u8]) -> bool {
    if s.is_empty() {
        return true;
    }
    let mut digits = 0usize;
    let mut phone_only = true;
    for &b in s {
        if b.is_ascii_digit() {
            digits += 1;
        } else if !matches!(b, b'+' | b'-' | b'(' | b')' | b' ' | b'.' | b'*' | b'#') {
            phone_only = false;
            break;
        }
    }
    if phone_only && digits >= 3 {
        return true;
    }
    eq_ignore_ascii_prefix(s, b"unknown") || eq_ignore_ascii_prefix(s, b"private")
}

fn format_name_into(raw: &[u8], out: &mut [u8]) -> usize {
    let max = out.len().saturating_sub(1).min(CALLER_NAME_MAX);
    let mut len = 0usize;
    let mut prev_space = true;
    for &b in raw {
        let ch = if b == b';' { b' ' } else { b };
        if ch <= b' ' {
            if !prev_space && len < max {
                out[len] = b' ';
                len += 1;
                prev_space = true;
            }
        } else {
            if len >= max {
                break;
            }
            out[len] = ch;
            len += 1;
            prev_space = false;
        }
    }
    while len > 0 && out[len - 1] == b' ' {
        len -= 1;
    }
    while len > 0 && (out[len - 1] & 0xC0) == 0x80 {
        let mut s = len - 1;
        while s > 0 && (out[s] & 0xC0) == 0x80 {
            s -= 1;
        }
        let need = if out[s] < 0xE0 { 2 } else if out[s] < 0xF0 { 3 } else { 4 };
        if len - s < need { len = s; } else { break; }
    }
    out[len] = 0;
    len
}

#[inline(never)]
unsafe fn write_caller_name_buf(raw: &[u8]) {
    let mut tmp = [0u8; CALLER_NAME_MAX + 1];
    let len = format_name_into(raw, &mut tmp);
    unsafe {
        core::ptr::write_bytes(CALLER_NAME_BUF, 0, CALLER_NAME_MAX + 1);
        core::ptr::copy_nonoverlapping(tmp.as_ptr(), CALLER_NAME_BUF, len);
    }
}

unsafe fn sync_call_number() -> &'static [u8] {
    let ram = stub_ram();
    let num = unsafe { cstr_slice(HFP_NUM_BUF, 25) };
    let changed = num != &ram.call_last_num[..num.len().min(ram.call_last_num.len())]
        || (num.len() < ram.call_last_num.len() && ram.call_last_num[num.len()] != 0);
    if changed {
        let had_prev_num = ram.call_last_num[0] != 0;
        ram.call_last_num.fill(0);
        let n = num.len().min(ram.call_last_num.len() - 1);
        ram.call_last_num[..n].copy_from_slice(&num[..n]);
        if had_prev_num && !num.is_empty() {
            // New call from a different number: clear stale fallback & resolved buffer.
            ram.cnap_fallback.fill(0);
            unsafe {
                core::ptr::write_bytes(CALLER_NAME_BUF, 0, CALLER_NAME_MAX + 1);
                *CALLER_NAME_FLAG = FLAG_NONE;
            }
        }
        ram.pbap_stage = 0;
        ram.pbap_conn_tried = 0;
        ram.pbap_wait_ticks = 0;
        ram.call_s1_named = 0;
        ram.call_s2_named = 0;
        if ram.wa_call_active != 0 && !num.is_empty() {
            wp2_clear_wa_call();
        }
        unsafe { *PBAP_SEARCHING = 0 };
    }
    num
}

/// Hook for `ux2sys[0x49].set` (`0x101F45E0` slot -> stock `0x100E4F75`).
pub extern "C" fn wp2_clear_caller_name(val: u32) -> i32 {
    let rc = unsafe { call1::<u32, i32>(CLEAR_CALLER_NAME_STOCK, val) };
    let ram = stub_ram();
    ram.call_last_num.fill(0);
    ram.cnap_fallback.fill(0);
    ram.pbap_stage = 0;
    ram.pbap_conn_tried = 0;
    ram.pbap_wait_ticks = 0;
    ram.call_s1_named = 0;
    ram.call_s2_named = 0;
    if ram.push_caller_active != 0 && ram.wa_call_active == 0 && now_ms().wrapping_sub(ram.push_caller_at_ms) > 2_000 {
        wp2_clear_pushed_caller();
    }
    rc
}

#[inline(never)]
fn now_ms() -> u32 {
    let tick: extern "C" fn() -> u64 = unsafe { transmute(SYS_CLOCK_TICK_GET as usize) };
    tick() as u32
}

#[inline(never)]
pub fn wp2_clear_pushed_caller() {
    clear_wa_state(true);
    let ram = stub_ram();
    ram.push_caller_active = 0;
    ram.push_caller_num.fill(0);
    ram.push_caller_name.fill(0);
    ram.call_s1_named = 0;
    ram.call_s2_named = 0;
}

#[inline(never)]
fn set_motor(pattern: u32) {
    let val = pattern;
    unsafe {
        let f: extern "C" fn(u32, *const u32, u32) -> i32 = transmute(UX2SYS_SET as usize);
        let _ = f(MOTOR_PROP, &val as *const u32, 4);
    }
}

#[inline(never)]
fn clear_wa_state(sync_msgbox: bool) {
    let ram = stub_ram();
    if ram.wa_call_active == 0 {
        return;
    }
    ram.wa_call_active = 0;
    ram.wa_call_ticks = 0;
    ram.push_caller_active = 0;
    set_motor(MOTOR_STOP);
    unsafe {
        if *BTCALL_STATE_BYTE == 1 {
            *BTCALL_STATE_BYTE = 0;
            if sync_msgbox {
                call0::<()>(BTCALL_MSGBOX_SYNC);
            }
        }
    }
}

/// Starts or updates an incoming WhatsApp call screen using stock `btcall_s1` (`0xF6`).
/// Zero idle overhead: only runs while `wa_call_active != 0`, auto-timeouts after 45s.
#[inline(never)]
pub fn wp2_push_wa_call(name: &[u8]) {
    let ram = stub_ram();
    if ram.wa_call_active == 0 && unsafe { *BTCALL_STATE_BYTE } != 0 {
        return; // real cellular/HFP call active on watch
    }
    let slice = trim_leading_ctrl(name);
    ram.push_caller_name.fill(0);
    ram.push_caller_name[..4].copy_from_slice(b"WA: ");
    if format_name_into(slice, &mut ram.push_caller_name[4..]) == 0 {
        ram.push_caller_name[4..12].copy_from_slice(b"WhatsApp");
    }
    ram.push_caller_num.fill(0);
    ram.push_caller_at_ms = now_ms();
    ram.push_caller_active = 1;
    ram.wa_call_ticks = 0;
    ram.call_s1_named = 0;

    let name_slice = unsafe { cstr_slice(ram.push_caller_name.as_ptr(), CALLER_NAME_MAX) };
    unsafe {
        *CALLER_NAME_FLAG = FLAG_PBAP_OR_ANCS;
        write_caller_name_buf(name_slice);
    }
    if ram.wa_call_active == 0 {
        ram.wa_call_active = 1;
        unsafe {
            *BTCALL_STATE_BYTE = 1;
            call0::<()>(BTCALL_MSGBOX_SYNC);
        }
        set_motor(MOTOR_RING);
    }
}

pub fn wp2_clear_wa_call() {
    if stub_ram().wa_call_active != 0 {
        wp2_clear_pushed_caller();
    }
}

#[inline(never)]
unsafe fn pushed_matches_hfp(ram: &mut StubRam) -> bool {
    if ram.push_caller_active == 0 {
        return false;
    }
    if ram.wa_call_active == 0 && now_ms().wrapping_sub(ram.push_caller_at_ms) > 60_000 {
        wp2_clear_pushed_caller();
        return false;
    }
    let hfp = unsafe { cstr_slice(HFP_NUM_BUF, 25) };
    if !hfp.is_empty()
        && ram.push_caller_num[0] != 0
        && wp2_compare_phone_numbers(HFP_NUM_BUF, ram.push_caller_num.as_ptr()) == 0
    {
        return false;
    }
    !unsafe { cstr_slice(ram.push_caller_name.as_ptr(), CALLER_NAME_MAX) }.is_empty()
}

#[inline(never)]
fn trim_leading_ctrl(mut slice: &[u8]) -> &[u8] {
    while let Some((&b, rest)) = slice.split_first() {
        if b <= b' ' { slice = rest; } else { break; }
    }
    slice
}

pub fn wp2_push_caller_name(num: &[u8], name: &[u8]) {
    let slice = trim_leading_ctrl(name);
    if slice.is_empty() || is_phone_like(slice) {
        return;
    }
    let ram = stub_ram();
    ram.push_caller_name.fill(0);
    let nlen = format_name_into(slice, &mut ram.push_caller_name);
    if nlen == 0 {
        return;
    }
    ram.push_caller_num.fill(0);
    let num_copy = num.len().min(ram.push_caller_num.len() - 1);
    ram.push_caller_num[..num_copy].copy_from_slice(&num[..num_copy]);
    ram.push_caller_at_ms = now_ms();
    ram.push_caller_active = 1;

    unsafe {
        if pushed_matches_hfp(ram) {
            *CALLER_NAME_FLAG = FLAG_PBAP_OR_ANCS;
            write_caller_name_buf(&ram.push_caller_name[..nlen]);
            ram.call_s1_named = 0;
            ram.call_s2_named = 0;
        }
    }
}

unsafe fn try_promote_pushed_caller(out_ptr: *mut *const u8) -> bool {
    let ram = stub_ram();
    if !unsafe { pushed_matches_hfp(ram) } {
        return false;
    }
    let name = unsafe { cstr_slice(ram.push_caller_name.as_ptr(), CALLER_NAME_MAX) };
    unsafe {
        *CALLER_NAME_FLAG = FLAG_PBAP_OR_ANCS;
        write_caller_name_buf(name);
    }
    let _ = unsafe { finalize_name_output(out_ptr) };
    true
}

/// Hook for `set_caller_name` (`0x100E4D70`).
/// `flag == 0` = HFP CNAP / BLE call remind (untrusted fallback only until phonebook lookup completes).
/// `flag >= 1` = PBAP / ANCS / synced contacts (authoritative saved contact).
pub extern "C" fn wp2_set_caller_name(name: *const u8, len: u8, flag: u32) {
    if name.is_null() || len == 0 {
        return;
    }
    let slice = trim_leading_ctrl(unsafe { cstr_slice(name, usize::from(len)) });
    if slice.is_empty() || is_phone_like(slice) {
        return;
    }
    let _ = unsafe { sync_call_number() };
    let ram = stub_ram();
    let f = flag as u8;
    if f == FLAG_NONE {
        ram.cnap_fallback.fill(0);
        let _ = format_name_into(slice, &mut ram.cnap_fallback);
        return;
    }
    if unsafe { pushed_matches_hfp(ram) } {
        return;
    }
    unsafe {
        let cur_flag = *CALLER_NAME_FLAG;
        let cur = cstr_slice(CALLER_NAME_BUF, CALLER_NAME_MAX);
        if (cur_flag == FLAG_PBAP_OR_ANCS || cur_flag == FLAG_SYNCED_CONTACT)
            && !cur.is_empty()
            && f == FLAG_CNAP_FALLBACK
        {
            return;
        }
        *CALLER_NAME_FLAG = f;
        write_caller_name_buf(slice);
    }
}

/// Hook for `call_compare_phone_numbers` (`0x100C3AAC`).
pub extern "C" fn wp2_compare_phone_numbers(a: *const u8, b: *const u8) -> i32 {
    let mut na = [0u8; 32];
    let mut nb = [0u8; 32];
    let la = normalize_phone(unsafe { cstr_slice(a, 32) }, &mut na);
    let lb = normalize_phone(unsafe { cstr_slice(b, 32) }, &mut nb);
    if la == 0 || lb == 0 {
        return 0;
    }
    if la == lb && na[..la] == nb[..lb] {
        return 1;
    }
    let min_len = la.min(lb);
    if min_len < 7 {
        return 0;
    }
    let cmp_len = if min_len >= 10 { 10 } else { min_len };
    i32::from(na[la - cmp_len..la] == nb[lb - cmp_len..lb])
}

unsafe fn lookup_synced_contacts(num: *const u8) -> bool {
    let count = unsafe { (*(CONTACTS_BASE.add(CONTACTS_COUNT_OFF) as *const u32) as usize).min(CONTACTS_MAX) };
    for i in 0..count {
        let off = i * CONTACTS_STRIDE;
        if wp2_compare_phone_numbers(unsafe { CONTACTS_BASE.add(CONTACTS_NUM_OFF + off) }, num) != 0 {
            let name = unsafe { cstr_slice(CONTACTS_BASE.add(CONTACTS_NAME_OFF + off), CALLER_NAME_MAX) };
            if !name.is_empty() && !is_phone_like(name) {
                unsafe {
                    *CALLER_NAME_FLAG = FLAG_SYNCED_CONTACT;
                    write_caller_name_buf(name);
                }
                return true;
            }
        }
    }
    false
}

unsafe fn start_pbap_query(app_id: u8, target_stage: u8) -> bool {
    let ram = stub_ram();
    if app_id == 0 {
        return false;
    }
    let raw = unsafe { cstr_slice(HFP_NUM_BUF, 25) };
    if raw.is_empty() {
        return false;
    }
    let mut digits = [0u8; 25];
    let dlen = normalize_phone(raw, &mut digits);
    let s1 = if raw.len() <= 20 { raw } else { &digits[dlen.saturating_sub(20)..dlen] };

    for stage in target_stage..=4 {
        let q: &[u8] = match stage {
            1 => s1,
            2 if dlen >= 10 && &digits[dlen - 10..dlen] != s1 => &digits[dlen - 10..dlen],
            3 if dlen >= 7 && &digits[dlen - 7..dlen] != s1 => &digits[dlen - 7..dlen],
            // Stage 4: last 5 digits — Android PBAP LIKE may fail on space-formatted numbers
            // like "+91 98765 43210" vs stored "9876543210"; 5 digits are specific enough.
            4 if dlen >= 7 && &digits[dlen - 5..dlen] != s1 && &digits[dlen - 5..dlen] != &digits[dlen.saturating_sub(7)..dlen.saturating_sub(2)] => &digits[dlen - 5..dlen],
            _ => continue,
        };
        if q.is_empty() {
            continue;
        }
        ram.pbap_stage = stage;
        unsafe {
            *PBAP_SEARCHING = 1;
            let ret = call5::<u32, u32, u32, *const u8, u32, i32>(
                PBAP_SEARCH, u32::from(app_id), 0, 1, q.as_ptr(), q.len() as u32,
            );
            if ret != 0 {
                *PBAP_SEARCHING = 0;
                *PBAP_CONN_FLAG = 0;
                let _ = call1::<u32, i32>(PBAP_DISCONNECT, u32::from(app_id));
                *PBAP_APP_ID = 0;
                return false;
            }
        }
        return true;
    }
    ram.pbap_stage = 4;
    false
}

unsafe fn finalize_name_output(out_ptr: *mut *const u8) -> i32 {
    unsafe { *out_ptr = CALLER_NAME_BUF };
    let len = unsafe { cstr_slice(CALLER_NAME_BUF, CALLER_NAME_MAX).len() };
    let wide = u32::from(len > 0x13);
    let _ = unsafe {
        call5::<*mut u8, *mut u8, u32, u32, u32, u32>(
            MLANG_CONVERT, CALLER_NAME_BUF, CALLER_NAME_BUF, 0x20, 0, wide,
        )
    };
    0
}

unsafe fn try_promote_cnap_fallback(out_ptr: *mut *const u8) -> bool {
    let ram = stub_ram();
    let fb = unsafe { cstr_slice(ram.cnap_fallback.as_ptr(), CALLER_NAME_MAX) };
    if fb.is_empty() {
        return false;
    }
    unsafe {
        *CALLER_NAME_FLAG = FLAG_CNAP_FALLBACK;
        core::ptr::write_bytes(CALLER_NAME_BUF, 0, CALLER_NAME_MAX + 1);
        core::ptr::copy_nonoverlapping(ram.cnap_fallback.as_ptr(), CALLER_NAME_BUF, fb.len());
    }
    let _ = unsafe { finalize_name_output(out_ptr) };
    true
}

unsafe fn try_pbap_connect() {
    let ram = stub_ram();
    if ram.pbap_conn_tried != 0 {
        return;
    }
    ram.pbap_conn_tried = 1;
    unsafe {
        *PBAP_CONN_FLAG = 0;
        // BT_GET_ADDR writes a bt_mgr_dev_info struct: 6-byte MAC + 1 flag byte +
        // up to 32-byte device name = 0x28 (40) bytes total.  Using only 8 bytes
        // caused a stack smash on every PBAP connect attempt.
        let mut mac = [0u8; 40];
        let cnt = call2::<*mut u8, u32, i32>(BT_GET_ADDR, mac.as_mut_ptr(), 1);
        if cnt <= 0 {
            // No paired BT device visible right now; will retry next tick.
            ram.pbap_conn_tried = 0;
            return;
        }
        // PBAP_CONNECT only reads the first 6 MAC bytes from the buffer.
        let new_id = call2::<*const u8, u32, u8>(PBAP_CONNECT, mac.as_ptr(), PBAP_CB_TABLE);
        if new_id != 0 {
            *PBAP_APP_ID = new_id;
        } else {
            // PBAP_CONNECT failed; allow retry on next tick
            ram.pbap_conn_tried = 0;
        }
    }
}

/// Hook for `ux2sys[0x49].get` (`0x101F45E4` slot).
pub extern "C" fn wp2_get_caller_name(out_ptr: *mut *const u8) -> i32 {
    if out_ptr.is_null() {
        return -1;
    }
    let ram = stub_ram();
    unsafe {
        let num = sync_call_number();
        if try_promote_pushed_caller(out_ptr) {
            return 0;
        }
        let cur_flag = *CALLER_NAME_FLAG;
        let cur = cstr_slice(CALLER_NAME_BUF, CALLER_NAME_MAX);

        // Return immediately for resolved contacts (or already-promoted CNAP after PBAP miss).
        if cur_flag != FLAG_NONE
            && !cur.is_empty()
            && !is_phone_like(cur)
            && wp2_compare_phone_numbers(CALLER_NAME_BUF, HFP_NUM_BUF) == 0
        {
            return finalize_name_output(out_ptr);
        }

        core::ptr::write_bytes(CALLER_NAME_BUF, 0, CALLER_NAME_MAX + 1);
        *CALLER_NAME_FLAG = FLAG_NONE;

        if !num.is_empty() && lookup_synced_contacts(HFP_NUM_BUF) {
            return finalize_name_output(out_ptr);
        }

        *out_ptr = core::ptr::null();
        if num.is_empty() {
            let _ = try_promote_cnap_fallback(out_ptr);
            return 0;
        }

        ram.pbap_wait_ticks = ram.pbap_wait_ticks.saturating_add(1);
        let app_id = *PBAP_APP_ID;
        if app_id == 0 {
            try_pbap_connect();
        } else if *PBAP_CONN_FLAG != 0 && *PBAP_SEARCHING == 0 && ram.pbap_stage == 0 {
            if !start_pbap_query(app_id, 1) {
                try_pbap_connect();
            }
        } else if *PBAP_CONN_FLAG == 0 && *PBAP_SEARCHING == 0 && ram.pbap_wait_ticks == 14 {
            // PBAP app_id is set but the connection callback never fired.
            // Disconnect the stale session and retry once cleanly.
            let _ = call1::<u32, i32>(PBAP_DISCONNECT, u32::from(app_id));
            *PBAP_APP_ID = 0;
            ram.pbap_conn_tried = 0;
            try_pbap_connect();
        }

        // Only fall back to carrier CNAP after PBAP has truly exhausted all 4 search
        // stages or timed out without actively searching.  26 ticks ≈ 2.6 s — enough
        // for phone PBAP SQLite to respond even on a busy Android device.
        let pbap_done = ram.pbap_stage >= 4 && *PBAP_SEARCHING == 0;
        let timed_out = ram.pbap_wait_ticks >= 26 && *PBAP_SEARCHING == 0;
        if pbap_done || timed_out {
            let _ = try_promote_cnap_fallback(out_ptr);
        }
    }
    0
}

/// Hook for PBAP `set_patch_finish` (`0x101F4AC8[5]`).
pub extern "C" fn wp2_pbap_patch_finish(app_id: u32) {
    let ram = stub_ram();
    unsafe {
        if app_id != 0 {
            *PBAP_APP_ID = app_id as u8;
        }
        let id = *PBAP_APP_ID;
        if id != 0 && (*CALLER_NAME_FLAG != FLAG_PBAP_OR_ANCS && *CALLER_NAME_FLAG != FLAG_SYNCED_CONTACT) {
            let _ = call1::<u32, i32>(OS_SLEEP, 100);
            let _ = start_pbap_query(id, 1);
            let _ = ram;
        }
    }
}

/// Hook for PBAP `search_result` (`0x101F4AC8[6]`).
pub extern "C" fn wp2_pbap_result(app_id: u32, items: *const u8, count: i32) {
    let id = unsafe { if app_id != 0 { app_id as u8 } else { *PBAP_APP_ID } };
    let mut picked: Option<(*const u8, u8)> = None;
    if !items.is_null() && count > 0 {
        for i in 0..count as usize {
            let e = unsafe { items.add(i * 8) };
            let kind = unsafe { *e };
            if kind == 1 || kind == 2 {
                let len = unsafe { *(e.add(2) as *const u16) };
                let ptr = unsafe { *(e.add(4) as *const *const u8) };
                let slice = unsafe { cstr_slice(ptr, usize::from(len).min(CALLER_NAME_MAX)) };
                if !slice.is_empty() && !is_phone_like(slice) {
                    picked = Some((ptr, slice.len() as u8));
                    if kind == 1 {
                        break;
                    }
                }
            }
        }
    }
    if let Some((ptr, len)) = picked {
        wp2_set_caller_name(ptr, len, u32::from(FLAG_PBAP_OR_ANCS));
        unsafe {
            *PBAP_SEARCHING = 0;
            if id != 0 {
                let _ = call1::<u32, i32>(PBAP_ABORT, u32::from(id));
            }
        }
    }
}

/// Hook for PBAP `EOB` (`0x101F4AC8[8]`).
pub extern "C" fn wp2_pbap_eob(app_id: u32) {
    let ram = stub_ram();
    unsafe {
        *PBAP_SEARCHING = 0;
        let cur_flag = *CALLER_NAME_FLAG;
        if cur_flag == FLAG_PBAP_OR_ANCS || cur_flag == FLAG_SYNCED_CONTACT {
            return;
        }
        let id = if app_id != 0 { app_id as u8 } else { *PBAP_APP_ID };
        if id != 0 && *PBAP_CONN_FLAG != 0 {
            let next = ram.pbap_stage.saturating_add(1);
            if next <= 4 {
                let _ = start_pbap_query(id, next);
            }
        }
    }
}

unsafe fn del_s1_timer(ctx: *mut u8) {
    let t_slot = unsafe { ctx.add(0x74) as *mut *mut u8 };
    let t = unsafe { *t_slot };
    if !t.is_null() {
        unsafe {
            call1::<*mut u8, ()>(LV_TIMER_DEL, t);
            *t_slot = core::ptr::null_mut();
        }
    }
}

unsafe fn apply_call_label(ctx: *mut u8, s2: bool, resolved: *const u8) {
    let (off_num, off_name, slot, set_fn) = if s2 {
        (0x1Cusize, 0x20usize, 2u32, BTCALL_S2_SET_TEXT_STOCK)
    } else {
        (0x14usize, 0x18usize, 1u32, BTCALL_S1_SET_TEXT_STOCK)
    };
    let lbl_num = unsafe { *(ctx.add(off_num) as *const *mut u8) };
    let lbl_name = unsafe { *(ctx.add(off_name) as *const *mut u8) };
    if !lbl_num.is_null() {
        unsafe { call2::<*mut u8, u32, ()>(LV_OBJ_ADD_FLAG, lbl_num, LV_FLAG_HIDDEN) };
    }
    if !lbl_name.is_null() {
        unsafe {
            call2::<*mut u8, u32, ()>(LV_OBJ_CLEAR_FLAG, lbl_name, LV_FLAG_HIDDEN);
            call2::<*const u8, u32, ()>(set_fn, resolved, slot);
        }
    }
}

#[inline(never)]
unsafe fn resolve_and_apply(ctx: *mut u8, s2: bool) -> bool {
    let mut resolved: *const u8 = core::ptr::null();
    let _ = wp2_get_caller_name(&mut resolved);
    if !resolved.is_null() && unsafe { *resolved } != 0 {
        unsafe { apply_call_label(ctx, s2, resolved) };
        true
    } else {
        false
    }
}

/// Hook on `bl 0x10095D28` inside `btcall_s1_enter` (`0x10095F84`).
/// Keeps `btcall_s1` timer alive until PairFree pushes a companion caller name or call ends.
pub extern "C" fn wp2_btcall_s1_init(ctx: *mut u8) {
    let ram = stub_ram();
    ram.call_s1_named = 0;
    unsafe { call1::<*mut u8, ()>(BTCALL_S1_INIT_STOCK, ctx) };
    if ctx.is_null() {
        return;
    }
    let is_wa = ram.wa_call_active != 0;
    if is_wa {
        if unsafe { resolve_and_apply(ctx, false) } {
            ram.call_s1_named = 2;
        }
    } else if unsafe { pushed_matches_hfp(ram) } {
        ram.call_s1_named = 2;
        return;
    }
    unsafe {
        let t_slot = ctx.add(0x74) as *mut *mut u8;
        if (*t_slot).is_null() {
            *t_slot = call3::<u32, u32, *mut u8, *mut u8>(
                LV_TIMER_CREATE,
                wp2_btcall_s1_timer as *const () as usize as u32 | 1,
                if is_wa { 1000 } else { 150 },
                core::ptr::null_mut(),
            );
        }
    }
}

/// Timer callback replacing stock `0x10095FB1` for `[ctx + 0x74]` during `btcall_s1`.
pub extern "C" fn wp2_btcall_s1_timer(_timer: *mut u8) {
    unsafe {
        let ctx = *BTCALL_CTX_PTR;
        let ram = stub_ram();
        if ram.wa_call_active != 0 {
            if !ctx.is_null() && *(ctx.add(0x194)) == 1 && ram.call_s1_named == 0 && resolve_and_apply(ctx, false) {
                ram.call_s1_named = 2;
            }
            ram.wa_call_ticks = ram.wa_call_ticks.saturating_add(1);
            if ram.wa_call_ticks >= 45 || ctx.is_null() || *(ctx.add(0x194)) != 1 {
                wp2_clear_wa_call();
            }
            return;
        }
        if ctx.is_null() || *(ctx.add(0x194)) != 1 {
            return;
        }
        if ram.call_s1_named == 2 {
            del_s1_timer(ctx);
            return;
        }
        let is_pushed = pushed_matches_hfp(ram);
        if (is_pushed || ram.call_s1_named == 0) && resolve_and_apply(ctx, false) {
            if is_pushed {
                ram.call_s1_named = 2;
                del_s1_timer(ctx);
            } else {
                ram.call_s1_named = 1;
            }
        }
    }
}

#[inline(never)]
fn handle_wa_btn(action: u8) -> bool {
    let ram = stub_ram();
    if ram.wa_call_active == 0 {
        return false;
    }
    let _ = ram.outbox.push(WA_EVENT_SLOT, &[action]);
    crate::ble::wp2_kick();
    wp2_clear_pushed_caller();
    true
}

/// Replaces Accept button HFP dial/answer inside `btcall_s1` (`0x101B102C`).
pub extern "C" fn wp2_btcall_s1_accept() {
    if handle_wa_btn(WA_ACTION_ACCEPT) {
        return;
    }
    unsafe {
        call0::<()>(BTCALL_ACCEPT_STOCK);
        call0::<()>(BTCALL_ACCEPT_POST_STOCK);
    }
}

/// Replaces Decline button HFP hangup inside `btcall_s1` (`0x101B1042`).
pub extern "C" fn wp2_btcall_s1_decline() {
    if handle_wa_btn(WA_ACTION_DECLINE) {
        return;
    }
    unsafe { call0::<()>(BTCALL_DECLINE_STOCK) };
}

/// Replaces `bl 0x100C1858` inside `btcall_s1_exit` (`0x10095C94`) so dismissing stops vibration.
pub extern "C" fn wp2_btcall_s1_exit(view_id: u32) {
    unsafe { call1::<u32, ()>(WAKE_UNLOCK_STOCK, view_id) };
    clear_wa_state(false);
}

/// Hook on `bl 0x10095CD0` inside `btcall_view_paint` (`0x100967C4`, incoming call s1).
pub extern "C" fn wp2_btcall_s1_refresh(ptr: *const u8, slot: u32) {
    unsafe {
        let ctx = *BTCALL_CTX_PTR;
        if !ctx.is_null() && *(ctx.add(0x194)) == 1 && resolve_and_apply(ctx, false) {
            stub_ram().call_s1_named = if pushed_matches_hfp(stub_ram()) { 2 } else { 1 };
            return;
        }
        call2::<*const u8, u32, ()>(BTCALL_S1_SET_TEXT_STOCK, ptr, slot);
    }
}

/// Hook on `bl 0x10097020` inside stock `btcall_paint` (`0x100967EA`, active call s2).
/// Leaves 100% of stock UI untouched; only swaps `lbl_num` -> `lbl_name` if PBAP resolves late.
pub extern "C" fn wp2_btcall_s2_refresh(ptr: *const u8, slot: u32) {
    unsafe { call2::<*const u8, u32, ()>(BTCALL_S2_SET_TEXT_STOCK, ptr, slot) };
    let ram = stub_ram();
    if ram.call_s2_named != 0 {
        return;
    }
    unsafe {
        let ctx = *BTCALL_CTX_PTR;
        if !ctx.is_null() && *(ctx.add(0x194)) == 2 && resolve_and_apply(ctx, true) {
            ram.call_s2_named = 1;
        }
    }
}
