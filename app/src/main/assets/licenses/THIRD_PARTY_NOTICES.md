# Third-party notices

Audited 2026-12-06. MIT applies only to original Theme code/artwork; it does not relicense third-party material or NSG. This document accompanies source and APK.

| Material | Version / source | Licence | Included / use |
|---|---|---|---|
| libxposed API | io.github.libxposed:api:102.0.0; https://github.com/libxposed/api/tree/45e7c5cfe54725b6d828d8b7be65e22ce60c67e4 | Apache-2.0 | compileOnly; framework supplies implementation, no API classes in APK |
| Material Symbols Outlined | 23 selected SVG snapshots, upstream 10ecc14790612ca8fd164e3f4ffe9c16fc50d5b7; https://github.com/google/material-design-icons | Apache-2.0 | source SVGs and selected path data in MaterialSymbols.java; renderer adapted by Theme contributors |
| Gradle Wrapper | 8.13; https://github.com/gradle/gradle/tree/073314332697ba45c16c0a0ce1891fa6794179ff | Apache-2.0 and bundled third-party notices | bootstrap JAR/scripts distributed; full official Gradle LICENSE retained |
| NSG Tweaks compatibility reference | v12, ec871bce7098b18c2bc7c1826014c19bf5ae62fb; https://github.com/h3nnes/nsg-tweaks | MIT, Copyright (c) 2026 henrik | runtime tags/structure interoperability; upstream module and source not bundled; conservative attribution retained |
| Android Gradle Plugin | com.android.application:8.13.1, Google Maven | Apache-2.0 project; transitive tools have their own licences | build only, not a runtime dependency or bundled payload |
| Android SDK / Build Tools | platform 36.1 / 36.0.0, Android SDK Manager | Android SDK licence and individual tool notices | external build prerequisite; not redistributed |
| Google Sans | Android Typeface family lookup; actual installed version device-dependent | installed system copy governed by its own terms; official open-source distribution OFL-1.1 | **no font binaries included** |
| Roboto Flex / Android sans-serif | runtime fallback, device-dependent | installed system copy; not redistributed | **no font binaries included** |
| Google Sans Flex | not requested or bundled | official reference OFL-1.1 | reference only, not a dependency |

## Font provenance boundary

ThemeFonts.java requests `google-sans`, falls back to `roboto-flex`, then the system default. It never loads a font file from module assets. Neither source snapshot nor APK contains TTF/OTF/WOFF files. A family name does not establish the provenance or licence of the user's installed font; no claim is made about that system file. No font replacement is necessary for this package.

The official Google Fonts Google Sans / Google Sans Flex OFL files were checked at google/fonts commit 4662aa00aa3cbe69de11428b65ead922c2ab9683. Reference copies are explicitly labelled `reference` in licenses/; they do **not** retroactively license older system font binaries. If fonts are bundled in future, record the exact official file, version, hash and licence first.

## Icons and original artwork

See docs/material-symbols/PROVENANCE.md and docs/UPSTREAM-PROVENANCE.json for all 23 hashes and immutable source URLs. All 23 SVG path strings match the audited official commit. Embedded path-data selection, caching, state tinting and renderer integration are modifications; MaterialSymbols.java carries a modification notice. Calendar, ticket, help and other locally constructed geometry are identified as Theme-authored additions in source. No icon font is bundled.

The module icon `app/src/main/res/drawable/ic_module.xml` is original geometric artwork under MIT. It contains no NSG or Google logo. NSG's own brand images are read only from the running host, not extracted or bundled.

## Licence copies

- licenses/Apache-2.0-libxposed.txt
- licenses/Apache-2.0-Material-Symbols.txt
- licenses/MIT-NSG-Tweaks.txt
- licenses/Gradle-8.13-LICENSE.txt (official complete file, including third-party notices)
- licenses/OFL-1.1-Google-Sans-reference.txt and OFL-1.1-Google-Sans-Flex-reference.txt (reference only)

These notices and corresponding licence texts are also included under APK assets/licenses/. No upstream NOTICE file was found at the audited libxposed / Material Symbols / Tweaks revisions; their supplied licence texts are retained. A build prerequisite is not relicensed by this module's MIT grant.

## Host ownership and terms

Network Signal Guru belongs to QTRUN Technologies. Obtain it separately and lawfully; no host APK, source, native library, brand asset or licence data is distributed here. There is no paid-feature unlock. Compatibility hooks and names do not themselves grant publisher permission. See the source distribution RELEASE-AUDIT.md for unresolved terms, jurisdiction and screenshot-publication questions. This is not affiliated with or endorsed by QTRUN, Google or framework authors.
