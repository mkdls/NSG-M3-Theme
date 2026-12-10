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

The saved scheme is loaded at NSG process startup. Restart NSG after selecting a scheme; switching does not force-stop NSG or discard its session automatically. System Dynamic re-reads system colours when an Activity resumes. A changed palette advances a revision and recreates that Activity once to rebuild its drawables and tagged style caches. Other surviving Activities are recreated on their next resume. Finishing/destroyed Activities are excluded. If recreation fails, a normal NSG restart applies the fresh colours. This is not a promise of instant wallpaper-change updates while NSG stays continuously resumed.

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
