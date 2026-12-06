> **2026-12-06 最新選圖審查：** build50 已安裝及載入，實機截圖與六組對照已完成，詳見 [SCREENSHOT-AUDIT.md](SCREENSHOT-AUDIT.md) 與 [Gallery](GALLERY.md)。本次展示方案取代下文舊示意圖／不含宿主截圖方案。程式碼與 APK 既有審查不重做；實機測試僅限列明範圍。新素材已逐圖遮蔽及核對，展示權仍為 UNKNOWN，並非已確認侵權或取得許可。使用者已批准一般 Beta 發佈，但最新要求先確認實機展示；Repository 保持私人，Release 保持草稿。

# RELEASE-AUDIT — NSG-M3-Theme 2.0.0 Beta

審查日期：**2026-12-06，Asia/Hong_Kong**。這是可追溯的技術、來源與條款風險審查，不是法律意見、法院結論或權利人許可。

**最終風險建議：可有條件進行公開 Beta，待使用者確認（CONDITIONAL BETA RECOMMENDATION / GENERAL BETA AUTHORIZED; SCREENSHOT PREVIEW REVIEW PENDING）。** 未發現足以確認本專案侵權或違約的證據；不把缺少明示許可等同侵權。仍有具體但適用性未定的契約風險，不宣稱法律安全或零風險。採獨立乾淨快照、完整聲明、原創示意圖及 Pre-release 等措施後，可供使用者決定是否接受剩餘風險。這項建議取代前版全面 NOT CLEARED 判斷；本輪仍不公開 Repository 或 APK。原私人 Repository 保留，沒有改可見性、重寫歷史、刪除附件、建立公開遠端或發佈 Release。

## 1. 基線、範圍及狀態定義

- build49 APK SHA-256：`c5ef6095de6b3afe6e422118da2ffddbaef62ef3728d2ec625a25d0a3dd9add0`。
- build49 source ZIP SHA-256：`acea1843bee896b6bb2042f4ec0825eea01af19054dba5263f47562167462bbd`。
- 已另存 build49 APK、source ZIP、驗證摘要及原始 build49 報告；新快照沒有覆寫這些基線。
- 本次準備版為 **2.0.0-beta.1 / build50**，只變更資源、授權、版本及發佈文件；UI Java 邏輯未改。本次已安裝 build50 並完成有限啟動與畫面核對；詳見新選圖審查。
- PASS：限該列已列出的可觀察證據，不代表全面法律或功能認證。
- NEEDS ACTION：已發現問題或必須執行的處理；註明已修正／仍待處理。
- UNKNOWN：資料不足，不能當作通過。Beta 功能限制另列，不改寫為 PASS。

## 2. 核心決策表

