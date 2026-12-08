# Release audit — 2.0.0-beta.1 / build50

Final technical review: **2026-12-08 (Asia/Hong_Kong)**. Original publisher/terms research and selected screenshot review: **2026-12-06**. This report records a publication decision under disclosed uncertainty; it is not publisher permission or a legal determination.

## Release decision

**Technical/source/privacy checks: PASS within the stated scope.** The owner authorized public Beta distribution on 2026-12-08 after accepting the previously disclosed residual contractual/legal uncertainty. The independent clean repository may be published with the unchanged signed build50 APK, a prerelease tag and the selected redacted screenshots. The original Development repository, history, raw captures, logs and unrelated modules stay private.

No confirmed host-code redistribution, licence bypass, secret exposure or newly identified applicable prohibition was found. Unresolved host terms and screenshot-display rights remain **UNKNOWN**, not relabelled PASS. If a substantiated claim or concrete applicable prohibition appears, pause the affected material and reassess through [the rights process](RIGHTS-AND-CONTACT.md).

## Evidence matrix

| Area | Result | Evidence / boundary |
|---|---|---|
| Complete Theme source | PASS | 28 Java source files plus module entry/scope metadata, manifest, original icon, animation resources, Gradle project/Wrapper and build workflow. No host binary is a build prerequisite. |
| Independent compilation | PASS | Tracked-files-only fresh build and lint with JDK 17 and original JDK 21. See BUILD-RECORD.md. Dependency caches were available; not an empty-cache network test. |
| Source / signed APK | PASS | Original-toolchain classes.dex byte-identical; all 22 ZIP entries correspond, six text files differ only in newline style. docs/REBUILD-VERIFICATION.json. |
| APK integrity / signer | PASS | SHA-256 and APK v3 signature reverified; 95 classes all under com.nsgm3, no embedded host/API/Tweaks implementation or prohibited payload. docs/APK-AUDIT-BETA.json. |
| Hook scope | PASS | ThemeModule.onPackageReady gates on com.qtrun.QuickTest. Hooks concern rendering, typography, ranges' colour presentation, view binding, window chrome, preferences and animations. No account/payment/licence handler is replaced. Details below. |
| Host source / resources | PASS within limited comparison | No NSG APK/DEX/Smali/.so/decompiled tree or extracted brand asset in source/history. Prior exact-normalized comparison against 2,693 host Java files had zero substantive 8-line matches; current app code is unchanged. This is not exhaustive proof of authorship. Contextual screenshots retain host-owned UI and are separately assessed. |
| Clean Git history | PASS | Every reachable commit/tree and all locally available objects, including dangling objects, were scanned. At pre-final audit: five reachable clean commits, six local commit objects, 152 blobs, 143 historical paths; no shared commits with original development history. Final docs commit receives another scan. No LFS pointers or private modules. |
| Sensitive material | PASS within scan/review scope | No token/API key/private key/keystore/password/private path/device identifier found. Only project-owned GitHub noreply email appears in scan. Official licence text/contact examples are not credentials. Private audit records and raw captures stay outside Git. |
| Screenshots | PASS privacy / UNKNOWN rights | 25 PNGs (18 individual, six comparisons, one showcase) match reviewed hashes and have no metadata. Before/After toggles only Theme, with other modules unchanged; SA comparison uses matched Replay endpoint. SCREENSHOT-AUDIT.md and GALLERY.md. |
| Third-party resources | PASS | 23 Material Symbols and seven Wrapper/licence files rechecked against retained official immutable snapshots; 30/30 matches. MIT/Apache/OFL boundaries retained. No font binaries. THIRD_PARTY_NOTICES.md. |
| Build documentation / reporting | PASS | Bilingual README, install/build instructions, known limits, issue templates, changelog, security/contribution/rights documents present. JDK 25 incompatibility disclosed rather than claiming all newer JDKs work. |
| Compatibility | LIMITED | Only documented NSG 4.8.15 / Pixel 9 Pro Fold outer-screen checks; physical inner screen, full Replay/carrier regression, other hosts/devices and all control/accessibility states remain unverified. |
| Publisher terms / screenshot permission | UNKNOWN; accepted residual risk | No express QTRUN permission established. No confirmed infringement or established breach found. Do not infer permission from community modules, MIT, device ownership or disclaimers. |

Pattern scans, finite source comparisons and visual inspection are bounded evidence, not a mathematical guarantee of zero secrets or legal clearance. GitHub Actions must succeed at the final published commit; actual public status is verified through release receipts, not predicted here.

