# Beta build and signing record

Review date: 2026-12-06 (Asia/Hong_Kong). Candidate **2.0.0-beta.1, versionCode 50**, based on build49.

## Source and build

Independent staging directory, no .git history, host binary/decompiled source, local.properties, signing material, raw device logs or private modules. A fresh project build directory was used with externally installed JDK 21.0.13.1+2, SDK platform 36.1 / Build Tools 36.0.0, Gradle 8.13, AGP 8.13.1 and compile-only libxposed API 102.0.0. The host and prior private workspace are not build inputs. Existing global Gradle dependency cache was used: **offline build passed**, not a clean-network dependency-download test.

Command: `gradlew.bat --offline --no-daemon :app:assembleRelease :app:lintRelease`.
Result: **BUILD SUCCESSFUL**; 0 errors, 5 warnings. Four warnings concern necessary resource-name lookup; one concerns the existing backup-rule recommendation. No warning suppression was added. GitHub Actions is prepared with fixed commit pins; the new workflow has **not** run on GitHub.

`releaseRuntimeClasspath`: **No dependencies**. The compile-only libxposed API is not packaged. Build tooling dependency coordinates are listed in docs/BUILD-DEPENDENCIES.txt; these externally resolved tools are not distributed as module runtime libraries.

The only Java text delta from build49 is an attribution/modification comment in MaterialSymbols.java. Normalized Java comparison excluding comments/whitespace found zero behaviour changes. Changes are version metadata, original module vector icon, complete notices and packaging (including removal of blanket META-INF notice exclusions). Generated R.drawable accounts for the additional generated class. No UI, Menu, CC Repair, Tweaks, account, payment, network or telemetry logic was modified.

## APK and signer

- File: `NSG-M3-Theme-2.0.0-beta.1-build50.apk`
- SHA-256: `d4d974ef846895b57601f07329c6aef73278fa787be97bceabae59d3bf51f894`
- Package: `com.nsgm3`; minSdk 29; targetSdk 36.
- APK v3 signature verified; one signer; RSA 3072.
- Signer certificate SHA-256: `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429`.
- Existing release certificate and development-to-release v3 lineage retained; key/password remain outside the source tree and CI.
- 95 DEX definitions, all under com.nsgm3; no host/API/Tweaks implementation classes.
- No font, .so, embedded APK, database or private-key payload.
- Full notice/licence files included under assets/licenses/.

The candidate was signed and inspected but **not installed in this audit round**; the phone remains on build49. Build49 visual results are inherited scope/evidence, not new build50 device PASS. No byte-identical signed reproducibility or publisher clearance is asserted.
