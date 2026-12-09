# NSG-M3-Theme 2.0.0 Beta 2

Build 51 · Public pre-release · 2026-12-09

## Changes

- Support NSG **4.8.17 / 4081730** with an explicit compatibility profile.
- Strengthen exact host-version checks, structural preflight and transactional hook safety.
- Improve animation lifecycle cleanup, cancellation handling and weak registrations.
- Isolate animation resource bridging and preserve native fallback on failure.
- Add strict dependency verification with independently checked checksums and pinned CI actions.
- Fix the crossfade when returning from Settings to the main screen by validating resources with the framework-supplied module identity.
- Preserve the existing dark Material 3 Expressive design; no new Theme features or carrier-repair functionality.

## Compatibility and limitations

This is a **Beta**, supporting only **NSG 4.8.17 (4081730)**. Older NSG users should keep Beta 1. A compatible libxposed API 102 framework is required.

Device checks on Pixel 9 Pro Fold covered selected Replay pages, controls, Settings return motion and limited Theme + CC Repair coexistence. The recorded 30-minute mixed-workload test used rc2, not the released rc3. Some long-term stability, memory-retention, full page/state regression and physical outer-display/fold scenarios remain unverified. **No absence-of-memory-leaks claim is made.**

Existing README/Gallery screenshots show build50 on NSG 4.8.15. CC Repair and NSG Tweaks were enabled for those historical screenshots; their features are separate from Theme. No new private screenshots, signaling data or full local audit reports accompany this release.

Theme remains unofficial and UI-only. It does not distribute NSG, unlock paid features or change account, licensing, payment or radio operations. MIT applies to the project's original code; third-party notices remain in THIRD_PARTY_NOTICES.md and licenses/.

## Artifact and source

The APK is the previously signed and verified build51 rc3, renamed without changing its bytes. No rebuild was performed for publication.

- Binary source commit: `73459ec8b75b0e1b7c59d530384646bc53d3e346`.
- The release tag includes subsequent documentation-only publication changes; application, resource, dependency and build inputs are unchanged from that source commit.
- APK: `NSG-M3-Theme-2.0.0-beta.2.apk`.
- SHA-256: `7465023fd4d8a9466166ed57622022375e0ef8e57cf34cb6a144c55190fff907`.
- Signer certificate SHA-256: `1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429`.

Install from this release, enable Theme scoped only to `com.qtrun.QuickTest`, then force-stop and reopen NSG. Beta 1 and previous assets remain available.

---

## 繁體中文

本次公開 Beta 2（build51）支援 **NSG 4.8.17／4081730**，完善版本與結構驗證、Hook 失敗隔離、動畫生命週期及資源清理，加入嚴格依賴完整性驗證，並修復 Settings 返回主畫面的交叉淡化問題。沿用已簽署 rc3 APK，沒有重新構建或重新設計介面。

舊版 NSG 使用者請保留 Beta 1。部分長時間穩定性、記憶體保留及實體外屏／摺疊場景尚未完整驗證；30 分鐘測試屬 rc2，不代表 rc3 已通過長測，也不宣稱沒有記憶體洩漏。歷史展示圖片仍為 build50；CC Repair 的載波修復並非 Theme 功能。
