**Build 53 · December 12, 2026**

More consistent Forcing Control styling across platform-specific interfaces, with refinements to lists, dialogs and Dual Connectivity text.

### What's New

- Fixed grouped backgrounds, spacing, rounded corners and navigation arrows after scrolling or returning to a Preference page.
- Improved Shannon Forcing Control list styling, including wrapped contexts and recycled rows.
- Added shared Forcing subpage navigation animations, including back navigation.
- Simplified multi-select dialogs: checkboxes show selection without persistent row highlights, with theme-aware colours and touch feedback.
- Refined additional Dual Connectivity text when using NSG Tweaks v12.1.
- Restored the mapped throughput chart styling path.
- Retained all six colour schemes and native signal and chart colours.

These changes affect appearance only; native Forcing actions and modem behaviour are unchanged.

### Compatibility

- **NSG:** 4.8.17 (4081730)
- **Framework:** Vector 2.2 (recommended), libxposed API 102
- **Devices:** Targeted Forcing Control UI checks on Pixel 9 Pro Fold (Shannon) and Xiaomi 12 (Qualcomm).
- **Optional modules:** Basic coexistence tested with NSG Tweaks v12.1 and NSG CC Repair.

> [!IMPORTANT]
> Other Xposed frameworks remain unverified and may have compatibility issues or fail to load the module. MediaTek and HiSilicon coverage has only been checked through static analysis and isolated UI models; device testing is pending.

### Known Limitations

- Restart NSG after changing the colour scheme or Android system colours.
- Native NSG 4.8.17 may lose Replay data after display configuration changes. Reload the same log to continue.
- Some platform-specific dialogs and deeper dynamic pages remain unverified.
- Long-term stability and compatibility with other devices have not been fully verified.

This remains a Beta release. See the [README](https://github.com/mkdls/NSG-M3-Theme) for installation.

---

## 繁體中文

改善不同平台 Forcing Control 介面的樣式一致性，並完善列表、對話框及 Dual Connectivity 額外文字的顯示。

### 更新內容

- 修復 Preference 頁面捲動或返回後，分組背景、間距、圓角及導覽箭頭不一致的問題。
- 改善 Shannon Forcing Control 列表樣式，包括包裝 Context 及列回收的處理。
- 補齊 Forcing 共用子頁及返回導航動畫。
- 簡化多選對話框：以勾選框表達選取狀態，移除持續列高亮，保留主題配色及觸控回饋。
- 完善使用 NSG Tweaks v12.1 時的 Dual Connectivity 額外文字樣式。
- 修復吞吐量圖表樣式的版本映射。
- 保留全部六種配色，以及原生訊號及圖表色彩。

本次只調整外觀，保留原生 Forcing 操作及基帶行為。

### 相容性

- **NSG：** 4.8.17（4081730）
- **框架：** Vector 2.2（推薦），libxposed API 102
- **裝置：** 已於 Pixel 9 Pro Fold（Shannon）及 Xiaomi 12（Qualcomm）進行針對性 Forcing Control 介面抽查。
- **選用模組：** 已與 NSG Tweaks v12.1 及 NSG CC Repair 進行基本共存測試。

> [!IMPORTANT]
> 其他 Xposed 框架仍未經驗證，可能存在相容性問題或無法載入模組。MediaTek 及 HiSilicon 目前只有靜態分析及隔離介面模型驗證，仍待實機測試。

### 已知限制

- 更換主題或 Android 系統配色後，需要重新啟動 NSG。
- 原生 NSG 4.8.17 在顯示配置切換後可能失去 Replay 資料，重新載入相同 Log 即可繼續。
- 部分平台專用對話框及深層動態頁面尚未驗證。
- 長時間穩定性及其他裝置相容性尚未全面驗證。

本版本仍處於 Beta 階段。安裝方式請參閱[繁體中文 README](https://github.com/mkdls/NSG-M3-Theme/blob/main/README.zh-TW.md)。

---

### APK Verification

`NSG-M3-Theme-2.0.0-beta.4.apk`

**SHA-256**
```text
5da70d91d997edc165a508c73d44009d8905365903e9b9407d421b502d5ee8f9
```

[Build source](https://github.com/mkdls/NSG-M3-Theme/tree/a663c724185e7af0c933280cde4c2b511304ac75)

NSG-M3-Theme is an unofficial, UI-only project. Original code and artwork are licensed under MIT. Third-party materials retain their respective licences.
