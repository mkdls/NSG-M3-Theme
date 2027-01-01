# Changelog

## 2.0.0-beta.5-dev3

- Apply a selected theme colour scheme to existing views immediately.
- Refresh palette-dependent backgrounds, text, icons and controls.
- Add card-edge spacing to supported CA Matrix grids.
- Keep versionCode 55 and distribute the verified dev3 candidate.
- Targeted validation covers Pixel 9 Pro Fold inner-display colour selection and LTE CA Matrix DL/UL. Broader rendering and Replay acceptance remain pending.


## 2.0.0-beta.5-dev2 — build55 (public preview)

- Target NSG 4.8.18 / 4081830 with exact version and structural checks.
- Fix clipped Search…, Aa, match count and search navigation controls, including reparented detail panels.
- Style Signaling rows before wrap-content measurement; retain native rows if optional styling fails.
- Preserve six palettes, data colours and native actions. Pixel inner/simulated-outer Signaling checks passed; broader device/page coverage remains pending.

## 2.0.0-beta.4 — build53

- Restore the mapped 4.8.17 throughput chart styling path.
- Simplify multiple-choice dialogs with palette-coloured checkboxes, readable unchecked outlines and transient feedback; preserve native selection and keep single-choice styling separate.

- Apply the existing Material 3 Fragment animations to shared Forcing subpage push/pop navigation; preserve native effects and system transition scaling.

- Keep Preference group backgrounds, outer margins, corners and navigation arrows consistent after attachment, recycling and subpage return.
- Improve Shannon Forcing list styling for wrapped contexts and recycled rows.
- Tint multi-select indicators from the selected palette.
- Use the NSG 4.8.17 mapped grid type for additional Dual Connectivity text styling.
- Retain six palettes and native signal/data colours. Qualcomm and Shannon have targeted device checks; MediaTek and HiSilicon remain pending device validation.


## 2.0.0-beta.3 — build52

- Add six selectable colour schemes: Default, Green, AMOLED Black, Ocean Blue, Amber and System Dynamic.
- Add Android 12+ Material You dynamic colours with Default fallback. Restart NSG to apply colour changes.
- Preserve native signal, Customize Ranges and chart colours.
- Improve palette consistency across screen configurations and visual coexistence with CC Repair and NSG Tweaks.
- Keep NSG 4.8.17 (4081730) as the supported host. Native Replay data may require reloading after display configuration changes.

## 2.0.0-beta.2 — 2026-12-09, build51

- Validate Activity animation resources using the framework-supplied module identity, avoiding host package-visibility filtering while retaining scoped bridging and native fallback.

- Target NSG 4.8.17 (4081730) only. Earlier hosts are rejected; historical releases remain available for rollback. No UI redesign.

- Gate native-member hooks on exact supported host versions and per-feature structural preflight; roll back failed hook groups before callbacks activate.
- Remove animation registry ownership cycles, isolate stale completion/cancel callbacks, and clean up View/Activity lifecycle paths.
- Limit animation resource bridging to the exact requesting Activity and restore nested requests; preserve native overrides when resource/API setup fails.
- Drain dead metric-label registrations during binding without scanning the full collection on every data update.
- Add independently checked SHA-256 dependency verification, strict CI verification and dependency-free offline safety regressions.
- Align the minimum libxposed API declaration with the existing API 102 requirement.
- Fix the Settings-to-Main crossfade fallback while retaining horizontal navigation.
- No intended visual redesign, network/measurement logic change or paid-feature change. Limited device checks completed; full regression, rc3 long-term stability, memory retention and physical fold testing remain incomplete.

## 2.0.0-beta.1 — preparation, build50

- Based on preserved build49. No UI-hook or telemetry logic changes.
- Independent source-only snapshot; private Git history, internal reports and old media excluded.
- Exact third-party provenance, self-contained APK notices and original module icon.
- MIT scope clarified; Google Sans/Flex official OFL references distinguished from installed system fonts.
- Security/reporting guidance, bilingual Beta scope, fixed Actions commits and clean-build record.
- **Private preview:** general Beta publication authorized; selected real build50 screenshots and six Before/After comparisons await owner review. Original abstract illustrations withdrawn. Limited build50 device checks completed; no full-app, inner-screen or full Replay PASS.

## Build49 visual baseline

Unified dialog surface, outlined native fields, semantic buttons, primary links and preference icon resolution. Build48 switch/popup fixes and build46 horizontal navigation retained. Original build49 APK and source are preserved privately.
