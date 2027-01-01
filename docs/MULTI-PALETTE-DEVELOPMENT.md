# Multi-palette development and acceptance record

Current dev3 behavior supersedes the historical restart-on-selection implementation below. Module scheme selection now refreshes existing views in place. Android system-colour overlay changes still follow the restart workflow. Targeted dev3 inner-display acceptance covers Default to Ocean Blue and back with the same NSG process and Settings Activity. Replay-state preservation and outer-display acceptance remain pending for this change.

Current preparation: `2.0.0-beta.3`, build52, based on the accepted palettes rc2 implementation. The formal version-only rebuild preserves the rc2 DEX. See [BUILD-RECORD.md](../BUILD-RECORD.md) for build correspondence. No public tag, release or upload has been made.

The earlier development states and test failures below are retained as historical evidence; later dated acceptance entries supersede their pending status.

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

### rc2 original system palette restored — 2026-12-10
- User restored original pink system colours. Resources match original: primary #F0B7CE, surface #201A1C, onSurface #ECDFE2.
- FAIL_REPLAY_STATE_ON_SYSTEM_OVERLAY_CHANGE remains on rc2: before agent restart, same PID8789, Android resource-overlay Activity relaunch20:34:31.576 followed by ONE destroy/create/resume20:34:31.586–.634 (no Theme second recreation). Screen105 still shows empty native fields, Events and duplicate RT-Play controls. Removing Theme recreation did NOT resolve the state-loss/duplicate-controls symptom. Do not report rc2 as fixing the entire issue or attribute it definitively to native NSG: current module combination only; no isolated native baseline run for this transition.
- Expected rc2 restart-required behaviour observed: surviving process still renders cyan; normal force-stop/reopen loads pink resources. PASS_LIVE_TARGETED_TWO_SYSTEM_PALETTES_AFTER_RESTART: rc2 Display screenshot103 cyan and106 restored pink contain exact system primary/surface/onSurface pixels. No stale cyan after restart in sampled Display.
- Recovery: after restart, reloaded existing NRDC Replay; screenshot107 / rc2-pink-recovery.private.json confirm populated NR-SA SA Data Metrics, normal playback controls and carrier rows. Replay restoration required reopening log; no preservation PASS. Match Cell Colors remains true, scheme SYSTEM_DYNAMIC. Original phone system palette restored; agent did not write system settings.
- Installed candidate unchanged: build52 palettes rc2 / 2.0.0-beta.3-dev1, SHA25653e3cfc185533a37038f6707ef2aeb679399854d923847a208d2e90031f574f6, source42fd30e73d14db6c5fff17b6fbbdbfe49baee013. No rebuild or further source change this step.
- Remaining: physical inner/outer transition requires human unfolding and return; dedicated Dual Connectivity/standalone Chart and ah0/kf0 text styling pending. System-overlay Replay defect requires future isolated Theme/native/coexistence comparison before assigning responsibility; avoid unrelated host-state rewrite. Whole acceptance NOT PASS. Safe current workflow: change system colours outside active Replay, restart NSG and reopen log.
- Evidence in device-palettes:105 failure,rc2-restore-events.private.log,106 restored Display,107 recovered Replay,rc2-two-system-palettes.png safe Display-only comparison. Private raw images/logs remain private; public Beta2/other modules untouched.


### Palettes rc2 physical inner-screen check — 2026-12-10
- Physical inner confirmed OPENED, inner ON/outer OFF. Same PID3905 after Android fold relaunch config900: Replay native fields blank before intervention (108); normal single controls. Reloading existing NRDC log without process restart restores fields (109). Inner Settings/Display and SA Data Metrics sampled with coherent pink palette/readable columns (110/111/114); CA Matrix lower content clipped at viewport (113), full scroll not assessed. Replay preservation across fold FAIL under current module combination; cause not isolated. Await user folding back while NSG foreground. No global settings/code/APK changes.
- Current installed rc2 SHA25653e3cfc185533a37038f6707ef2aeb679399854d923847a208d2e90031f574f6 unchanged. Evidence device-palettes/108–114; raw captures private. Current foreground SA Data Metrics, log at16:58:21.389, System Dynamic/original pink; ready for physical fold-back.


