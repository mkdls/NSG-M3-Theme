# Beta build and signing record

## 2.0.0-beta.5-dev3 / build55 public preview

- Released APK is the signed, device-tested dev3 rc1 candidate with SHA-256 bf941412adef822a170e04eeefc1e795db620e3c6cd7cc2fcc60ff42817b30f3.
- Package com.nsgm3, versionName 2.0.0-beta.5-dev3, versionCode 55.
- Application and Gradle build inputs are from commit 0fe1b66. Publication adds release documentation and the source manifest.
- Existing signing identity and lineage were retained. The published APK is copied from the verified candidate.
- Offline strict-dependency build and palette regressions passed. Targeted inner-display testing covered Default to Ocean Blue and back within one process, settings-summary refresh, the existing main Activity, and LTE CA Matrix DL/UL bottom rows.
- Outer display, comprehensive six-scheme coverage, Replay-state preservation during colour selection and long-term stability remain pending. Android system-colour overlay changes retain the documented restart workflow.

## 2.0.0-beta.5-dev2 / build55 public preview

- Unchanged, previously signed rc2 APK: `NSG-M3-Theme-2.0.0-beta.5-dev2.apk`. No publication rebuild or re-signing.
- SHA-256: `5619bec20585c6927d8ec5db256def62c21851986b429fef96565fa7e67f9497`.
- APK source revision: `41eb4a101cdd4d5097f7c4d9e5712619adf824e7`; its application tree is `910dc572c689e8d00a7c3447cc257ee431c83a73`. The public release commit contains the same app and Gradle build inputs. Documentation is updated separately; the original private development history is not published.
- Source runtime inputs retain the exact 4.8.18 / 4081830 gate, preflight and hook rollback. The public source contains complete Theme implementation, build configuration, wrapper and required notices.
- JDK21 / existing Gradle cache / offline / strict dependency verification build passed. This is not an empty dependency-cache test or a full APK reproducible-build claim.
- APK v3 verification and installed-pull hash passed; existing signer SHA-256 `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429` and upgrade lineage retained.
- Targeted Pixel Signaling UI checks: complete search outline and action bounds, match navigation/wrap, case-sensitive state/count and native detail previous/next on the inner and simulated outer displays. No long-duration or complete six-palette retest.
- Wider 4.8.18 pages/devices, very large search-result counts and standalone coexistence combinations remain pending. Earlier 4.8.17 results retain their original host/platform scope. No full new audit is claimed.
- Release source is consolidated from Theme-only changes so unrelated private module notes are not included in public history. No private replay, diagnostics, test images, host APK/source or signing material is uploaded.

---


Final review: **2026-12-08 (Asia/Hong_Kong)**. Candidate **2.0.0-beta.1, versionCode 50**. The distributed APK is the previously signed build50, unchanged; verification builds are not new releases and are not signed or uploaded as replacement APKs.

## Independent source rebuild

A new directory was populated using only the clean repository's tracked files, without its build caches, local.properties, signing inputs, host APK/decompiled source or private workspace files. Build prerequisites are external JDK, Android SDK and Maven dependencies; no NSG binary is needed.

`gradlew.bat --no-daemon :app:assembleRelease :app:lintRelease` passed with **JDK 17**. A clean rebuild also passed with the original **JDK 21.0.13.1+2**, Gradle 8.13, AGP 8.13.1, SDK 36.1 and Build Tools 36.0.0. Dependency caches may be used; this is not a claim of an empty-cache network test. The existing GitHub Actions workflow previously built and linted this project successfully; final release commit CI is checked again before publication.

Fresh lint: **0 errors/fatal, 7 warnings**: four resource-name lookups needed for host compatibility, backup-rule recommendation, target-SDK freshness and newer Gradle availability. Original build50 lint had five warnings; two new advisory findings do not indicate source changes. No warnings were suppressed and no target/toolchain update was made solely for publication.

JDK 25 failed against the pinned build tooling. README now recommends JDK 17; JDK 21 is also tested. A statement that arbitrary JDK 17+ versions work would be too broad.

## Source / APK correspondence

The original-toolchain rebuild defines the same 95 Theme classes. Its **classes.dex is byte-identical** to the signed build50. All **22 APK ZIP entries** have the same names; compiled manifest/resources/icon are byte-identical. Six text entries differ only by CRLF/LF: the three Xposed metadata files, two reference font licences and bundled third-party notices. After newline normalization every ZIP payload entry matches. See [machine-readable comparison](docs/REBUILD-VERIFICATION.json).