| ID | 狀態 | 具體檔案／證據 | 結果及處理建議 |
|---|---|---|---|
| T1 | UNKNOWN（適用 EULA／單純未取得明示許可須分開） | NSG 4.8.15 Notes & Terms；S1、S2 | 已讀內容未見直接禁止獨立 Theme Hook 的條款，也未見 QTRUN 明示許可；前者不是完整條款已確認，後者本身不是侵權證據。不再僅以沒有許可作絕對公開阻擋；保留條款不完整風險。 |
| T2 | UNKNOWN（有具體條文依據的剩餘契約風險） | Google Play ToS §4，S4 | 修改 Content／協助規避安全功能的限制確實存在；本機測試為 qtrun 版，不能直接推論 Play 條款適用或不適用。需先建立渠道、合約及 runtime 外觀 Hook 的涵蓋範圍，尚不能確認違約。不提供修改宿主、繞過保護或渠道迴避指引。 |
| T3 | PASS（範圍辨識） | Google Play DDA，來源 S5 | DDA 是 Google Play 開發者的分發合約，不能當成 QTRUN 授權，也不能直接套作 GitHub Theme 的授權。本輪無 Play 上架。 |
| T4 | NEEDS ACTION（已採避險措施） | SCREENSHOT-AUDIT.md | 舊示意圖方案已撤回，改用新審閱實機截圖；逐圖敏感資訊核對與展示權評估見 SCREENSHOT-AUDIT.md，公開前等候使用者確認。 |
| H1 | NEEDS ACTION（公開快照已處理；舊歷史仍保留私人） | 舊 docs/MD3-BATCH22.md，歷史 blob e4ed46287163ac7938e10a29e22a8882395fd5ca | 發現實機 ADB 序號。現行開發文件已遮蔽；Beta 白名單完全排除此文件及所有歷史。不得直接把舊私人 Repository 改 Public。回退 archive 原件保留私人。 |
| H2 | NEEDS ACTION（公開快照已處理） | 舊 docs/screenshots/candidate-home.png、build37-drawer.png、build40-drawer.png、md3-drawer.png | 部分舊圖仍有無線小區／場測背景數值，可揭露場測環境。全部舊媒體排除，本次候選連兩張空白 Account crop 亦排除，只保留原創示意圖。 |
| H3 | PASS（限定可達 refs） | 私人 mkdls/NSG-M3-Theme mirror、API 分支／Tag／Release 清單 | 帳號 mkdls，private=true；1 個 main 分支、0 tags、5 commits、150 個唯一 blob。所有可達 blob 已掃描；git fsck 通過；未發現金鑰標記或常見 Token 模式。不能由此保證任何內容皆無敏感資料。 |
| H4 | PASS（限定目前可見物件） | LFS pointer 掃描、既有 1 個草稿 Release／4 附件 | 可達 Git blob 無 LFS pointer，無可追溯 LFS payload 需搬移。兩個 APK／兩個 checksum 附件均下載核對；草稿保留，未替換或公開。 |
| H5 | UNKNOWN（不搬入新快照） | 舊歷史的 3 個 MP4、已刪除／不可見遠端物件 | 已盤點影片並掃描其檔案，不宣稱所有歷史影片每幀隱私驗收。無法檢查伺服器未暴露的刪除物件／舊 refs。舊 repo 保持私人；新快照不含影片或 Git 歷史。 |
| P1 | PASS（包裝檢查） | docs/APK-AUDIT-BETA.json；app/src/main；APK ZIP/DEX | 無 NSG APK、Smali／宿主 source tree、原生 .so、字體或私人功能模組；所有定義類別屬 Theme。 |
| P2 | PASS（實作範圍檢查） | ThemeModule.java、ThemeSettings.java、SecondarySurfaces.java、SignalRenderer.java | Hook 目標是 View binding／inflation／繪圖／Window／動畫／原生區間與 Theme 自己的偏好。沒有支付／授權驗證結果覆寫、網絡控制或 NV 操作。Popup 只處理視窗呈現，未改 Menu item/action 邏輯。 |
| P3 | PASS（有限比對） | 28 個 Theme Java 檔、NSG 4.8.15 的 2,693 個本機反編譯 Java 參考檔 | 8 個連續非平凡正規化程式行且總長 >240 字元的精確比對，未發現相同區塊。此方法不能排除改寫／更短片段，亦不建立全部歷史作者權利；專有參考檔完全不進快照。 |
| P4 | PASS（限定目前 source／APK） | AndroidManifest.xml、MetricsColors.java、OutlinedField.java | 無權限宣告、Theme 自有網絡 client、帳戶／付款 client 或輸入內容記錄。Theme 只持久化自己的配色偏好。模組在宿主程序內執行，不能用「無權限宣告」推論整個宿主無權限。 |
| F1 | PASS（不再分發字體） | ThemeFonts.java；APK/resource inventory | 只向 Android 請求 google-sans、roboto-flex／預設字體，沒有字體二進位；不需要替換字體或觸發排版回歸。 |
| F2 | UNKNOWN（非本次打包阻擋） | 使用者裝置實際 system font | 未提取系統字體，故不宣稱其檔案版本／OFL 授權。名稱不能確認來源。官方 Google Sans／Flex OFL 僅作官方開源發行參考，不回溯授權其他舊檔。 |
| L1 | PASS | docs/UPSTREAM-PROVENANCE.json、docs/material-symbols、MaterialSymbols.java | 23 SVG 路徑均與固定官方 commit 相符；Apache-2.0 原文保留；嵌入／改造聲明補齊。原創幾何 additions 與第三方 path data 區分。 |
| L2 | PASS | licenses/、THIRD_PARTY_NOTICES.md、assets/licenses/ | libxposed、Tweaks MIT、完整 Gradle LICENSE 及官方字體 OFL 參考均核對，source 與 APK 有完整必要聲明。MIT 範圍排除第三方資源及宿主。 |
| L3 | PASS（包裝範圍） | app/build.gradle.kts、docs/BUILD-DEPENDENCIES.txt、Gradle dependency report | releaseRuntimeClasspath 無依賴；libxposed compileOnly 不進 APK。AGP／SDK／JDK 為外部建置工具，僅列版本與外部條款，不把整套工具封裝再分發。 |
| B1 | PASS | app/src/main/res/drawable/ic_module.xml、AndroidManifest.xml | 新增自行繪製幾何圖示，未使用 NSG／Google Logo 當模組品牌。宿主品牌圖只在執行中沿用，沒有提取檔案進 source/APK。 |
| B2 | PASS | README.md、README.zh-TW.md、BETA-RELEASE-NOTES.md | 清楚標示非官方、不提供宿主、不解鎖付費功能、實測僅 4.8.15 外屏及其他限制；免責聲明不是法律許可。 |
| Q1 | PASS（本機） | BUILD-RECORD.md、Gradle Wrapper／checksum／Actions SHA pins | 乾淨 source 以離線快取獨立編譯、Lint 及簽署通過；不需要私人模組／宿主建置輸入。無 byte-identical 宣稱。 |
| Q2 | UNKNOWN（Beta 技術限制） | .github/workflows/build.yml | 工作流程已完成但未推送／未在 GitHub 執行；乾淨網絡下載、另一 OS 建置尚未驗證。沒有標記 CI PASS。 |
| Q3 | UNKNOWN（Beta 功能限制） | README、build49 既有結果 | 實體內屏、完整 Replay／多載波、剩餘 Search／Lock／錯誤／無障礙狀態未完整測；build50 已完成有限安裝、啟動及選定畫面核對，不能外推成完整回歸通過。 |
| R1 | NEEDS ACTION（公開前） | BETA-RELEASE-NOTES.md；本機 artifacts | T1/T2/T4 處理並由使用者確認後，才可另建公開 Repository、推送乾淨快照／建立 tag／上傳 Release。原私人 repo 不轉 Public。 |

