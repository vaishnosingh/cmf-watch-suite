# Watch Apps Directory

- `prebuilt/` — Drop downloaded `.wp2app` packages (or `.bin` files) here to flash directly via `./watchctl.sh` → **Watch Apps**.
  - `loader.wp2app` — App loader (must be installed to `--slot loader` before installing other apps).
  - `cmf-buds.wp2app` — CMF Buds 2 Plus watch companion app.
  - `v-maps.wp2app` — Vela Maps watch app.
  - `vela-nav.wp2app` — Vela Nav watch app.
- `src/` — Unified Rust Cargo workspace (`cmf-wp2-app`, `cmf-wp2-ui`, `cmf-buds`, and `examples/*`).
  - Build any crate directly into `prebuilt/` with `./watchctl.sh build-app <crate> [version]`.
  - Scaffold a new starter app from `./watchctl.sh` → **Watch Apps → 7) Create New Starter Watch App**.