Signed APK byte-for-byte reproduction is not claimed: signing block, ZIP layout and timestamps are distinct from content correspondence. JDK 17 compilation succeeds but produces a different DEX from JDK 21. Use the recorded JDK 21 toolchain when comparing release DEX output.

## APK and signer

- Release filename: `NSG-M3-Theme-2.0.0-beta.1.apk`.
- SHA-256: `d4d974ef846895b57601f07329c6aef73278fa787be97bceabae59d3bf51f894`.
- Package: `com.nsgm3`; versionCode 50; versionName 2.0.0-beta.1; minSdk 29; targetSdk 36.
- apksigner verification: **PASS**, APK v3, one RSA-3072 signer.
- Certificate SHA-256: `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429`.
- Existing release certificate / v3 upgrade lineage retained. No key or password is in the repository or CI.
- 95 DEX class definitions, all `com.nsgm3`; no host, libxposed API or Tweaks implementation classes.
- No embedded APK, native library, font binary, database, keystore or private key; licence notices are bundled under assets/licenses/.

## Device scope

On **2026-12-06**, the existing build50 APK was installed as an upgrade and its version, module loading, startup, Main and Settings were checked on Pixel 9 Pro Fold outer display / NSG 4.8.15 (4081530). Selected SA/NRDC/EN-DC Replay rendering was captured with NSG Tweaks 12.0 and CC Repair 1.1.18 enabled; their states were restored to the pre-capture baseline. These are limited observations, not a full Replay/carrier, inner-screen, cross-device or accessibility regression PASS.

No new handset or system configuration test was performed for the 2026-12-08 publication audit. The separate system-display investigation is paused at the owner's instruction and is not represented as a completed Theme regression or a diagnosed Theme defect.


## Build51 offline candidate — 2026-12-08

This section supplements the preserved build50 record above. It does not replace the public Beta 1 APK or claim device acceptance.

- Candidate versionName `2.0.0-beta.2`, versionCode `51`; local fix branch `fix/build51-audit-hardening` based on `724aa9f753d47878758413d0aeccea6daa1d1288`.
- Two separate source copies and initially empty `GRADLE_USER_HOME` directories: JDK 17.0.21.1+2 and JDK 21.0.13.1+2. Both `assembleRelease` and `lintRelease` passed under strict dependency verification; 50 tasks executed in each. Android SDK 36.1 / Build Tools 36.0.0 were preinstalled, not freshly provisioned.
- Both JDKs passed 20 core and 19 motion/contract checks. These use JVM framework doubles, not Android rendering or LSPosed delivery.
- Lint: 0 errors/fatal, 7 warnings (four resource identifier compatibility lookups, target-SDK freshness, newer AGP availability, backup-rule recommendation). No warning suppression or unrelated dependency upgrade.
- The initial empty-cache attempts correctly rejected two missing metadata checksums. Those bytes were checked at official and mirror endpoints before adding pins; subsequent completely empty-cache runs passed. The final verification list contains 496 artifacts.
- Candidate signing uses the existing RSA-3072 APK v3 signer and upgrade lineage. No signing credential is present in the repository or CI. APK metadata and signature were independently read back.
- All 58 final application/build inputs matched the JDK 21 source copy before signing. The signed candidate and its clean unsigned input have identical 22 ZIP payload entries; all 132 DEX class definitions are Theme classes. No host/API/Tweaks/CC Repair implementation class is packaged. Manifest adds no permissions.
- Candidate APK SHA-256: `3a07e77c863072a9376fa53902a715b21591c3b8b024295d4d19df7256da2652`.
- Signer certificate SHA-256: `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429`.
- `classes.dex` SHA-256: `720e8804d17d06cc2357cc3c553f2bea28571876f1015893f1011d9e31e15ab4`.
- Signing block, timestamps and ZIP byte layout are not covered by the payload equality claim. Whole signed APK byte reproducibility is not claimed.
- All build51 handset tests remain **PENDING_DEVICE_TEST**. No ADB command or system-setting change was performed in this offline phase. See [device checklist](docs/BUILD51-DEVICE-CHECKLIST.md), [repair review](docs/BUILD51-REVIEW.md) and [dependency evidence](DEPENDENCY-VERIFICATION.md).