## 3. NSG 條款現場核對

本輪實際開啟 NSG 4.8.15 的 Purchase → Notes & Terms。完整文字由 UI hierarchy 取得，並擷取畫面；均只存私人審查目錄。內容涉及商業使用、終端差異、付費功能綁定已付款裝置、Log 後處理、使用風險、隱私及支援。此頁並未提供完整第三方修改／逆向／再分發約定，不能推導出默許。

Settings 的 About 項顯示版本及 qtrun 版權資訊；點入是 QTRUN 聯絡 Dialog，沒有更完整的模組授權文字。本輪沒有登入、購買、兌換、提交付款或接受新條款。

S2 官方手冊只說明官方取得管道及免費／付費服務；S3 官方隱私頁是資料處理說明，不是模組授權。Google Play 商店列出 QTRUN 與官方隱私連結，不能代替適用 EULA。

Google Play ToS 的 §4 對內容修改、再分發、保護措施及公眾展示有規範；它也指出 Provider 可有附加 EULA。本輪取得的是英文／美國頁面，HK 請求仍回到該版本，故**沒有確認使用者實際帳戶地區、取得 NSG 的渠道或適用法域**。不把 Google 自家服務的一般逆向條款直接當成 QTRUN EULA。

下一步是取得適用完整版條款及權利人對獨立外觀 Hook／相容性識別資訊／展示圖的書面立場，或進行適當的法律評估。未代替使用者寄信或聯絡權利人。參見 docs/PUBLISHER-QUESTIONS.md。

## 4. 不同作法的風險界線

| 作法 | 本專案實際狀態 | 判斷界線 |
|---|---|---|
| 獨立 LSPosed appearance module | 分開 APK、只含 Theme 實作 | 技術上獨立，不自動等於契約／法律許可。 |
| 類別／方法／資源名稱等相容性 metadata | 用反射定位原生 View、field、method，保留操作事件 | 說明其必要性與範圍；不能由其他公開模組存在推定已獲授權。 |
| 複製宿主 Java／Smali | 未打包 host source；有限 exact-block 比對未命中 | 未聲稱算法能證明完全獨立創作；無法重建全部歷史作者權利。 |
| 分發宿主 APK、.so、圖片、字體 | 本 source／APK 不含這些 host payload | 截圖內宿主 UI 另有展示權問題，與抽取資源不是同一件事。 |
| 修改授權／付款或付費解鎖 | 未發現相關 Hook；未加入任何修改 | 禁止把這類程式碼或私人模組加入公開快照。 |

