# Firmware Directory

- `backup-stock/JX402_V1.0.0.73.bin` — Clean official stock firmware backup (`1.0.0.73`), used both as the base image for building custom firmware and for recovery/unbricking.
- `custom/fw_custom_v2.bin` — Verified working custom firmware (`stub v3`: loader support, widget/page slots, saved contact-name/PBAP caller ID fix).
- `custom/app_custom_v2.bin` — Patched `app.bin` matching `fw_custom_v2.bin`.

To rebuild from source (`tools/fw/`), run `./watchctl.sh build-fw 0x10003` (outputs `firmware/custom/fw_built.bin` without overwriting `fw_custom_v2.bin`).
