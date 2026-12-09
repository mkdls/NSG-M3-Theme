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

NSG-M3-Theme 是非官方 LSPosed 模組，以精緻的深色介面、緊湊的網絡數據排版、重新設計的控制元件及一致的視覺風格，保留 NSG 原有功能。

**目前版本：2.0.0-beta.2 · build51。** 現已開放公開 Beta 測試。

## 實機展示

![NSG-M3-Theme build50：NR-SA Cell Table、EN-DC Data Metrics、Settings 及 Customize Ranges](docs/screenshots/showcase.png)

Pixel 9 Pro Fold 外屏 · NSG 4.8.15 · Theme build50。由左至右為 Replay 中的 NR-SA Cell Table、NSA EN-DC mmWave Data Metrics，以及 Settings 和 Customize Ranges。

擷取時亦啟用了 NSG Tweaks 12.0 及 CC Repair 1.1.18。圖片均為已遮蔽敏感資訊的實機截圖；載波修復及其他模組的功能並不屬於 Theme。

**[更多實機截圖及改造前後對照 →](GALLERY.md)**

## 主要功能

- **Expressive 深色設計**：分層背景、分段式設定清單及柔和底色圖示。
- **緊湊的網絡數據排版**：保留原生訊號配色及 Customize Ranges 操作方式。
- **精修控制元件**：開關、外框式輸入框、按鈕、對話框及彈出式選單。
- **一致的動態效果**：設定頁面水平側滑，轉場遵循系統動畫設定。
- **Data Metrics 配色選項**：可在 Settings → Display 選擇 **Default** 或 **Match Cell Colors**。

## 系統需求

- Android 10 或以上。
- LSPosed 或支援 **libxposed API 102** 的相容框架；僅支援舊版 API 的框架並不適用。
- 自行合法取得的 Network Signal Guru；本版本只以 **NSG 4.8.17（4081730）** 為支援目標（`com.qtrun.QuickTest`）。

CC Repair 及 NSG Tweaks 均為選用模組，Theme 不依賴兩者。

## 安裝方法

1. 安裝 NSG 及相容框架。
2. 從 [GitHub Releases](https://github.com/mkdls/NSG-M3-Theme/releases) 下載並安裝已簽署的 Theme APK。
3. 在框架中啟用 Theme，作用域**只選擇 NSG**（`com.qtrun.QuickTest`）。
4. 強制停止 NSG，然後重新開啟。

如需恢復 NSG 原有外觀，停用 Theme 後重新開啟 NSG 即可，無需清除數據。更新請使用已簽署的 Release APK；CI 構建產物並未簽署。

## 相容性

| 狀態 | 環境或範圍 |
| --- | --- |
| 支援宿主 | 僅支援 **NSG 4.8.17（4081730）**。舊版宿主請保留 Beta 1。 |
| 實機抽查 | Pixel 9 Pro Fold 內屏：部分 Replay 頁面、設定、輸入控制元件及 Theme 與 CC Repair 共存；Beta 2 返回 Settings／主畫面的動畫已作實機檢查。 |
| 第三方模組 | 已與 NSG Tweaks v12.1 及 CC Repair 1.1.19 rc3 完成部分設定、表格及 Replay 畫面的基本共存抽查，包括三個模組共同啟用；不代表全面相容。 |
| 有限驗證 | 30 分鐘混合操作測試使用 rc2，不能代表 rc3 長時間穩定性或證明沒有記憶體洩漏。 |
| 尚待驗證 | 實體外屏及摺疊切換、完整頁面與狀態回歸、rc3 長時間穩定性及記憶體保留分析。 |
| 歷史圖片 | 展示圖片為 NSG 4.8.15 上的 build50，不代表 build51 驗收結果。 |

詳細測試範圍請參閱[發佈審查](RELEASE-AUDIT.md)。

## 已知限制

- 部分自訂輸入框、錯誤及停用狀態，以及無障礙操作仍需更多測試。
- 長時間穩定性、記憶體保留及部分摺疊屏場景尚未完整驗證；不宣稱沒有記憶體洩漏。
- 外部系統選擇器維持系統主題。
- 字體由裝置提供，缺少時使用系統替代字體；模組沒有附帶字體檔案。

目前為公開 Beta 版本，歡迎回報其他裝置的測試結果。舊版 NSG 不再主動維護；如有需要，請使用對應的歷史版本。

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
