#![no_std]
#![no_main]

mod applist;
mod ble;
mod card;
mod contacts;
mod view;
mod wfguard;

use core::ffi::c_void;
use wp2_core::layout::{stub_ram, StubRam};

#[repr(C)]
pub struct StubHeader {
    magic: [u8; 4],
    version: u32,
    boot: unsafe extern "C" fn(),
    ble: unsafe extern "C" fn(),
    view_proc: extern "C" fn(u32, u32, *mut c_void) -> i32,
    view_name: *const u8,
    applist_layout: extern "C" fn(*mut u8) -> i32,
    /// wgt_reg entry for the free widget id 0x40 (card.rs); was reserved (0) before
    widget: &'static card::WgtReg,
    /// version 2: the watch face guard's five hooks (wfguard.rs)
    wf_boot: extern "C" fn(*mut u8) -> i32,
    wf_saved: extern "C" fn() -> i32,
    power_down: extern "C" fn(),
    forced_reboot: extern "C" fn(),
    wf_parse: extern "C" fn(*mut u8, *mut u8) -> i32,
    /// version 3: saved contact name & PBAP caller-ID resolution hooks (stock UI preserved)
    clear_caller_name: extern "C" fn(u32) -> i32,
    set_caller_name: extern "C" fn(*const u8, u8, u32),
    get_caller_name: extern "C" fn(*mut *const u8) -> i32,
    compare_phone: extern "C" fn(*const u8, *const u8) -> i32,
    pbap_patch_finish: extern "C" fn(u32),
    pbap_result: extern "C" fn(u32, *const u8, i32),
    pbap_eob: extern "C" fn(u32),
    btcall_s2_refresh: extern "C" fn(*const u8, u32),
    /// version 4: incoming btcall_s1 late-name refresh & timer keepalive
    btcall_s1_init: extern "C" fn(*mut u8),
    btcall_s1_timer: extern "C" fn(*mut u8),
    btcall_s1_refresh: extern "C" fn(*const u8, u32),
    /// version 5: WhatsApp incoming-call accept/decline/exit hooks on btcall_s1
    btcall_s1_accept: extern "C" fn(),
    btcall_s1_decline: extern "C" fn(),
    btcall_s1_exit: extern "C" fn(u32),
}

unsafe impl Sync for StubHeader {}

#[unsafe(link_section = ".header")]
#[used]
static HEADER: StubHeader = StubHeader {
    magic: *b"WP2S",
    version: 5,
    boot: wp2_boot,
    ble: ble::wp2_ble_default,
    view_proc: view::wp2_view_proc,
    view_name: b"wp2_view\0".as_ptr(),
    applist_layout: applist::wp2_applist_layout,
    widget: &card::WIDGET,
    wf_boot: wfguard::wp2_wf_boot,
    wf_saved: wfguard::wp2_wf_saved,
    power_down: wfguard::wp2_power_down,
    forced_reboot: wfguard::wp2_forced_reboot,
    wf_parse: wfguard::wp2_wf_parse,
    clear_caller_name: contacts::wp2_clear_caller_name,
    set_caller_name: contacts::wp2_set_caller_name,
    get_caller_name: contacts::wp2_get_caller_name,
    compare_phone: contacts::wp2_compare_phone_numbers,
    pbap_patch_finish: contacts::wp2_pbap_patch_finish,
    pbap_result: contacts::wp2_pbap_result,
    pbap_eob: contacts::wp2_pbap_eob,
    btcall_s2_refresh: contacts::wp2_btcall_s2_refresh,
    btcall_s1_init: contacts::wp2_btcall_s1_init,
    btcall_s1_timer: contacts::wp2_btcall_s1_timer,
    btcall_s1_refresh: contacts::wp2_btcall_s1_refresh,
    btcall_s1_accept: contacts::wp2_btcall_s1_accept,
    btcall_s1_decline: contacts::wp2_btcall_s1_decline,
    btcall_s1_exit: contacts::wp2_btcall_s1_exit,
};

// Replaces `bl 0x10146AA4` (ResFbHeap init, 4 of its 8 arguments on the stack) at 0x101884FA.
#[unsafe(naked)]
#[unsafe(no_mangle)]
unsafe extern "C" fn wp2_boot() {
    core::arch::naked_asm!(
        "push {{r0-r4, lr}}",
        "bl {init}",
        "pop {{r0-r4, lr}}",
        "b.w stock_heap_init",
        init = sym wp2_boot_c,
    )
}

extern "C" fn wp2_boot_c() {
    let ram = stub_ram();
    unsafe { core::ptr::write_bytes(ram as *mut StubRam, 0, 1) };
    ram.magic = 0x5750_3253;
    ram.running_slot = 0xFF;
    ram.api = 1;
    ram.kick = ble::wp2_kick as *const () as usize as u32;
    ram.kick_magic = wp2_core::layout::KICK_MAGIC;
    ram.stub_version = wp2_core::layout::STUB_VERSION;
    ram.version_magic = wp2_core::layout::VERSION_MAGIC;
}

#[panic_handler]
fn panic(_: &core::panic::PanicInfo) -> ! {
    // a fault goes through the Zephyr fatal handler and reboots the watch instead of hanging a stock thread
    unsafe { core::arch::asm!("udf #0", options(noreturn)) }
}
