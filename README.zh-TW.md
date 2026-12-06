# NSG-M3-Theme

獨立、非官方的 Network Signal Guru Material 3 Expressive 深色主題，透過 LSPosed 載入。

[![Release](https://img.shields.io/github/v/release/mkdls/NSG-M3-Theme?include_prereleases)](https://github.com/mkdls/NSG-M3-Theme/releases) [![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE) [![Build](https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml/badge.svg)](https://github.com/mkdls/NSG-M3-Theme/actions/workflows/build.yml)

[English](README.md) · [Gallery／展示](GALLERY.md) · [Release Notes](BETA-RELEASE-NOTES.md)

**2.0.0-beta.1／build50：發佈準備中。** 使用者已接受風險評估並批准公開 Beta；必要的 build50 實機啟動驗證與私人截圖核對仍待手機連線完成，未標記為新版本實機 PASS。

## 展示

以下為依 build50 原始碼樣式製作的原創示意圖，**不是 NSG 實機截圖或驗收證據**。破折號是空值佔位，沒有捏造載波或測速資料。所有圖片尺寸、比例及深色背景一致。

| Telemetry illustration | Preferences illustration |
|---|---|
| ![Telemetry](docs/illustrations/telemetry.svg) | ![Preferences](docs/illustrations/preferences.svg) |

| Controls illustration | Dialog illustration |
|---|---|
| ![Controls](docs/illustrations/controls.svg) | ![Dialogs](docs/illustrations/dialogs.svg) |

## Features／功能

- Dark-only Material 3 Expressive Surface、分段設定列及 Tonal 圖示。
- 緊湊遙測排版，保留原生訊號配色與 Customize Ranges 語義。
- 共用 Switch、Outlined 原生輸入框、按鈕、Dialog 及 Popup 樣式。
- 不透明水平側滑導航，尊重系統動畫設定。
- Data Metrics 的 Default／Match Cell Colors 模式。
- 動態 View 的呈現相容性；載波識別及補全由 NSG 與獨立功能模組負責。

## Requirements／需求

- 自行合法取得 **NSG qtrun 4.8.15**，套件 `com.qtrun.QuickTest`，作為目前實測基線。
- Android 10+ 及支援 **libxposed API 102** 的框架；只支援舊 API 者不適用。
- Theme **不需要 CC Repair 或 Tweaks** 才能使用。

不提供 NSG APK、不解鎖付費功能；帳戶、付款、授權、原生操作及網絡設定仍由宿主管理。

## Installation／安裝

1. 從權利人授權渠道取得 NSG，另行安裝相容框架。
2. 安裝本專案 Beta Release 的已簽署 Theme APK。
3. 啟用 Theme，作用域只選 NSG（`com.qtrun.QuickTest`）。
4. 強制停止並重新開啟 NSG；Data Metrics 配色位於 Settings → Display。

停用 Theme 並重開 NSG 可恢復原生外觀，不需清除資料。CI APK 未簽署，不可當成正式更新安裝。

## Compatibility／相容性

既有 build49 視覺基線實測為 **NSG 4.8.15（4081530）、Pixel 9 Pro Fold 外屏、fontScale 1.1**。build50 只改發佈包裝、聲明、原創模組圖示與版本資訊；安裝與啟動驗證仍待完成，不將舊結果改標為 build50。

4.8.14 雖有程式版本辨識，本 Beta 未完成該版本實機驗證。其他 NSG 版本、裝置及模組組合，除非明確記錄，均視為待驗證；不拿相關專案的支援宣稱代替 Theme 驗收。

## Known Issues／已知限制

實體內屏與摺疊切換、完整 Replay／多載波回歸、其餘自訂輸入框，以及所有錯誤／停用／無障礙狀態尚未完整驗證。外部系統介面維持系統主題。字體依裝置提供並有系統 fallback，沒有打包字體。剩餘條款風險見 [RELEASE-AUDIT.md](RELEASE-AUDIT.md)。

回報請附 NSG、Theme、Android、框架版本及裝置型號、最小重現步驟；不要提交 IMEI、IMSI、ICCID、Service ID、帳戶密碼、敏感位置截圖或完整場測紀錄。敏感事項依 [SECURITY.md](SECURITY.md) 處理。

## Related Projects／相關專案

- [NSG CC Repair](https://github.com/mkdls/NSG-CC-Repair)：獨立載波顯示修復模組，已公開，採 **GPL-3.0-only**；其原始碼不包含於 MIT Theme。
- [NSG Tweaks](https://github.com/h3nnes/nsg-tweaks)：獨立 NSG 功能及介面擴充模組；需求與授權請依該專案說明。

三者為獨立模組，可按需要搭配，Theme 不依賴另外兩者。相容性只以實際驗證版本為準，不保證任意組合；不將其他模組的修復／擴充功能描述為 Theme 功能。Signaling Export、Idle SCC 等其他功能模組亦不打包。

## Building from Source／編譯

JDK 17+; Android SDK platform **36.1**, Build Tools **36.0.0**. Configure ANDROID_HOME or an untracked local.properties. Gradle Wrapper 8.13, AGP 8.13.1 and compile-only libxposed API 102.0.0 are pinned. No host APK/source is a build input.

```sh
./gradlew --no-daemon :app:assembleRelease :app:lintRelease
```

Windows: `gradlew.bat`. Output: `app/build/outputs/apk/release/app-release-unsigned.apk`. CI produces an unsigned artifact. Keys and passwords stay outside the repository and CI; release signing is private. Byte-identical signed reproducibility is not claimed. See [BUILD-RECORD.md](BUILD-RECORD.md).

## License and Disclaimer／授權與聲明

原創 Theme 程式及圖示採 MIT，第三方資源維持各自授權，見 [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) 與 [licenses](licenses/)。沒有整合 CC Repair GPL 原始碼或改標為 MIT。

本專案並非 QTRUN 或 Google 開發、贊助或認可；相關商標歸權利人所有。不分發宿主 APK、專有資源、帳戶資料或付費解鎖。免責聲明不能代替權利或合約依據；權利回報見 [RIGHTS-AND-CONTACT.md](RIGHTS-AND-CONTACT.md)，貢獻方式見 [CONTRIBUTING.md](CONTRIBUTING.md)。
