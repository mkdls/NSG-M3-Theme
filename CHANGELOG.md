# Changelog

## Unreleased — 2.0.0-beta.2 candidate, build51

- Validate Activity animation resources using the framework-supplied module identity, avoiding host package-visibility filtering while retaining scoped bridging and native fallback.

- Target NSG 4.8.17 (4081730) only. Earlier hosts are rejected; historical releases remain available for rollback. No UI redesign.

- Gate native-member hooks on exact supported host versions and per-feature structural preflight; roll back failed hook groups before callbacks activate.
- Remove animation registry ownership cycles, isolate stale completion/cancel callbacks, and clean up View/Activity lifecycle paths.
- Limit animation resource bridging to the exact requesting Activity and restore nested requests; preserve native overrides when resource/API setup fails.
- Drain dead metric-label registrations during binding without scanning the full collection on every data update.
- Add independently checked SHA-256 dependency verification, strict CI verification and dependency-free offline safety regressions.
- Align the minimum libxposed API declaration with the existing API 102 requirement.
- No intended visual redesign, network/measurement logic change or paid-feature change. Device regression is **PENDING_DEVICE_TEST**; this candidate is not a published Beta 2 release.

## 2.0.0-beta.1 — preparation, build50

- Based on preserved build49. No UI-hook or telemetry logic changes.
- Independent source-only snapshot; private Git history, internal reports and old media excluded.
- Exact third-party provenance, self-contained APK notices and original module icon.
- MIT scope clarified; Google Sans/Flex official OFL references distinguished from installed system fonts.
- Security/reporting guidance, bilingual Beta scope, fixed Actions commits and clean-build record.
- **Private preview:** general Beta publication authorized; selected real build50 screenshots and six Before/After comparisons await owner review. Original abstract illustrations withdrawn. Limited build50 device checks completed; no full-app, inner-screen or full Replay PASS.

## Build49 visual baseline

Unified dialog surface, outlined native fields, semantic buttons, primary links and preference icon resolution. Build48 switch/popup fixes and build46 horizontal navigation retained. Original build49 APK and source are preserved privately.