## UI-only Hook review

- Activity/Dialog/PopupWindow lifecycles, preference binding, inflation and Settings Fragment effects apply styling before drawing; original actions proceed.
- The narrowly scoped package-name resource bridge serves Theme animation resources during Activity transition calls; it does not spoof licensing or payment identities.
- Signal/progress/chart renderers read existing host samples to render colour and geometry. The CQI display range is set to 15 for bar scaling; raw telemetry is not changed. Empty-chart draw substitution is visual only.
- Native range save/reload is observed after the original method; colour binding preserves the user's underlying range data. No network/modem/NV API or carrier-repair algorithm is included.
- Theme's sole added persisted preference is its Data Metrics colour mode; it does not rewrite host account/entitlement/network settings.
- Account, Purchase and Contact strings are used only to choose visual styles and semantic icons/buttons. OutlinedField checks error presence/focus; no password/input content is logged, stored or transmitted.
- TweaksCompat/TweaksColumnPolicy adapt runtime view tags/layout; they do not bundle Tweaks or CC Repair. CC Repair remains an independent GPL-3.0-only project and is not integrated into MIT source.
- Module manifest requests no network/storage permission and declares no exported app component. All distributed Java classes are under com.nsgm3.

## Licences and brand boundaries

Original Theme code and geometric module icon: MIT. Material Symbols and libxposed API: Apache-2.0; API is compile-only. Wrapper: official Gradle licence and bundled notices. Conservative MIT attribution for Tweaks interoperability retained. Google Sans / Flex OFL copies are references only; runtime system font names do not establish the provenance of installed system font binaries. No font file is distributed. Host UI in contextual screenshots is **not** relicensed under MIT.

The project is explicitly independent and unofficial. QTRUN/Google logos are not used as the module's icon or to imply endorsement. Contextual screenshots are limited demonstrations; they do not distribute standalone host image resources. See THIRD_PARTY_NOTICES.md, licenses/ and SCREENSHOT-AUDIT.md.

## Residual rights / terms assessment

| Category | Finding |
|---|---|
| Confirmed infringement / applicable breach | Not established by the available review; not a finding that none could exist. |
| Concrete potential contract risk | Google Play Terms §4 restrict modification and public display subject to stated exceptions/authorization. Whether the actual acquisition channel, accepted contract, runtime Hook activity and contextual demonstration fall within a restriction or exception is unresolved. |
| Unknown legal/contract questions | Complete channel/region EULA, jurisdiction, statutory exceptions and screenshot-display rights. Retained as UNKNOWN; no blanket fair-use or legality claim. |
| Lack of express permission alone | Not itself evidence of infringement, and not evidence of authorization. Previously accepted by the owner as residual uncertainty. |
| Community precedent | h3nnes/nsg-tweaks demonstrates public independent distribution only; it is not QTRUN permission or a legal precedent. |

Original source research checked NSG Notes & Terms and About locally, QTRUN official pages, Google Play terms, official upstream repositories and licences. No screenshot-specific permission or confirmed blanket QTRUN prohibition applicable to this independent UI-only project was established. The evidence set has completeness limits; this does not assert absent clauses cannot exist. Prior evidence is retained privately, without host source/logs or personal paths in this repository.

Sources (reviewed 2026-12-06; no new legal clearance asserted on 2026-12-08):

- QTRUN official site: https://www.qtrun.com/
- Google Play Terms §4: https://play.google.com/intl/en-us_us/about/play-terms/index.html
- libxposed API pinned source: https://github.com/libxposed/api/tree/45e7c5cfe54725b6d828d8b7be65e22ce60c67e4
- Material Symbols: https://github.com/google/material-design-icons/tree/10ecc14790612ca8fd164e3f4ffe9c16fc50d5b7
- Google Fonts reference: https://github.com/google/fonts/tree/4662aa00aa3cbe69de11428b65ead922c2ab9683
- Tweaks precedent/reference: https://github.com/h3nnes/nsg-tweaks/tree/ec871bce7098b18c2bc7c1826014c19bf5ae62fb

## Publication boundaries

Publish only this independent clean Theme repository, v2.0.0-beta.1 prerelease, original signed APK, checksum and source archive. Do not publish the Development repository/history/assets, private signing files, raw logs/captures, system-display diagnostic records, CC Repair or other modules. No build51, system/Modem/NV/root-module changes or new UI features are part of this release.
