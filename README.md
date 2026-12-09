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

NSG-M3-Theme is an unofficial LSPosed module featuring a refined dark interface, compact network data layouts, redesigned controls and consistent visual styling, while preserving NSG’s original functionality.

**Current release: 2.0.0-beta.2 · build51.** Available for public Beta testing.

## Screenshots

![NSG-M3-Theme build50: NR-SA Cell Table, EN-DC Data Metrics, Settings and Customize Ranges](docs/screenshots/showcase.png)

Pixel 9 Pro Fold outer display · NSG 4.8.15 · Theme build50. From left: NR-SA Cell Table and NSA EN-DC mmWave Data Metrics in Replay, Settings, and Customize Ranges.

NSG Tweaks 12.0 and CC Repair 1.1.18 were also enabled. These are real device captures with sensitive information redacted; carrier repair and other modules’ features are separate from Theme.

**[More screenshots and Before/After comparisons →](GALLERY.md)**

## Features

- **Expressive dark design** — layered surfaces, segmented settings lists and tonal icons.
- **Compact network data layouts** — preserve native signal colours and Customize Ranges behaviour.
- **Refined controls** — switches, outlined text fields, buttons, dialogs and popup menus.
- **Consistent motion** — horizontal Settings navigation and transitions that respect system animation settings.
- **Data Metrics colour options** — choose **Default** or **Match Cell Colors** under Settings → Display.

## Requirements

- Android 10 or later.
- LSPosed or a compatible framework supporting **libxposed API 102**. Legacy API support alone is insufficient.
- A legally obtained copy of Network Signal Guru; this release supports **NSG 4.8.17 (4081730)** only (`com.qtrun.QuickTest`).

CC Repair and NSG Tweaks are optional; neither is required to use Theme.

## Installation

1. Install NSG and a compatible framework.
2. Download and install the signed Theme APK from [GitHub Releases](https://github.com/mkdls/NSG-M3-Theme/releases).
3. Enable Theme in your framework and select **NSG only** (`com.qtrun.QuickTest`) as its scope.
4. Force-stop NSG, then reopen it.

To restore NSG’s original appearance, disable Theme and reopen NSG. No data clearing is needed. Use the signed release APK for updates; CI artifacts are unsigned.

## Compatibility

| Status | Environment or coverage |
| --- | --- |
| Supported host | **NSG 4.8.17 (4081730)** only. Older hosts should keep Beta 1. |
| Device checks | Pixel 9 Pro Fold inner display: sampled Replay pages, Settings, input controls and Theme + CC Repair coexistence. Beta 2's Settings return animation was checked on-device. |
| Third-party modules | Basic coexistence checks with NSG Tweaks v12.1 and CC Repair 1.1.19 rc3 covered selected Settings, table and Replay screens, including all three modules together. Full compatibility is not guaranteed. |
| Limited verification | The 30-minute mixed-workload run used rc2; it does not establish rc3 long-term stability or absence of memory leaks. |
| Still pending | Physical outer-display/fold transitions, complete page/state regression, rc3 long-term stability and memory-retention analysis. |
| Historical screenshots | The gallery shows build50 on NSG 4.8.15; it is not build51 acceptance evidence. |

See the [release audit](RELEASE-AUDIT.md) for the detailed test scope.

## Known limitations

- Some custom inputs, error and disabled states, and accessibility behaviour still need wider testing.
- Long-term stability, memory retention and foldable scenarios are not fully verified; no leak-free claim is made.
- External system pickers keep their system theme.
- Fonts depend on the device, with a system fallback; no font files are bundled.

This is a Beta release. Reports from other devices are welcome. Older NSG versions are not actively maintained; use the historical release appropriate to that host.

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