### ADB fold simulation and Replay isolation — 2026-12-10
- Maintenance policy: prefer ADB state simulation for routine development/targeted reproduction; wm size/density only for layout when needed, never full fold acceptance; reserve limited physical folds for final candidates. No further manual fold-back required for this session.
- Queried this Pixel's cmd device_state help, print-states, dumpsys device_state/display. Actual states:0 CLOSED,1 HALF_OPENED,2 OPENED,3 REAR_DISPLAY_STATE,4 CONCURRENT_INNER_DEFAULT,5 REAR_DISPLAY_OUTER_DEFAULT. Only0/2 overridden; base-state never changed. Physical base remained OPENED/180 degrees.
- PASS_SIMULATED_DISPLAY_TRANSITION: state0 switches inner OFF/outer ON at1080x2424; state2 switches inner ON/outer OFF at2076x2152. Physical unique IDs differ (private evidence); NSG logical display ID remains0. WindowManager bounds change accordingly; config w443dp/h994dp vs w852dp/h883dp,390dpi/fontScale1.1. No wm override used or required. This is an effective display/configuration test, not hinge-sensor/mechanical validation.
- Activity relaunch config900 and destroy/create/resume recorded, same host PID within each cycle. FAIL_REPLAY_UI_STATE_AFTER_CONFIGURATION reproduces with same existing clsisquarenrdc.gz endpoint16:58:21.389 in all three conditions: full Theme+CC+Export+Tweaks PID3905; no NSG-scoped modules PID8354; Theme-only PID10783. Each starts NR-SA/Replaying/ARFCN632352 and becomes generic title/unknown fields/Events after CLOSED; reopening does not restore fields. Native baseline has no Theme/Tweaks rendering. Evidence supports a host-baseline configuration recreation limitation; it does not establish source-level root cause or exclude additional module effects. No fix to Theme or other APK justified by this reproduction alone. System-colour overlay duplicate-control issue has NOT been separately isolated by these fold tests.
- Isolation removed only NSG/0 scope entries with verified Vector CLI, force-stopped/restarted for each condition; module enabled states and unrelated xcam scopes untouched. Original complete scope snapshot restored and equality checked. One initial native preparation was aborted because the test expected a Tweaks-only filename banner; corrected readiness to native NR-SA/Replaying/ARFCN, then completed both isolated trials. No app bug inferred from that harness assertion.
- Final restoration confirmed: state override Optional.empty, base/committed OPENED, inner ON, original2076x2152 and390dpi with no wm override. All scopes match original. Full original combination restarted and Replay reloaded successfully,PID13553. No settings/device_config/overlay/base-state/sensor/framework changes, no APK rebuild/install, no public operations.
- Reusable private tool: tools/pixel_fold_simulation.py --serial <connected-serial> --output <private-evidence-dir> (read-only probe); append --cycle for one other-state/return/reset sequence. Names/IDs and physical capture IDs discovered each run; rejects existing override, uses finally reset and confirms cleanup. --reset is explicit interrupted-run recovery. Tool probe executed successfully; underlying cycle/recovery was exercised by this session's targeted harness; final reusable --cycle wrapper not independently repeated. Help return255 handled only when valid Device state manager usage is present.
- Evidence: device-palettes/fold-simulation/trial.private.json, native-isolated-trial.private.json, theme-only-isolated-trial.private.json, comparison.json, isolation-events.private.log, original/restored-scopes.private.json and tool-probe. Raw screenshots/dumps remain private. Existing palettes rc2 unchanged; configuration Replay retention remains FAIL_NATIVE_REPRODUCED, dedicated Dual Connectivity/standalone Chart and exhaustive semantics remain unverified.


### Palettes rc2 final targeted visual acceptance — 2026-12-10
- Targeted Replay checks passed for Default, Green, AMOLED Black, Ocean Blue, Amber and System Dynamic on Pixel 9 Pro Fold inner and ADB-simulated outer displays. The comparison uses one NR-DC recording, SA Data Metrics and the same timestamp (16:58:21.389); it is not six complete page regressions.
- Selected field positions agree across the six schemes. Green/AMOLED signal/BLER samples and Customize Ranges fills agree; original chart series colours are retained across the six outer-screen samples. Settings/Display/Customize Ranges and overflow were sampled for Green/AMOLED; System Dynamic NR CC Metrics and SA Cell Graphing were additionally inspected. CC Repair added rows inherit list colours. Actual companion versions: CC Repair rc7 and Tweaks v12.1.
- Previous checks of two actual Android system palettes after restarting NSG, persisted theme selection and independent Default/Match Cell Colors setting remain valid. Restart NSG after changing the theme or system palette.
- Replay state loss following display/configuration changes is also reproducible in native NSG 4.8.17 without these modules. Reload the same recording to continue. Host Replay management is unchanged; system-overlay duplicate controls were not independently isolated.
- No additional Theme defect justified rc3. Known dedicated Dual Connectivity ah0/kf0 text mapping remains a future maintenance item; comprehensive physical-fold, accessibility, all-device and long-term stability coverage is not claimed. All temporary state overrides were cleared; original theme preferences, system colour, size and density restored.
- Candidate remains build52 palettes rc2, source `42fd30e73d14db6c5fff17b6fbbdbfe49baee013`, SHA-256 `53e3cfc185533a37038f6707ef2aeb679399854d923847a208d2e90031f574f6`. Suitable to proceed to Beta3 release preparation with the above limitations; not published.
