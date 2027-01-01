<h1 align="center">NSG-M3-Theme</h1>

<p align="center">Bring a modern Material 3 Expressive look to Network Signal Guru.</p>

<p align="center">
  <a href="https://github.com/mkdls/NSG-M3-Theme/releases"><img src="https://img.shields.io/github/v/release/mkdls/NSG-M3-Theme?include_prereleases" alt="Latest release"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-blue.svg" alt="License: MIT"></a>
  <a href="https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml"><img src="https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml/badge.svg" alt="Build status"></a>
</p>

<p align="center">
  <a href="https://github.com/mkdls/NSG-M3-Theme/releases"><strong>Download</strong></a> ·
  <a href="GALLERY.md">Gallery</a> ·
  <a href="README.zh-TW.md">繁體中文</a>
</p>

NSG-M3-Theme is an unofficial Xposed module featuring a refined dark interface, compact network data layouts, redesigned controls and consistent visual styling, while preserving NSG’s original functionality.

**2.0.0-beta.5-dev2 · build55** — public Beta preview.

## Screenshots

![Six colour schemes on the Pixel 9 Pro Fold outer display](docs/screenshots/palettes-build52-outer.png)

Default · Green · AMOLED Black · Ocean Blue · Amber · System Dynamic. Captured with build52 palettes rc2 on NSG 4.8.17, using the same recorded scene. [Inner-display comparison and more screenshots →](GALLERY.md)

![NSG-M3-Theme build50: NR-SA Cell Table, EN-DC Data Metrics, Settings and Customize Ranges](docs/screenshots/showcase.png)

Pixel 9 Pro Fold outer display · NSG 4.8.15 · Theme build50. From left: NR-SA Cell Table and NSA EN-DC mmWave Data Metrics in Replay, Settings, and Customize Ranges.

NSG Tweaks 12.0 and CC Repair 1.1.18 were also enabled. These are real device captures with sensitive information redacted; carrier repair and other modules’ features are separate from Theme.

**[More screenshots and Before/After comparisons →](GALLERY.md)**

## Features

- **Six colour schemes** — Default, Green, AMOLED Black, Ocean Blue, Amber and System Dynamic.
- **System Dynamic** — Android 12+ Material You colours, with a safe fallback to Default when unavailable. No wallpaper permission is needed.

- **Expressive dark design** — layered surfaces, segmented settings lists and tonal icons.
- **Compact network data layouts** — preserve native signal colours and Customize Ranges behaviour.
- **Refined controls** — switches, outlined text fields, buttons, dialogs and popup menus.
- **Consistent motion** — horizontal Settings and Forcing subpage navigation and transitions that respect system animation settings.
- **Data Metrics colour options** — choose **Default** or **Match Cell Colors** under Settings → Display.

Choose a scheme under **Settings → Display → Theme / Color scheme** to apply it immediately. Restart NSG after changing Android system colours when using System Dynamic. The separate **Default / Match Cell Colors** setting remains available.

Forcing Control uses consistent grouped lists, navigation arrows and subpage transitions. Multi-select dialogs use palette-coloured checkboxes without persistent row highlights; native selection and Forcing behaviour are preserved.

The Signaling search bar added by NSG Tweaks v12.1 keeps Search, Aa, match counts and navigation controls readable, including when another module rearranges the detail panel.

## Requirements

- Android 10 or later.
- Network Signal Guru **4.8.18 (4081830)**.
- An Xposed framework supporting **libxposed API 102**.
- **Vector 2.2 is recommended.**

> [!IMPORTANT]
> This module has been tested on-device with Vector 2.2. Other Xposed frameworks may have compatibility issues, including some theme styles not applying or the module failing to load. Frameworks providing only the legacy Xposed API are not supported.

NSG Tweaks and CC Repair are optional modules.


## Installation