## 5. 字體、圖示及授權來源

詳見 THIRD_PARTY_NOTICES.md、licenses/ 及 docs/UPSTREAM-PROVENANCE.json。Google Sans 和 Google Sans Flex 的官方 Google Fonts 發行確認使用 OFL-1.1；這不代表同名的任何檔案都可再分發。本模組完全沒有字體檔，故本輪保留 runtime 字體選擇，不進行字體替換。

Material Symbols 使用固定 commit 的 23 個 SVG 與 path data。Google Sans Flex 並非目前依賴，Roboto Flex 僅是裝置字體 fallback。Gradle Wrapper JAR、兩個 wrapper script 與官方 8.13 tag 相符，JAR hash 亦與 services.gradle.org 校驗值相同。沒有把 APK 簽署金鑰、密碼或 lineage 私人檔案加入 source。

## 6. 私人 Git、附件及敏感資料

已以 GitHub API 核對所有目前列出的 branch/tag/release，並 clone --mirror、fsck 及掃描所有可達 blob。沒有改寫舊歷史；本機保留 mirror，另備份 build49。掃描範圍包含私鑰標記、常見 Token、工作站路徑、裝置／訂閱識別模式及已知裝置序號；結果不包含原始敏感值。

30 張歷史圖已做聯絡表人工檢視；舊 main／Drawer 圖含無線小區資料，故不能把「Service ID 遮蔽」誤當成所有場測資料都已處理。歷史影片未獲逐幀公開許可驗收，亦一律排除。pattern scan／縮圖檢視都不是零風險保證。

現有草稿 Release 有 build40 APK／checksum 與更早 candidate APK／checksum。兩個 APK 分別為 75／68 個 Theme 命名空間類別，無字體／native／host APK／key payload；checksum 已與下載檔比對。它們是舊候選，不是此次 Beta，沒有改名冒充新版本。

前版兩張空白 Account crop 已自候選快照移除並私人保存。候選只展示原創元件示意圖，明確標註不是實機截圖，不以示意圖證明功能或視覺驗收。

## 7. 來源與查閱紀錄

以下皆於 2026-12-06 核對；版本可變者已記錄查閱日，Git 資源另以 immutable commit／SHA-256 固定。這裡是來源索引，不把整份宿主專有條款複製進公開包。

| ID | 原始來源 | 版本／適用範圍及限制 |
|---|---|---|
| S1 | NSG 4.8.15（4081530）Purchase → Notes & Terms；Settings → About | 手機 UI 真正顯示內容；未確認是否涵蓋所有 EULA。原文 XML／截圖保留私人。 |
| S2 | https://www.qtrun.com/help/Fundamentals.html ; https://www.qtrun.com/eng/ | QTRUN 官方產品／手冊；沒有明示模組許可。 |
| S3 | https://www.qtrun.com/privacy.html → https://www.qtrun.com/eng/privacy/ ; https://play.google.com/store/apps/details?id=com.qtrun.QuickTest | 官方隱私／商店來源；不當成程式碼或品牌授權。 |
| S4 | https://play.google.com/intl/en-us_us/about/play-terms/index.html | 頁面標示 2026-11-17，尤其 §4。屬所取英文版本，帳戶／渠道／法域適用性仍待確認。 |
| S5 | https://play.google/developer-distribution-agreement.html | 所取得 DDA 頁面標示 2025-09-15；開發者對 Google Play 的分發合約，不是 QTRUN EULA。 |
| S6 | https://policies.google.com/terms?hl=en | 所得 US 版本標示 2026-07-30；Google 服務條款，不直接授權 NSG 修改。 |
| S7 | https://github.com/googlefonts/googlesans ; https://github.com/google/fonts/blob/main/ofl/googlesans/OFL.txt | Google Fonts commit 4662aa00aa3cbe69de11428b65ead922c2ab9683 的 OFL／metadata 已下載；不是系統字體 binary 授權證明。 |
| S8 | https://github.com/google/fonts/tree/main/ofl/googlesansflex | 同 commit 的 Google Sans Flex OFL／metadata 參考；沒有字體 payload。 |
| S9 | https://github.com/google/material-design-icons | commit 10ecc14790612ca8fd164e3f4ffe9c16fc50d5b7；23 SVG／LICENSE 精確核對。 |
| S10 | https://github.com/libxposed/api/tree/102.0.0 | commit 45e7c5cfe54725b6d828d8b7be65e22ce60c67e4；compileOnly API 102，Apache-2.0。 |
| S11 | https://github.com/h3nnes/nsg-tweaks/tree/ec871bce7098b18c2bc7c1826014c19bf5ae62fb | v12 已知相容性參考；MIT 授權及著作權行已核對。 |
| S12 | https://github.com/gradle/gradle/tree/v8.13.0 ; https://services.gradle.org/distributions/gradle-8.13-wrapper.jar.sha256 | commit 073314332697ba45c16c0a0ce1891fa6794179ff；wrapper 與完整 LICENSE 比對。 |