A further JDK 21 `clean assembleRelease lintRelease` with strict verification passed using the already populated verified cache. Its DEX and all 22 ZIP payload entries matched the first clean JDK 21 output and signed candidate. The two unsigned APK files were also byte-identical in this repeat; full signed byte reproducibility is not claimed. JDK 17 DEX differs from JDK 21, consistent with the build50 toolchain distinction. Final standalone suites on both JDKs also passed 10,006 popup cleanup assertions using API doubles; no application inputs changed after the clean builds.

The final delivered candidate was rebuilt and signed from `git archive` of source commit `b9eaf083346af34516279b15018e611d082b7aa2`, with exact canonical Git file bytes. This extra strict assemble/lint and all three test suites passed. Compared with the earlier working-tree candidate, DEX is identical; only text ZIP entries differ by CRLF/LF and all normalized payloads match. The final hash above supersedes the private intermediate APK. Later documentation-only commits do not alter those application/build inputs.


## build51 rc3 navigation-resource candidate — 2026-12-09

A device Replay regression reproduced native fallback on Settings/Main Activity transitions in rc2. The candidate validates module animation resources through libxposed's module ApplicationInfo instead of a host package-name query. No host package identity or query visibility is changed. Module identity is checked and copied; the existing Activity-scoped ThreadLocal bridge, nested restoration and failure fallback remain.

JDK 21 release assembly passed with strict dependency verification. Core regressions passed: 20 safety, 18 host profile, 22 motion contract, and 10,006 popup cleanup checks. These framework-double tests are not device rendering or heap acceptance. Added cases reject a foreign module identity, preserve native overrides without an identity, and succeed with an immutable copied module identity while package-name lookup is denied.

The signed rc2 remains the rollback baseline. The next signed candidate retains versionCode 51 / 2.0.0-beta.2 and is distinguished by its rc3 filename, source commit and checksum. Device verification and private replay evidence are recorded separately; this does not declare a published Beta 2 or full regression completion.

## Beta 2 publication — 2026-12-09

Published binary inputs remain source commit `73459ec8b75b0e1b7c59d530384646bc53d3e346`; subsequent publication changes are documentation-only. The saved source archive was compared byte-for-byte to that commit. The unchanged signed rc3 APK is released as `NSG-M3-Theme-2.0.0-beta.2.apk`, SHA-256 `7465023fd4d8a9466166ed57622022375e0ef8e57cf34cb6a144c55190fff907`; DEX SHA-256 `52fdf3dde6c7e5c1306cd4082472c73102b2e19480ca06b938222ed0904d1ec1`. APK v3 signature verifies with the existing RSA-3072 release signer. No rebuild or repeat full audit was performed for publication. Limited rc3 Settings-return and Replay coexistence checks do not establish full regression, long-term stability or leak-free operation.


## Beta 3 / build52 publication preparation — 2026-12-10

- Version: `2.0.0-beta.3`, versionCode `52`. Accepted implementation: palettes rc2, commit `42fd30e73d14db6c5fff17b6fbbdbfe49baee013`. Build source: `14f66e8543f34562def11578db3ccba452afaa9f`. The only build-input change is the formal version name; no Java or resource implementation changes. Subsequent publication-document commits do not change this APK.
- Necessary release rebuild: JDK 21.0.13.1+2, existing Gradle cache, offline `:app:assembleRelease`, strict dependency verification; successful. No fresh-cache, double-JDK, long-run or full audit rerun is claimed.
- Signed APK: `NSG-M3-Theme-2.0.0-beta.3.apk`; SHA-256 `e5251a6b73cac3faf3e00f29a363d0ed1195966f9592978d113091768aa2887f`. Release signer SHA-256 `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429` matches the accepted rc2 identity. Signature verification and version checks passed.
- Compared with signed rc2: DEX and every other ZIP entry payload are identical; only `AndroidManifest.xml` differs. Signed/unsigned payloads also match. This is content correspondence, not a claim of full APK reproducibility.
- Upgrade installation and installed-file SHA-256 verification passed on Pixel 9 Pro Fold / NSG 4.8.17. NSG process and Activity started with no fatal exception in the bounded process log. After the user unlocked the device, foreground launch and Theme rendering were visually confirmed on LTE Cell Table. The initial lockscreen-only dump was a test precondition, not an application failure. No repeated palette regression was run. Original module preferences/system palette remain unchanged, no device-state override remains.
- Existing rc2 six-colour acceptance is retained without repeating it. Native Replay configuration loss, restart-to-apply colours, unverified long-term/all-device coverage and the deferred ah0/kf0 path remain documented. No push, tag or GitHub Release has been created. Historical APKs and releases are preserved.


