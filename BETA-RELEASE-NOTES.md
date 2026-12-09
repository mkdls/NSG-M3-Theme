Build 51 · Public Beta / 公開測試版

## What's new

- Support for **NSG 4.8.17 (4081730)**.
- Fixed the crossfade when returning from Settings to the main screen.
- Improved animation handling and improved stability, with safer host compatibility checks and resource cleanup.
- Improved build dependency integrity checks.

## Compatibility and limitations

Requires **NSG 4.8.17 (4081730)** and a framework supporting **libxposed API 102**. For older NSG versions, keep Beta 1.

Basic coexistence checks with **NSG Tweaks v12.1** and **CC Repair 1.1.19 rc3** covered selected Settings, table and Replay screens, including all three modules enabled together. This is limited testing, not a guarantee of full compatibility. Both modules are optional; their features are separate from Theme.

This remains a **Beta**. Long-term stability, memory behaviour, complete page coverage and fold transitions still need wider testing. README and Gallery screenshots show build50 on NSG 4.8.15, with Tweaks and CC Repair enabled.

## Installation and license

Install the APK below, enable Theme for **Network Signal Guru** (`com.qtrun.QuickTest`) in LSPosed, then force-stop and reopen NSG.

An unofficial, UI-only project. NSG is not included, and paid features are not unlocked. Original Theme code is MIT-licensed; third-party rights and notices are listed in [THIRD_PARTY_NOTICES.md](https://github.com/mkdls/NSG-M3-Theme/blob/main/THIRD_PARTY_NOTICES.md) and [licenses/](https://github.com/mkdls/NSG-M3-Theme/tree/main/licenses).

---

## 更新內容

- 支援 **NSG 4.8.17（4081730）**。
- 修復從 Settings 返回主畫面時的交叉淡化問題。
- 改善動畫處理及穩定性，完善宿主相容性檢查與資源清理。
- 完善構建依賴的完整性驗證。

## 相容性與限制

需要 **NSG 4.8.17（4081730）** 及支援 **libxposed API 102** 的框架。使用舊版 NSG 的用戶請保留 Beta 1。

已與 **NSG Tweaks v12.1** 及 **CC Repair 1.1.19 rc3** 完成基本共存抽查，涵蓋部分設定、表格及 Replay 畫面，包括三個模組共同啟用的情況。測試範圍有限，不代表全面相容。兩者均為選用模組，其功能並不屬於 Theme。

本版本仍為 **Beta**。長時間穩定性、記憶體表現、完整頁面及摺疊切換仍需更多測試。README 及 Gallery 的展示圖片為 NSG 4.8.15 上的 build50，擷取時亦啟用了 Tweaks 及 CC Repair。

## 安裝與授權

安裝下方 APK，在 LSPosed 中為 **Network Signal Guru**（`com.qtrun.QuickTest`）啟用 Theme，然後強制停止並重新開啟 NSG。

本專案為非官方外觀模組，不附帶 NSG，亦不解鎖付費功能。Theme 自研程式碼採用 MIT 授權；第三方權利及聲明見 [THIRD_PARTY_NOTICES.md](https://github.com/mkdls/NSG-M3-Theme/blob/main/THIRD_PARTY_NOTICES.md) 及 [licenses/](https://github.com/mkdls/NSG-M3-Theme/tree/main/licenses)。

---

## Download and source / 下載與構建來源

- APK: `NSG-M3-Theme-2.0.0-beta.2.apk`
- APK source commit / APK 源碼 Commit: `73459ec8b75b0e1b7c59d530384646bc53d3e346`
- The release tag adds documentation-only changes to this source. / Release Tag 相對此源碼僅加入文件更新。
- APK SHA-256:
  ```text
  7465023fd4d8a9466166ed57622022375e0ef8e57cf34cb6a144c55190fff907
  ```
- Signing certificate SHA-256 / 簽署憑證 SHA-256:
  ```text
  1ba80fdded93d2885cf37fa4ed143f9d9aeb4acc88a537405ca2a07900968429
  ```