## 8. 交付與公開閘門

準備檔：雙語 README、LICENSE／第三方清單與 licenses、CHANGELOG、SECURITY、CONTRIBUTING、Issue Templates、固定 commit 的 Actions、完整 Wrapper、編譯紀錄、原創元件示意圖、BETA-RELEASE-NOTES.md、source ZIP 與 signed APK／SHA-256。詳見 BUILD-RECORD.md 與檔案 manifest。

Release Notes 是**本機草稿**，不是已建立的新 GitHub Release；舊 GitHub 草稿與私人 Repository 維持原狀。本輪無 push、tag、release publish 或 visibility change。

公開前必須：確認舊歷史不公開，並完成本次具體實機選圖審閱 → 核對最終 bytes、聲明及回報渠道 → 向使用者揭露 T1/T2 剩餘風險與 Beta 未驗證範圍 → 取得明確確認 → 另建乾淨公開 repo 並以 Pre-release 發佈。若出現具體適用禁令、有效權利主張或敏感資料，暫停發佈並處理。缺少明示許可本身不再是絕對阻擋；未知適用性仍保持 UNKNOWN。

## 9. 最終風險分級及社群先例（2026-12-06 補充）

本輪只重評發佈風險與文件，不重跑已完成技術審查。保存前版報告與 source ZIP 私人副本；build50 APK 未變。

| 分類 | 判斷與證據 | 剩餘處理 |
|---|---|---|
| 已確認侵權／條款違反 | 本次已知資料中未確認；不是法院認定無侵權，也不是保證不存在 | 不將負面證據不足改寫為法律 PASS |
| 有具體依據的法律風險 | S4 §4 限制修改 Content，另限制協助規避保護；如果宿主取得渠道、適用契約及 Hook 行為落入條款，可能有契約爭議。獨立分發原創 APK 與分發被修改宿主有事實差別，但前者不自動排除 runtime 修改風險 | 中等、適用性未定的契約風險；採外觀限定、無繞過、如實揭露、接受具體權利主張後評估；不以 MIT／Pre-release 消除條款 |
| 尚未確認的問題 | 完整渠道／地區 EULA、runtime 修改的法律定性、相關分析的法定例外、品牌混淆判準，尚無足夠證據作定論 | 保持 UNKNOWN；發佈者若要求更高確定性，可尋求書面澄清或法律審閱，不把它一律當作必須取得許可 |
| 單純無明示許可 | 未取得 QTRUN／Google 對本專案的認可 | 本身既不是侵權證據，也不是免責依據；不再獨立阻擋公開 |
| 著作權／資源分發 | 依既有有限技術審查，未發現宿主實作／資源重新打包；已保留第三方聲明 | 直接複製／分發風險相對較低但非零；有限比對不能證明全部作者權利 |
| 商標／暗示合作 | 相容性名稱、原創圖示、明確非官方聲明；不使用官方 Logo 作模組品牌 | 降低混淆，不能保證所有法域均無爭議；收到具體名稱異議再審 |
| 申訴／下架／支援 | 公開後仍可能收到權利主張、下架要求及錯誤回報 | 設公開非敏感權利回報入口；機密資料使用另行確認的私人渠道；依證據評估，不預先承認或否認所有主張 |

### 公開專案先例

來源 S13：h3nnes/nsg-tweaks 的 README、LICENSE、v12.0 Release，2026-12-06 查閱。README 自述為 LSPosed 擴充，列明宿主 qtrun 4.8.14／框架依賴及安裝步驟，以 NSG 名稱描述相容對象並連結宿主商店；MIT 只授予其軟體權利。v12.0 Release 發佈模組 APK，標示非 prerelease。已讀 README 未見 QTRUN 書面許可或正式認可聲明；不推論作者沒有其他協議。它是社群發佈先例，不是司法先例或 QTRUN 許可，也不驗證其內容合法性。本專案採更明確非官方聲明、無宿主圖片及 Beta 限制；不複製其品牌資源、程式碼或其 4.8.14 支援宣稱作本專案測試證據。