## Beta 4 / build53 publication preparation — 2026-12-11

- Accepted implementation: forcing rc2, commit `183742e5bb98651ca8b3cfc6bff8ed9d77d1c0c9`. Build source: `a06e0b50a9d7f71ea5b940a91b7084a3864764d3`. The only build-input change after acceptance is `versionName` from `2.0.0-beta.4-dev1` to `2.0.0-beta.4`; versionCode remains `53`.
- One JDK 21 release assembly with the existing Gradle cache, offline mode and strict dependency verification succeeded, including release lint tasks. No fresh-cache, double-JDK, long-run or full audit rerun is claimed.
- Signed APK: `NSG-M3-Theme-2.0.0-beta.4.apk`; SHA-256 `1d3b7e72bec74e343fc4a66955815061c1e68df71b8a7910c0bc187f5c5d7439`. Release signer SHA-256 `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429` matches rc2. Signature and version verification passed.
- DEX is byte-identical to accepted rc2 (SHA-256 `cf71c32864d1ef6ad136a53b91b79a93266accd8edb30a40ce9c269aedcc4efc`). Every ZIP entry payload is identical except `AndroidManifest.xml` (formal version name) and `META-INF/version-control-info.textproto` (only the source Commit hash). Signed/unsigned payload equality also passed. This establishes content correspondence, not full APK reproducibility.
- Targeted rc2 checks: Pixel 9 Pro Fold NR-NSA Dual Connectivity extra text with Tweaks v12.1, NR-DC Replay CC Repair rows, Settings and Shannon Forcing root; Xiaomi 12 Qualcomm Forcing initial view, recycling, subpage return, multi-select colour/cancel and Settings. These are UI checks, not modem-control acceptance. Existing palette/model evidence was reused.
- Final version-only APK upgrade installation, installed-file hash, NSG foreground launch and Forcing rendering passed on Xiaomi 12; its bounded current-process log had no fatal exception. Original module flags/scopes/preferences were restored; DecodeRepair remains unchanged. No global settings or forcing commands were changed.
- MediaTek/HiSilicon remain static/model coverage with pending device validation, including unresolved deeper dynamic dialogs. Restart-to-apply colours, native Replay configuration loss and unverified long-term/all-device coverage remain limitations. Private diagnostics and test models are excluded from the Theme repository. No push, tag or public Release was created during preparation. Subsequent documentation-only commits do not change APK inputs.


## Beta 4 / build53 shared Forcing motion follow-up — 2026-12-11

- Private animation candidate: `NSG-M3-Theme-2.0.0-beta.4-build53-forcing-motion-rc3.apk`; version `2.0.0-beta.4`, code `53`; build source `276e153f7c2b9ef9407361d6e67ff99913a9c957`. The previous final-version APK remains preserved. No public Release was changed.
- SHA-256 `00621ba77755fdfeb8e8c3b80bfed8935293f03e2869ee250393fd63700ae925`; signer SHA-256 `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429` matches the existing identity. Signature, version, signed/unsigned ZIP payload equality and installed-file hash passed. DEX intentionally changes for this fix; no equivalence to rc2 or full APK reproducibility is claimed.
- Minimal change: permit exact SettingsActivity and ForcingActivity native preference transactions, with exact callback preflight/deoptimization. Existing native effects are retained; native back-stack operations own push/pop. The existing 260 ms base duration, easing, transition-scale handling and lifecycle cleanup are reused. No new frame listeners, persistent callbacks, permissions, modem commands or host code/resources are added.
- Offline JDK21 release assembly with strict dependency verification and the existing cache passed. The 28 targeted framework-double motion checks passed, including route isolation, cancellation, detach/reattach, stale completion, activity destruction, scale 0/0.5 and weak retention contracts. These are not device memory-leak proofs.
- Xiaomi12 / NSG4.8.17 targeted UI: NR Cell Lock and NR ARFCN Lock push/pop, system and toolbar back, Misc entry/return, selection/input explicit Cancel, overflow, Settings/Display and rapid navigation recovery checked. Short recordings show direct swaps before the fix and intermediate slide frames after it. Sampling at approximately 67 ms found no uniform blank frame in the sampled content region; it cannot rule out shorter flashes. Original scopes, flags and theme preferences were verified unchanged; DecodeRepair was not replaced or altered. No Apply/Clear/Reset was executed.
- MediaTek Channel and HiSilicon NR Cell isolated real-AndroidX model push/pop callbacks each used the same 260 ms animation implementation. Status remains MOCK_UI_TEST / PENDING_DEVICE_TEST, not execution of the obfuscated host transaction hook. Deeper platform-specific dialogs and unsafe action flows remain untested. No full six-palette, long-run or full audit rerun.


