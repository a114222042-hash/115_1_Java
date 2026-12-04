# 第 9 週 AI 使用紀錄

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 課堂模擬：共用報表參數審查 | 依教材分析 Rover 和 SampleTray 如何使用同一個報表方法，預測使用 SampleSource 介面可以讀取不同物件的樣本數。 | 使用 SampleSource 作為共用參數，讓報表不需要限制物件的類別。 | 此列為依教材進行的設計分析，未另外執行錯誤版本的編譯實驗。 |
| ChatGPT：協助完成 TODO 1～4 | 提供老師的程式畫面及 TODO 要求，詢問如何修改抽象類別、抽象方法及介面。 | 建議將 Rover 改為抽象類別，讓 StandardRover 覆寫探索產量方法，並讓 Rover 和 SampleTray 實作 SampleSource。採納此建議，因為符合教材要求。 | 在 IntelliJ IDEA 修改並執行 CompareMissions，程式正常結束。 |
| ChatGPT：修正報表格式 | 提供 SampleReport 和 SampleReportDemo 的程式畫面及老師的投影片，確認報表方法與輸出格式。 | 建議使用 String label 和 SampleSource source 作為參數，讓報表同時顯示名稱與樣本數。 | 修改報表方法後，同步修正三處呼叫方式，重新執行得到樣本數 6、4、0，結果正確。 |
| ChatGPT：協助完成回家作業 | 提供第九週教材，詢問回家作業的完成方式及測試方法。 | 建議新增 SampleBatch 和 SampleBatchDemo，使用 3 和 8 測試兩批樣本合計，並測試空盒與再次讀取。採納此建議，因為能檢查漏算及重複讀取問題。 | 預測結果為 11、0、11，實際執行結果一致，Exit code 為 0。 |

## AI 使用心得

這次使用 ChatGPT 協助理解老師的作業要求、修改程式碼及檢查執行結果。我在 IntelliJ IDEA 實際操作並測試程式，確認輸出結果符合預期。透過這次作業，了解抽象類別與介面的差異，以及如何讓不同類別共用同一個報表方法。
