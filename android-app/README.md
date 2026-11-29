# PairFree WatchBridge — Android Companion App

Self-contained Gradle project for the **PairFree WatchBridge** Android app (`io.github.omegadestroyer.pairfree`), linking **CMF Buds 2 Plus** and **CMF Watch Pro 2** (music control, 48×48 album art, ANC/EQ/Ultra Bass/Find Buds, caller-ID & call bridging).

## Self-Contained Build
Generated look palettes and protocol lookup tables are bundled under `app/src/generated/kotlin/` and `protocol/src/generated/kotlin/` so Gradle builds work cleanly offline and in GitHub Actions without external checkouts.

## GitHub Actions
See `../.github/workflows/build-android-apk.yml` — builds and runs `:app:testDebugUnitTest`, `:app:assembleDebug`, and `:app:assembleRelease` on every push or manual workflow dispatch.

## Local Build
```bash
ANDROID_HOME=~/Android/Sdk ./gradlew :app:testDebugUnitTest :app:assembleDebug
```
Or use `../watchctl.sh` → **5) Android App**.