## Beta 4 / build53 UI and motion coverage follow-up — 2026-12-11

- Private rc4 build source `a663c724185e7af0c933280cde4c2b511304ac75`; version `2.0.0-beta.4`, code `53`. APK SHA-256 `5da70d91d997edc165a508c73d44009d8905365903e9b9407d421b502d5ee8f9`. Signature identity remains `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429`; signature, badging, signed/unsigned ZIP payload equality and installed-file hash verified. JDK21 existing-cache offline release assembly retained strict dependency verification. No full APK reproducibility claim.
- Multiple-choice rows use transient feedback and stateful palette checkboxes without persistent selected cards. Forcing console styling excludes choice dialogs; the style marker distinguishes parent choice mode. Dim unchecked outlines use a palette foreground fallback. Single-choice and grouped Preference backgrounds are retained. No new persistent listener registry or control events.
- The throughput chart branch now uses the existing exact-host profile mapping. Native data and series colours are unchanged. The 26 targeted profile checks passed; unchanged rc3 motion tests and device recordings are reused.
- Xiaomi12 native four-palette selection, Invert, Cancel and scrolling checks passed on the same selection implementation. Settings/Display and NRDC Replay SA throughput-chart rendering were sampled before the final outline-only adjustment. Final binary installation, Default dialog, cancellation and installed hash were checked again. Four updated isolated AndroidX models verified checkbox colours, >=3:1 unchecked outline contrast, identical selected/unselected backgrounds and geometry, and retained disabled selection. Models do not establish MediaTek/HiSilicon device compatibility.
- A static PurchaseActivity navigation allowlist difference remains unconfirmed; payment workflows were not expanded. Deep dynamic UI, TalkBack/keyboard, other devices/frameworks and long-run retention are not fully verified. Native tab/drawer behaviour and high-frequency data updates retain their existing animation policy. No modem actions, global settings, other modules or public releases were changed. Later documentation-only commits do not alter APK inputs.


## Beta 4 / build53 feature freeze — 2026-12-12

- Accepted rc4 is frozen. No production source, build configuration, version, signing or Theme binary changes were made during this final review. Build source remains `a663c724185e7af0c933280cde4c2b511304ac75`; the formal filename `NSG-M3-Theme-2.0.0-beta.4.apk` is a byte-for-byte copy of the accepted rc4. SHA-256 `5da70d91d997edc165a508c73d44009d8905365903e9b9407d421b502d5ee8f9`; existing signature/version verification and installed-file hash evidence retained.
- Reused four-palette native multi-choice selection, Invert, Cancel, recycling and disabled-model evidence, plus unchanged rc3 motion checks. Existing long-list hierarchies confirmed fixed, non-overlapping title/list/button geometry during scrolling. Additional Xiaomi12 single-choice dialog, two open/cancel cycles and one subpage/system-back visual checks passed without executing Forcing actions.
- Private AMOLED Black and System Dynamic AndroidX models additionally checked single-choice exclusivity, Switch native state/disabled retention, idempotent drawable binding and control-animation duration/cancellation. Static review found no new duplicate attach registrations, unbounded callbacks or strong View/Activity ownership in the changed control code. These are targeted checks, not heap-retention or zero-leak proof.
- The coverage audit has no remaining confirmed defect awaiting repair; unresolved dynamic routes remain unverified. MediaTek/HiSilicon physical devices, deeper dialogs/accessibility, other frameworks/devices and long-term stability remain limitations. README, changelog and bilingual release notes now describe the frozen binary. Publication requires maintainer confirmation; no push, tag or public Release was made.