1. Install NSG and a compatible framework.
2. Download and install the signed Theme APK from [GitHub Releases](https://github.com/mkdls/NSG-M3-Theme/releases).
3. Enable Theme in your framework and select **NSG only** (`com.qtrun.QuickTest`) as its scope.
4. Force-stop NSG, then reopen it.

To restore NSG’s original appearance, disable Theme and reopen NSG. No data clearing is needed. Use the signed release APK for updates; CI artifacts are unsigned.

## Compatibility

| Item | Version | Status |
| --- | --- | --- |
| Network Signal Guru | 4.8.18 | Supported |
| Vector | 2.2 | Tested · Recommended |
| Other API 102 frameworks | — | Not verified |
| NSG Tweaks | v12.1 | Signaling search controls tested |
| NSG CC Repair | — | Optional; coexistence not fully revalidated on NSG 4.8.18 |

This preview has targeted Signaling UI checks on Pixel 9 Pro Fold, including the inner display and simulated outer display. Qualcomm and Shannon Forcing UI checks from earlier releases used NSG 4.8.17; they have not been repeated on 4.8.18. MediaTek and HiSilicon remain pending device testing. Full compatibility with all devices, frameworks and third-party modules is not guaranteed.

For older NSG versions, use the corresponding [previous release](https://github.com/mkdls/NSG-M3-Theme/releases).


## Known limitations

- Restart NSG after changing Android system colours when using System Dynamic.
- Replay data loss after display configuration changes was observed in native NSG 4.8.17. Reload the same log if affected; this behaviour has not been revalidated on 4.8.18.

- Interface layouts on some devices, fold transitions and accessibility still need further testing.
- Long-term stability and memory usage have not been fully verified.
- External system pickers retain their original appearance.
- Fonts depend on device availability, with a system fallback when needed.

This project is currently in public Beta. Feedback and bug reports are welcome.

See the [build record](BUILD-RECORD.md) for the current preview checks and the [release audit](RELEASE-AUDIT.md) for historical verification.


## Related projects

- [NSG CC Repair](https://github.com/mkdls/NSG-CC-Repair) — an independent carrier-display repair module, licensed under **GPL-3.0-only**.
- [NSG Tweaks](https://github.com/h3nnes/nsg-tweaks) — an independent module extending NSG’s features and interface.

The three modules are independent and can be used separately or together as needed. Compatibility is based on tested versions. Theme does not include their code or provide their repair and extension features; CC Repair’s GPL code remains separate from this MIT project.

## Building from source

Use **JDK 17** (recommended) or the tested JDK 21, Android SDK Platform **36.1**, and Build Tools **36.0.0**. Set `ANDROID_HOME` or configure the SDK path in an untracked `local.properties` file. JDK 25 is incompatible with the pinned toolchain.

The project uses Gradle Wrapper **8.13**, Android Gradle Plugin **8.13.1**, and the compile-only **libxposed API 102.0.0** dependency. No NSG APK or source is required to build.

```sh
./gradlew --no-daemon :app:assembleRelease :app:lintRelease
```

On Windows, use `gradlew.bat` in place of `./gradlew`.

Output: `app/build/outputs/apk/release/app-release-unsigned.apk`. Local builds and CI artifacts are unsigned; sign your own build before installing it. Release signing keys are not included. Toolchain and build verification details are in [BUILD-RECORD.md](BUILD-RECORD.md).

## Reporting issues

Open a [bug report](https://github.com/mkdls/NSG-M3-Theme/issues/new?template=bug_report.yml) with your NSG, Theme, Android and LSPosed/framework versions, device model, and steps to reproduce. Include a redacted screenshot when useful.

Remove device identifiers, Service ID, account details and sensitive location data. Do not attach full field logs. For sensitive reports, see [SECURITY.md](SECURITY.md); for contributions, see [CONTRIBUTING.md](CONTRIBUTING.md).

## AI-assisted development

This project uses AI tools, including OpenAI Codex, to assist with development, refactoring, debugging and code review. The project maintainer remains responsible for development decisions, testing and release approval.

## License and disclaimer

Original Theme code and artwork are licensed under [MIT](LICENSE). Third-party materials retain their own licences; see [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) and [licenses/](licenses/).

This is an unofficial, **UI-only** project, not developed, sponsored or endorsed by QTRUN Technologies or Google. Network Signal Guru and other product names belong to their respective rights holders. Theme does not distribute NSG or its standalone proprietary resources, unlock paid features, or change account, payment, licence or radio behaviour. Host UI shown in screenshots is not covered by this project’s MIT licence.

See the [release audit](RELEASE-AUDIT.md) and [screenshot audit](SCREENSHOT-AUDIT.md) for the remaining terms and display-rights uncertainties, and [RIGHTS-AND-CONTACT.md](RIGHTS-AND-CONTACT.md) for rights-related enquiries.
