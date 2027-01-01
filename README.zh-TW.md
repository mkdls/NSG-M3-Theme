<h1 align="center">NSG-M3-Theme</h1>

<p align="center">為 Network Signal Guru 帶來現代 Material 3 Expressive 外觀。</p>

<p align="center">
  <a href="https://github.com/mkdls/NSG-M3-Theme/releases"><img src="https://img.shields.io/github/v/release/mkdls/NSG-M3-Theme?include_prereleases" alt="最新版本"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-blue.svg" alt="MIT 授權"></a>
  <a href="https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml"><img src="https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml/badge.svg" alt="編譯狀態"></a>
</p>

<p align="center">
  <a href="https://github.com/mkdls/NSG-M3-Theme/releases"><strong>下載</strong></a> ·
  <a href="GALLERY.md">實機展示</a> ·
  <a href="README.md">English</a>
</p>

NSG-M3-Theme 是非官方 Xposed 模組，以精緻的深色介面、緊湊的網絡數據排版、重新設計的控制元件及一致的視覺風格，保留 NSG 原有功能。

**2.0.0-beta.5-dev3 · build55** — 公開 Beta 預覽版。

## 實機展示

![Pixel 9 Pro Fold 外屏六種主題配色](docs/screenshots/palettes-build52-outer.png)

Default · Green · AMOLED Black · Ocean Blue · Amber · System Dynamic。使用 build52 palettes rc2、NSG 4.8.17 及相同錄製場景擷取。[內屏對照及更多實機截圖 →](GALLERY.md)

![NSG-M3-Theme build50：NR-SA Cell Table、EN-DC Data Metrics、Settings 及 Customize Ranges](docs/screenshots/showcase.png)

Pixel 9 Pro Fold 外屏 · NSG 4.8.15 · Theme build50。由左至右為 Replay 中的 NR-SA Cell Table、NSA EN-DC mmWave Data Metrics，以及 Settings 和 Customize Ranges。

擷取時亦啟用了 NSG Tweaks 12.0 及 CC Repair 1.1.18。圖片均為已遮蔽敏感資訊的實機截圖；載波修復及其他模組的功能並不屬於 Theme。

**[更多實機截圖及改造前後對照 →](GALLERY.md)**

## 主要功能

- **六種主題配色**：Default、Green、AMOLED Black、Ocean Blue、Amber 及 System Dynamic。
- **System Dynamic**：使用 Android 12 或以上的 Material You 動態配色；不支援或無法讀取時安全回退至 Default，無需桌布讀取權限。

- **Expressive 深色設計**：分層背景、分段式設定清單及柔和底色圖示。
- **緊湊的網絡數據排版**：保留原生訊號配色及 Customize Ranges 操作方式。
- **精修控制元件**：開關、外框式輸入框、按鈕、對話框及彈出式選單。
- **一致的動態效果**：設定及 Forcing 子頁水平側滑，轉場遵循系統動畫設定。
- **Data Metrics 配色選項**：可在 Settings → Display 選擇 **Default** 或 **Match Cell Colors**。

在 **Settings → Display → Theme / Color scheme** 選擇配色後會立即套用。使用 System Dynamic 時，更改 Android 系統配色後仍需重新啟動 NSG。原有 **Default／Match Cell Colors** 設定仍可獨立使用。

Forcing Control 採用一致的分組清單、導航箭頭及子頁轉場。多選對話框以主題色勾選框表達狀態，不再使用持續列高亮，並保留原生選取及 Forcing 行為。

NSG Tweaks v12.1 新增的 Signaling 搜尋列可清晰顯示 Search、Aa、結果計數及前後切換控制元件，亦能處理其他模組重排詳情面板的情況。

## 系統需求

- Android 10 或以上。
- Network Signal Guru **4.8.18（4081830）**。
- 支援 **libxposed API 102** 的 Xposed 框架。
- **推薦使用 Vector 2.2。**

> [!IMPORTANT]
> 本模組已於 Vector 2.2 環境進行實機測試。其他 Xposed 框架可能存在相容性問題，包括部分主題樣式未生效或模組無法載入。不支援僅提供舊版 Xposed API 的框架。

NSG Tweaks 及 CC Repair 均為選用模組。


## 安裝方法

