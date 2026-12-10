# Selected screenshot assessment — build50

Review date: **2026-12-06 (Asia/Hong_Kong)**. Scope: selected real screenshots and their compositions in `docs/screenshots/`, enumerated with hashes in [the manifest](docs/SCREENSHOT-MANIFEST.json). This addendum supersedes earlier plans to exclude host screenshots or use conceptual illustrations. It does not repeat or extend the completed code/APK audit.

## Evidence and processing

PASS — Installed reviewed build50 APK; recorded package version 50 / 2.0.0-beta.1 and observed Theme styling in Main and Settings. APK bytes were not rebuilt or modified. SHA-256: `d4d974ef846895b57601f07329c6aef73278fa787be97bceabae59d3bf51f894`.

PASS — Raw captures and source-to-output mappings stay private. Selected PNGs were freshly encoded as RGB, cropped and resized with no EXIF/text metadata. Opaque grey rectangles redact sensitive fields rather than invent replacement data. Status-bar notifications and system navigation were cropped out. No field logs, map, session or file-picker screenshots are included. Signal values, native signal RGB, bandwidths, throughput and missing values were not replaced.

PASS — Before/After means Theme disabled/enabled only. NSG Tweaks 12.0 and CC Repair 1.1.18 remain enabled; other module states are unchanged. SA Cell Table uses a matching Replay endpoint. Settings comparisons retain native values. This does not claim a pure-stock NSG baseline or full compatibility certification.

## Image-by-image purpose and privacy review

| Selected files (all under docs/screenshots/) | Necessary demonstration | Privacy processing / result | Display rights |
|---|---|---|---|
| sa-table.png, sa-table-before.png, compare-sa-table.png | Compact telemetry, surfaces and type; matched SA Replay | Log filename, PCI, TAC, cell identity and Service ID redacted; signals retained. PASS for selected pixels. | UNKNOWN |
| sa-config.png | NR-SA configuration presentation | Log name, Service ID, PCI, TAC, cell/gNB IDs, TMSI, AMF and internal network addresses redacted. PASS for selected pixels. | UNKNOWN |
| endc-metrics.png | n257 multirow telemetry layout in Replay | Log name, Service ID and PCI suffixes redacted; real dashes/asterisks retained. PASS for selected pixels. | UNKNOWN |
| nrdc-metrics.png | FR1/FR2 rows in NRDC log, correctly titled SA Data Metrics | Log name, Service ID and PCI suffixes redacted; placeholders retained. PASS for selected pixels. | UNKNOWN |
| settings.png, settings-before.png, compare-settings.png | Expressive segmented preferences and tonal icons | Service ID summary redacted. PASS for selected pixels. | UNKNOWN |
| account.png, account-before.png, compare-account.png | Unified dialog, outlined native inputs and buttons | Fields empty; exposed Service ID fragment behind native dialog redacted. No credentials entered or submitted. PASS for selected pixels. | UNKNOWN |
| display.png, mapping.png, ranges.png and corresponding -before / compare- files; storage.png | Shared rows, switches, range RGB and layout | No selected personal values, map position or account content; original range values/colours retained. PASS for selected pixels. | UNKNOWN |
| drawer.png, overflow.png | Native menu actions with Theme surfaces over Main | Visible network identities and Service ID redacted; no database operation executed. PASS for selected pixels. | UNKNOWN |
| showcase.png | Four representative screens on README | Composition solely from the reviewed redacted files above. PASS for selected pixels. | UNKNOWN |

Privacy PASS means the listed selected pixels and metadata were reviewed; it is not a mathematical guarantee against all contextual location inference. Public captures retain radio band/ARFCN and measurements for their necessary engineering demonstration, with no map or precise location. Do not publish raw originals.

## Remaining rights / terms assessment

**UNKNOWN — no screenshot-specific permission established.** Network Signal Guru's original UI, wording and any in-context assets retain their respective owners' rights. A user-owned device and a module's MIT licence do not grant all host display rights. No standalone host image/logo/resource was extracted for distribution. The contextual captures demonstrate the visual interoperability and do not imply QTRUN or Google endorsement.

**Concrete but applicability unresolved contract risk.** [Google Play Terms of Service, section 4](https://play.google.com/intl/en-us_us/about/play-terms/index.html), page dated November 17, 2026 and checked December 6, 2026, restrict public display subject to its non-infringing/other-rights exception or express authorization. Applicable provider EULA, acquisition channel, accepted terms, jurisdiction and the exception's application to these demonstrations remain unconfirmed. This is not a finding of an established breach, nor an automatic fair-use conclusion. The existing NSG Notes & Terms review did not establish specific permission or a screenshot-specific blanket prohibition; its completeness remains limited.

**No confirmed infringement finding from the selected review.** Absence of express permission is recorded separately from evidence of infringement. Other public NSG modules are community precedent only, not authorization. Attribution, redaction and noncommercial context reduce some concerns but do not replace permission or legal analysis.

**Release decision updated 2026-12-08.** The owner instructed publication after renewed audit. The selected set was rechecked for opaque privacy redactions, exact image hashes, Before/After labels and zero metadata. The prior owner-review publication gate is superseded. Display rights and contract applicability remain **UNKNOWN**, not a legal PASS or confirmed infringement. Retain the rights/contact process and suspend affected images if a substantiated claim or applicable prohibition is identified. This report is not legal advice or rights-holder clearance.

## Attribution and licence boundary

Original Theme code: MIT. Third-party resources: their own licences in THIRD_PARTY_NOTICES.md and licenses/. Host UI captured in screenshots: rights retained by its respective owners; not offered as MIT assets. No NSG APK, raw logs, CC Repair source or other modules are included. See [rights/contact procedure](RIGHTS-AND-CONTACT.md).


## Build52 palette comparison addendum — 2026-12-10

Two real-device comparison sheets were selected from the accepted palettes rc2 captures; hashes and dimensions are recorded in [the palette manifest](docs/PALETTE-SCREENSHOT-MANIFEST.json). Both sheets were visually reviewed for publication preparation: Service IDs are masked, status areas cropped, no account/device serial/private filesystem path is visible, and no EXIF/text metadata is included. The images contain recorded network values and no field logs or proprietary standalone image resources. Raw captures and test evidence remain private.

Use is limited to showing the Theme colour schemes with explicit host ownership and companion-module attribution. Existing unresolved contractual/display-rights qualifications remain applicable; this preparation does not claim a new permission grant or legal clearance. The build50 assessments and Before/After evidence above remain historical and are not relabelled as build52.
