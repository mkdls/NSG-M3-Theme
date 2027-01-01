**2.0.0-beta.5-dev3 · Build 55 · Public preview**

Apply a colour scheme immediately from Settings → Display → Theme / Color scheme. LTE CA Matrix content now stays inside its rounded card.

- Refreshes existing themed views, surfaces, icons and controls when selecting a scheme.
- Adds inner spacing to the supported CA Matrix grids to keep the last row and dividers inside the card.
- Supports NSG 4.8.18 / 4081830 and libxposed API 102. Vector 2.2 is the tested framework.

Targeted Pixel 9 Pro Fold inner-display testing covered Default → Ocean Blue → Default in the same NSG process, immediate settings-summary updates, returning to the existing main Activity, and LTE CA Matrix DL / UL bottom rows. Local safety regressions and the strict offline build passed.

Outer-display rendering, all six schemes across all pages, Replay-state preservation during colour changes and long-term stability remain pending for this update. Restart NSG after module installation. Android system-colour changes while using System Dynamic still require an NSG restart.

**繁體中文**

在 Settings → Display → Theme / Color scheme 選擇配色後立即套用，並改善 CA Matrix 圓角卡片內的內容間距。

- 選色後刷新現有畫面的主題文字、背景、圖示與控制元件。
- 修復支援的 CA Matrix 表格底列及分隔線超出圓角邊緣的問題。
- 適用於 NSG 4.8.18／4081830，需支援 libxposed API 102，已測框架為 Vector 2.2。

已在 Pixel 9 Pro Fold 內屏驗證 Default → Ocean Blue → Default，全程維持相同 NSG 程序，設定摘要即時更新，返回原有主畫面後配色正確，LTE CA Matrix DL／UL 底列亦正常。離線安全回歸測試與嚴格依賴驗證構建通過。

本次更新的外屏、六色全頁矩陣、切色時的 Replay 狀態保留及長時間穩定性仍待驗證。安裝模組後需重新啟動 NSG。使用 System Dynamic 時，更改 Android 系統配色後仍需重新啟動 NSG。

**APK verification**

NSG-M3-Theme-2.0.0-beta.5-dev3.apk
versionName 2.0.0-beta.5-dev3 · versionCode 55

SHA-256
bf941412adef822a170e04eeefc1e795db620e3c6cd7cc2fcc60ff42817b30f3

The release uses the previously signed and device-tested candidate. Application and build inputs are from commit 0fe1b66. Release documentation is updated separately. versionCode remains 55, matching the tested candidate.

[Changes since the previous preview](https://github.com/mkdls/NSG-M3-Theme/compare/v2.0.0-beta.5-dev2...v2.0.0-beta.5-dev3) · [Installation instructions](https://github.com/mkdls/NSG-M3-Theme#installation)