1. 安裝 NSG 及相容框架。
2. 從 [GitHub Releases](https://github.com/mkdls/NSG-M3-Theme/releases) 下載並安裝已簽署的 Theme APK。
3. 在框架中啟用 Theme，作用域**只選擇 NSG**（`com.qtrun.QuickTest`）。
4. 強制停止 NSG，然後重新開啟。

如需恢復 NSG 原有外觀，停用 Theme 後重新開啟 NSG 即可，無需清除數據。更新請使用已簽署的 Release APK；CI 構建產物並未簽署。

## 相容性

| 項目 | 版本 | 狀態 |
| --- | --- | --- |
| Network Signal Guru | 4.8.18 | 支援 |
| Vector | 2.2 | 已測試 · 推薦 |
| 其他 API 102 框架 | — | 尚未驗證 |
| NSG Tweaks | v12.1 | 已測試 Signaling 搜尋控制元件 |
| NSG CC Repair | — | 選用；尚未完整複驗 NSG 4.8.18 共存情況 |

本預覽版已於 Pixel 9 Pro Fold 進行針對性 Signaling 介面驗收，包括內屏及模擬外屏。早前版本的 Qualcomm 及 Shannon Forcing 介面測試使用 NSG 4.8.17，尚未於 4.8.18 重複驗收。MediaTek 及 HiSilicon 仍待實機測試。不保證所有裝置、框架及第三方模組均完全相容。

舊版 NSG 使用者請使用對應的[歷史版本](https://github.com/mkdls/NSG-M3-Theme/releases)。


## 已知限制

- 使用 System Dynamic 時，更改 Android 系統配色後需重新啟動 NSG。
- 曾於原生 NSG 4.8.17 觀察到顯示配置切換後失去 Replay 資料；如遇到此情況，請重新載入相同 Log。此行為尚未於 4.8.18 複驗。

- 部分裝置的介面排版、摺疊屏切換及無障礙操作仍需進一步測試。
- 長時間穩定性及記憶體使用情況尚未完整驗證。
- 外部系統選擇器保留原有外觀。
- 字體視裝置提供情況而定，缺少時使用系統替代字體。

本專案目前處於公開 Beta 階段，歡迎提供使用意見及問題回報。

本預覽版的驗證範圍請參閱[構建紀錄](BUILD-RECORD.md)，歷史驗證結果保留於[發佈審查](RELEASE-AUDIT.md)。


## 相關專案

- [NSG CC Repair](https://github.com/mkdls/NSG-CC-Repair)：獨立載波顯示修復模組，採用 **GPL-3.0-only** 授權。
- [NSG Tweaks](https://github.com/h3nnes/nsg-tweaks)：獨立的 NSG 功能及介面擴充模組。

三者均為獨立模組，可按需要單獨使用或搭配，相容性以實際測試版本為準。Theme 不包含兩者的原始碼，亦不提供其修復及擴充功能；CC Repair 的 GPL 程式碼與本 MIT 專案保持獨立。

## 從原始碼編譯

使用 **JDK 17**（建議）或已測試的 JDK 21、Android SDK 平台 **36.1** 及 Build Tools **36.0.0**。設定 `ANDROID_HOME`，或在不納入版本控制的 `local.properties` 檔案中指定 SDK 路徑。JDK 25 與目前固定版本的工具鏈不相容。

專案使用 Gradle Wrapper **8.13**、Android Gradle Plugin **8.13.1**，以及僅供編譯使用的 **libxposed API 102.0.0** 依賴。編譯不需要 NSG APK 或其原始碼。

```sh
./gradlew --no-daemon :app:assembleRelease :app:lintRelease
```

Windows 請以 `gradlew.bat` 取代 `./gradlew`。

輸出檔案為 `app/build/outputs/apk/release/app-release-unsigned.apk`。本機及 CI 構建產物均未簽署，自行編譯後須先簽署才能安裝。專案不附帶 Release 簽署金鑰。工具鏈及編譯驗證詳情請參閱 [BUILD-RECORD.md](BUILD-RECORD.md)。

## 問題回報

請提交 [Bug Report](https://github.com/mkdls/NSG-M3-Theme/issues/new?template=bug_report.yml)，提供 NSG、Theme、Android 及 LSPosed／框架版本、裝置型號與重現步驟；有需要時附上已遮蔽敏感資訊的截圖。

請移除裝置識別碼、Service ID、帳戶及敏感位置資訊，不要附上完整場測紀錄。敏感問題請參閱 [SECURITY.md](SECURITY.md)；參與開發請參閱 [CONTRIBUTING.md](CONTRIBUTING.md)。

## AI 輔助開發

本專案使用 OpenAI Codex 等 AI 工具輔助程式開發、重構、除錯及程式碼審查。開發決策、測試及發佈審核仍由專案維護者負責。

## 授權與聲明

原創 Theme 程式碼及圖示採用 [MIT 授權](LICENSE)。第三方資源保留各自的授權，詳見 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) 及 [licenses/](licenses/)。

本專案為非官方、**僅修改介面外觀（UI-only）**的模組，並非由 QTRUN Technologies 或 Google 開發、贊助或認可。Network Signal Guru 及其他產品名稱的權利歸各自權利人所有。Theme 不分發 NSG 或其獨立專有資源，不解鎖付費功能，亦不改動帳戶、付款、授權或無線網絡操作邏輯。截圖中的 NSG 介面不屬於本專案 MIT 授權的範圍。

尚未確認的條款及展示權利問題詳見[發佈審查](RELEASE-AUDIT.md)及[截圖審查](SCREENSHOT-AUDIT.md)；權利相關查詢請參閱 [RIGHTS-AND-CONTACT.md](RIGHTS-AND-CONTACT.md)。
