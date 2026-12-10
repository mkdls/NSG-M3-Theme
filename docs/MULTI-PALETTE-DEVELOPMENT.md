# Multi-palette private development candidate

Based on public Beta 2 / build51 source and subsequent documentation commits. Private build52 (`2.0.0-beta.3-dev1`); no public tag, release or upload.

## Colour selection

NSG Settings → Display → Theme / Color scheme (the existing Data Metrics colours preference stays separate).

- Default: original build51 decorative values, including gradient stops.
- Green: muted green dark palette.
- AMOLED Black: #000000 main/window background, differentiated dark cards and dividers.
- Ocean Blue: dark blue surfaces and soft blue accents.
- Amber: warm dark surfaces and amber accents.
- System Dynamic: Android 12+ public `android:color/system_*` resources; Default on older Android, missing resources, or unreadable text contrast. No wallpaper permission or wallpaper extraction.

The saved scheme and System Dynamic resources are loaded at NSG process startup. Restart NSG after changing either the module scheme or the Android system colours. One immutable palette is retained for the process to avoid mixed cached colours. The module does not register Activity lifecycle callbacks or recreate Activities for palette changes. Android itself may recreate an Activity on a system resource-overlay change; native Replay-session preservation across that OS event is not guaranteed. Restart and reopen the log if necessary.

## Scope

`PaletteSpec` defines Primary, OnPrimary, Surface, SurfaceContainer, SurfaceContainerHigh, OnSurface, OnSurfaceVariant, Outline and OutlineVariant. `ThemePalette` handles persistent selection, system resources and lifecycle. Existing UI/layout/animation code consumes those roles; a central adapter retains exact legacy gradient and secondary token distinctions in Default.

No dependency, manifest permission, host-version mapping, animation duration or input behavior changes. Data Metrics Default / Match Cell Colors remains independent. Signal ranges, band/frequency identifiers, carrier DL/UL colours and chart-series colours retain their existing meanings. Only neutral signal-track backgrounds follow the selected surface. Selected Match Cell Colors chips blend their existing semantic accent into the current surface.

CC Repair and Tweaks are unchanged. No compatibility PASS is claimed for these new themes before device testing.

## Verification

Offline: pure palette tests (all presets, exact baseline values, surface separation, normal text contrast, unavailable/invalid system resources), lifecycle framework doubles (persisted selection, API29 fallback, idempotence, dynamic refresh, no recreate loop, finishing protection and destroyed-entry cleanup). Existing host/transaction/motion/popup JVM checks also run. These tests do not render Android views.

Device status: PENDING_DEVICE_TEST — ADB inventory had no connected device on 2026-12-10. No APK installed and no device settings changed.

Minimal next acceptance:

1. Default: compare Data Metrics and Settings with build51; verify colour-scheme and Match Cell Colors selectors work independently and selection survives restart.
2. Green / Ocean Blue / Amber: one representative main-page capture each; one Settings/control sample across the set.
3. AMOLED Black: inspect main background, cards, separators and chart readability.
4. System Dynamic: compare to current system palette; change system colours manually, return to NSG, verify one recreation and updated main/Settings/Dialog colours. Do not automate global system settings.
5. Sample Customize Ranges and Cell Table to ensure semantic colours are preserved; sample CC Repair extra rows and Tweaks with the installed versions.
6. Check a Popup and Account dialog for text contrast without entering credentials. No long stress run required.

Dynamic resource references: Android Developers “Enable users to personalize their color experience in your app” and Google Codelabs “Adding dynamic color to your app”. Only public resource/API names were used; no third-party implementation was copied.

### Palettes rc1 device acceptance — 2026-12-10 (partial; manual step pending)
- Verified installed Theme build52/2.0.0-beta.3-dev1 by SHA256 ca25061868325365c5077c1bcab28077df53cb4e562922d3b1d00f464f3d0b86, identical to signed rc1; no reinstall/rebuild. Source 6ee0145633b40c52664b345b594711df056bb607. Pixel 9 Pro Fold/comet, Android17, NSG4.8.17/4081730, Vector2.2/3080. Theme/CC/Tweaks host scopes confirmed; not modified.
- Actual coexistence: CC Repair rc7 (not requested rc4; installed hash252edf3d...), Tweaks12.1/code71, Exportrc4. No module replaced or changed.
- PASS_LIVE_TARGETED: six schemes via actual Display selector; force-stop/reopen applies saved scheme. Display cards/text/icons and selector inspected; AMOLED background pixel #000000. No obvious layout/contrast/mixed-palette regression in sampled views. Default legacy token tests retained; no fresh build51 on-device A/B comparison.
- PASS_LIVE_TARGETED: System Dynamic current palette uses actual android resource values: primary #F0B7CE, surface #201A1C, onSurface #ECDFE2; exact values present in screenshot. This covers one palette only, not the change lifecycle.
- PASS_REPLAY_TARGETED: existing NRDC and ENDC logs load; SA/LTE/NSA Data Metrics, SA/NSA/LTE Cell Configurations and NR/LTE Cell Table sampled. Metrics chart sampled; standalone Chart and dedicated Dual Connectivity remain pending. CC extra rows are visible with native cyan text; Tweaks NR CC Metrics display sampled. Not a full module functional acceptance.
- Green/AMOLED same NRDC endpoint: four coloured-interior pixel samples identical; one neutral-track pixel differs as intended. Customize Ranges colours inspected without editing. Match Cell Colors persisted true across schemes, separately toggled false with scheme DEFAULT retained and restored true. No custom ranges altered.
- PENDING_MANUAL_TEST: change original pink system palette to distinct second palette, return to System Dynamic NSG (without first force-stopping) to observe resume/recreation/Replay state; then restart and restore original pink. Original system palette JSON saved privately, no global settings changed by agent. Physical outer screen tested; inner/outer fold switch needs human action. Dedicated Dual Connectivity/ah0-kf0 extra-text path, standalone Chart, comprehensive series/range semantics still unverified.
- No source fixes justified yet; rc2 not built. Initial scripted menu access during Replay startup missed Settings; retry after load completed worked, not established as module defect. No fatal exception in bounded current-process filtered log; not a long stability test.
- Evidence: device-palettes under local palette workspace. six-palettes-display.png is a safe Display-only contact sheet; raw main/Replay captures contain private IDs and remain private. Await manual actions; final Theme scheme SYSTEM_DYNAMIC, Match Cell Colors true; original scheme was GREEN. Restore Green at test completion if desired. Public Beta2, other modules, tags/releases unchanged.

## Palettes rc2: system-overlay transition follow-up

On rc1, switching the physical Pixel system palette from pink to cyan caused an OS resource-overlay Activity relaunch, followed by the module's own recreation on resume. The process stayed alive (PID7320), but Replay fields became empty and playback controls duplicated. This is a real observed failure; the evidence does not isolate whether the first OS relaunch alone also loses native Replay state. rc2 removes only the extra module recreation and defers palette changes to a normal NSG restart. It does not hook or suppress Android's configuration handling. Two-palette rendering and the restore transition require separate device results below.
