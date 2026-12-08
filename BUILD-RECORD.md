# Beta build and signing record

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
