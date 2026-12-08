# Dependency integrity — build51 candidate

Reviewed 2026-12-08. No dependency version was upgraded. `gradle/verification-metadata.xml` pins SHA-256 for 496 artifact files: direct and transitive libraries, plugin/build tools, POMs, Gradle module metadata, and Windows/Linux AAPT2 classifiers. Metadata verification is enabled; CI explicitly uses strict verification. The Gradle 8.13 distribution checksum, fixed Actions commits and read-only CI permissions remain in place. Signing inputs are absent from CI.

## How the pins were accepted

Each pin was checked against the actual resolved bytes, then independently against an official repository and the separately operated Aliyun mirror. Official evidence was a published SHA-256, or a fresh official download corroborated by its published SHA-1; the accepted pin is always SHA-256. Mirror evidence was its SHA-256 or a separate download hashed locally. Mirror agreement reduces single-endpoint risk but is not independent publisher attestation: a mirror can reproduce an upstream compromise.

A fresh-cache resolution discovered two additional metadata files absent from the older cache: Guava parent 33.3.1-jre POM and JUnit BOM 5.10.2 Gradle module metadata. Both were independently downloaded and checked before adding their pins. Missing verification failed the build; verification was never disabled to accept them.

Machine-readable coordinates, URLs, hashes and signature results are in [docs/DEPENDENCY-CHECKS.json](docs/DEPENDENCY-CHECKS.json). No local cache paths, credentials or signing inputs appear there.

## Additional PGP check and limits

Detached signatures were available for 471 of the 496 files. Using PGPy 0.6.0 as a private audit tool, 457 verified under its key policy; 12 additional signatures had valid cryptographic signatures but expired signing keys at audit time (Tink, Dagger, j2objc annotations, jose4j and JetBrains annotations). Two parent POMs (`net.java:jvnet-parent:3`, `org.sonatype.oss:oss-parent:9`) had signatures but no retrievable key. The remaining 25 files had no published signature found. No checked signature had a cryptographic content mismatch.

Key material came from keys.openpgp.org and/or keyserver.ubuntu.com; available fingerprints were compared. Keyserver consistency and cryptographic validity do not prove publisher identity. Expired-key results are explicitly retained as warnings, not full signature-policy passes. No blanket trusted-key or ignored-artifact rule was added.

Gradle enforces the independently reviewed SHA-256 pins; `verify-signatures` is false. The supplemental signature examination is evidence, not a claim that Gradle enforces PGP or that every publisher identity has been independently authenticated. PGP audit tools are not application or build dependencies.

## Rechecking a change

1. Run `./gradlew --no-daemon --dependency-verification=strict :app:assembleRelease :app:lintRelease` with a fresh `GRADLE_USER_HOME` and a provisioned Android SDK.
2. Treat every new artifact or changed checksum as a review event. Compare official downloads, independent evidence and available signatures before editing pins. Do not accept generated checksums without review.
3. Run `python3 tests/run-core-tests.py` with JDK 17 or 21.
4. Preserve failures and source/build receipts privately; publish only sanitized evidence.

The local clean-build record is in [BUILD-RECORD.md](BUILD-RECORD.md). The Linux AAPT2 artifact is pinned and independently checked, but this Windows offline run is not a Linux GitHub Actions execution. Android SDK Manager packages and the preinstalled JDK are external toolchain prerequisites outside Gradle artifact verification; the Wrapper JAR remains covered by its earlier recorded provenance, not this Maven metadata file.