S13 原始來源：https://github.com/h3nnes/nsg-tweaks 、https://github.com/h3nnes/nsg-tweaks/blob/master/LICENSE 、https://github.com/h3nnes/nsg-tweaks/releases/tag/v12.0 。本機保留當次原文、API 回覆及 SHA-256；本輪沒有重新審查對方全部 APK／歷史，不能推論對方所有 Release 均無宿主資料。

### 確實存在的條款及適用理由

S4 §4 Restrictions 有原文片段：**“attempt to modify any Content obtained through Google Play”**。這是具體的修改限制，不能因 Theme 不重新分發宿主便忽略；也不能跳過渠道、同意及行為涵蓋範圍的判斷，直接定性本專案違約。該節另涉及再分發、公開展示與規避保護，公開展示限制本身有不侵害著作權／其他權利的例外，前版未充分說明此點，現予補正。本次改用必要範圍的實機截圖，剩餘展示權風險見 SCREENSHOT-AUDIT.md；既有 Theme 實作未發現授權／付費保護繞過。未找到已確認適用本專案、明確禁止所有獨立外觀 Hook 的 QTRUN 專項條款；此處是證據範圍限制，不是宣稱任何條款都不存在。

### 十項方案評估

1. 保留私人歷史：採用；禁止直接轉公開。
2. 乾淨 build50 快照：採用；不帶原工作區與宿主資料。
3. 原創程式 MIT：採用；第三方權利分開。
4. 第三方聲明：保留，隨 source／APK 發佈。
5. 原創圖示／非官方聲明：保留；不用宿主／Google Logo 暗示合作。
6. 展示素材：抽象示意圖已撤回，改用新 build50 實機截圖；見獨立選圖審查，等待展示確認。
7. 無宿主 APK／專有資源／私人模組／繞過內容：沿用已完成審查。
8. GitHub Pre-release 2.0.0-beta.1：建議採用；只標示成熟度，不產生法律豁免。
9. 相容性及已知限制：補充 build50 的有限實機核對，不宣稱未測項目 PASS。
10. 權利回報：已補 RIGHTS-AND-CONTACT.md，非敏感事項走公開 Issues；未配置私人渠道不假稱已啟用。

**建議：在上述措施維持、使用者理解 T1/T2 不確定性並明確確認後，可合理採用較低暴露的公開 Beta 方案。** 這是有條件的發佈風險建議，不是「已取得合法許可」證明，亦不應稱為零風險。若使用者不接受契約不確定性，則繼續私人測試並取得澄清。此輪等待確認，不執行公開動作。

## Publication authorization and related-project correction

The owner explicitly accepted the disclosed uncertainty and authorized a fresh public Beta repository and prerelease. The earlier instruction to await that permission is superseded; it is not a new legal clearance. Device checks and current-design private captures remain required before publishing.

NSG CC Repair is public at https://github.com/mkdls/NSG-CC-Repair and declares GPL-3.0-only. It is an independent project, not a private module or a Theme dependency. Related-project links do not integrate GPL source into this MIT project; no CC Repair code, repository or APK is modified. Other separate modules remain outside the distributed Theme.

The abstract gallery art has been withdrawn and privately preserved. Fresh build50 real screenshots, opaque privacy redactions and six Theme-only comparisons are now in the candidate. Host UI display rights remain unresolved; see SCREENSHOT-AUDIT.md. No raw capture, log or standalone host resource is included.

## Repository preservation during authorized publication preparation

The original repository was renamed to `mkdls/NSG-M3-Theme-Development` and verified private with the same repository identity. Its five-commit history and existing draft release/assets are preserved, with a complete Git bundle backed up privately before rename. Known local development/mirror remotes were updated to the Development URL so they do not target the newly created clean repository. Other external clones, if any, must use the Development URL explicitly.

A new `mkdls/NSG-M3-Theme` repository with a different identity was created **private for CI preparation**, using fresh history only. Required limited build50 device checks are complete. Public visibility and the prerelease await the latest owner-requested review of this concrete real screenshot showcase; no new general publication authorization is required.
