# NSG-M3-Theme

An unofficial Material 3 Expressive dark theme for Network Signal Guru, powered by LSPosed.

[![Release](https://img.shields.io/github/v/release/mkdls/NSG-M3-Theme?include_prereleases)](https://github.com/mkdls/NSG-M3-Theme/releases) [![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE) [![Build](https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml/badge.svg)](https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml)

[繁體中文](README.zh-TW.md) · [Gallery](GALLERY.md) · [Release notes](BETA-RELEASE-NOTES.md)

**2.0.0-beta.1 / build50 — Public Beta.** Limited device checks cover upgrade, module loading, startup, Main and Settings. This is a prerelease, not a fully validated stable release.

## Preview

![build50 real device showcase: NR-SA, EN-DC, Settings and Customize Ranges](docs/screenshots/showcase.png)

Real ADB captures from a Pixel 9 Pro Fold outer display, NSG 4.8.15 and Theme build50. Left to right: NR-SA Cell Table (Replay), NSA EN-DC mmWave Data Metrics (Replay), Settings and Customize Ranges. Only cropping, resizing and visible grey privacy redactions were applied; UI and measurements were not redrawn.

**NSG Tweaks 12.0 and CC Repair 1.1.18** were also enabled. Carrier repair and other modules' features are not Theme features. Missing values, asterisks and native signal colours are retained. **[More real screenshots and six Before/After comparisons](GALLERY.md)** · [Screenshot purpose and remaining rights uncertainty](SCREENSHOT-AUDIT.md). Network Signal Guru belongs to its respective rights holders; host UI in screenshots is not relicensed under MIT.

## Features

- Dark-only Material 3 Expressive surfaces, segmented preferences and tonal icons.
- Compact telemetry presentation, native signal colours and Customize Ranges semantics.
- Shared switch, outlined native text field, button, dialog and popup styling.
- Opaque horizontal Settings navigation and system-animation-aware motion.
- Data Metrics **Default / Match Cell Colors** modes.
- Presentation compatibility for dynamic views; carrier detection and repair remain the responsibility of NSG and optional separate modules.

## Requirements

- A separately, lawfully obtained **NSG qtrun 4.8.15**, package `com.qtrun.QuickTest`, for the tested baseline.
- Android 10+ and a framework implementing **libxposed API 102**; a legacy-only framework is insufficient.
- Neither CC Repair nor NSG Tweaks is required to use Theme.

No NSG APK is provided. No paid features are unlocked. Account, payment, licence checks, native actions and radio configuration remain controlled by the host.

## Installation

1. Obtain NSG from its publisher's authorized channel and install a compatible framework separately.
2. Install the signed Theme APK from this project's Beta release.
3. Enable Theme and select only NSG (`com.qtrun.QuickTest`) as its host scope.
4. Force-stop NSG and reopen it. Data Metrics colours are under Settings → Display.

Disable Theme and reopen NSG to restore native presentation; do not clear host data. CI artifacts are unsigned and are not release updates.

## Compatibility

**Build50 / 2.0.0-beta.1** was installed and loaded on **NSG 4.8.15 (4081530), Pixel 9 Pro Fold outer display, 1080 × 2424, 390 dpi, fontScale 1.1**. Limited checks covered startup, Main, Settings and selected controls; SA, NRDC and EN-DC Replay screens were captured. This is rendering evidence, not a complete Replay or carrier-correctness regression. Comparisons toggle only Theme; other modules remain unchanged.

NSG 4.8.14 is recognized by code but is not device-validated for this Beta. Other NSG versions, devices and module combinations are unverified unless explicitly documented. Independent projects' version claims are not Theme test results.

## Known issues and test scope

Physical inner-screen/fold transitions, full Replay/multicarrier regression, remaining custom inputs and all error/disabled/accessibility states are not fully verified. External system pickers keep their system theme. Font availability varies by device; system fallback is used and no font binary is bundled. See [RELEASE-AUDIT.md](RELEASE-AUDIT.md) for residual rights/terms uncertainty.

Report minimal reproduction steps with NSG, Theme, Android and framework versions plus device model. Do not post IMEI, IMSI, ICCID, Service ID, credentials, location-sensitive captures or full field logs. See [SECURITY.md](SECURITY.md).

## Related projects

- [NSG CC Repair](https://github.com/mkdls/NSG-CC-Repair): an independent carrier-display repair module, licensed **GPL-3.0-only**. Public and separately maintained; its source is not included in this MIT Theme.
- [NSG Tweaks](https://github.com/h3nnes/nsg-tweaks): an independent NSG feature and interface extension module. See its own requirements and licence.

All three are independent modules and can be selected separately. Optional combinations depend on actually verified versions; no blanket interoperability promise is made. Theme does not implement the other projects' repair or extension features. Signaling Export, Idle SCC and other functional modules are also not bundled.

## Building from source

**JDK 17 recommended** (JDK 21 also tested; JDK 25 is incompatible with the pinned Gradle toolchain). Android SDK platform **36.1**, Build Tools **36.0.0**. Configure ANDROID_HOME or an untracked local.properties. Gradle Wrapper 8.13, AGP 8.13.1 and compile-only libxposed API 102.0.0 are pinned. No host APK/source is a build input.

```sh
./gradlew --no-daemon :app:assembleRelease :app:lintRelease
```

Windows: `gradlew.bat`. Output: `app/build/outputs/apk/release/app-release-unsigned.apk`. CI produces an unsigned artifact. Keys and passwords stay outside the repository and CI; release signing is private. Byte-identical signed reproducibility is not claimed. See [BUILD-RECORD.md](BUILD-RECORD.md).

## License and disclaimer

Original Theme code/artwork is MIT; third-party materials keep their own licences in [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) and [licenses](licenses/). No CC Repair GPL source is integrated or relicensed as MIT.

Independent and unofficial; not developed, sponsored or endorsed by QTRUN Technologies or Google. Product marks belong to their respective owners. No host APK, proprietary resources, account data or paid-feature bypass is distributed. Disclaimers do not replace rights or contractual authorization. See [RIGHTS-AND-CONTACT.md](RIGHTS-AND-CONTACT.md) for rights concerns and [CONTRIBUTING.md](CONTRIBUTING.md) for changes.
