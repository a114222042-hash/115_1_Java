# 第 10 週實驗報告：過載與多型

## 一、實驗環境

- 開發工具：IntelliJ IDEA
- Java 版本：JDK 24
- 專案名稱：HomeWork_Abstract
- AI 協作工具：ChatGPT

## 二、TODO 1～3：報表過載

在 SampleReport.java 中新增 Rover 與 int 版本的 print 方法，並讓 SampleSource 版本轉交 int 版本處理。

| 測試階段 | 重型探測車 | 樣本盒 | 空盒 |
|---|---|---|---|
| 修改前 | 樣本數=6 | 樣本數=4 | 樣本數=0 |
| TODO 1 完成 | 樣本數=6 能源=8 | 樣本數=4 | 樣本數=0 |
| TODO 2 完成 | 樣本數=6 | 樣本數=4 | 樣本數=0 |
| TODO 3 完成 | 樣本數=6 | 樣本數=4 | 樣本數=0 |

新增 Rover 版本後，編譯器會優先選擇較具體的 Rover 型態，因此原本的報表多出了能源。將呼叫端改為 SampleSource 參考後，即可恢復共用報表格式。

## 三、TODO 4：六個過載呼叫

| 呼叫順序 | 引數型態 | 選擇的方法 | 預期結果 | 實際結果 |
|---|---|---|---|---|
| 1 | Rover | print(String, Rover) | 樣本數=6 能源=8 | 相符 |
| 2 | SampleSource | print(String, SampleSource) | 樣本數=6 | 相符 |
| 3 | SampleTray | print(String, SampleSource) | 樣本數=4 | 相符 |
| 4 | SampleTray | print(String, SampleSource) | 樣本數=0 | 相符 |
| 5 | int | print(String, int) | 樣本數=7 | 相符 |
| 6 | int | print(String, int) | 樣本數=0 | 相符 |

另外將樣本盒數量由 4 改為 9，實際輸出為樣本數=9，其餘五行不變。確認程式沒有將樣本數寫死，測試後恢復為 4。

## 四、AI 除錯與驗證

使用教師提供的模擬 AI 程式，在獨立的 ai-check 副本進行測試。

修正前：
- 第一行：重型探測車 樣本數=6 能源=8
- 第二行：重型探測車 樣本數=6 能源=8

錯誤原因：
呼叫端原本選擇 print(String, SampleSource)，但方法內部使用 instanceof 和強制轉型，將呼叫轉交給 print(String, Rover)，導致第二行錯誤顯示能源。

修正方式：
移除共用報表中的型別判斷與強制轉型，保留 print(label, source.getSamples())。

重新編譯並執行相同的 SampleOverloadDemo。

修正後：
- 第一行：重型探測車 樣本數=6 能源=8
- 第二行：重型探測車 樣本數=6
- 其餘四行均符合預期。

## 五、課後作業：樣本快速查詢

在 SampleReport.java 新增單參數方法：

public static void print(SampleSource source) {
print("快速查詢", source);
}

建立 QuickSampleDemo.java 進行測試。

| 呼叫方式 | 引數個數 | 預期結果 | 實際結果 |
|---|---|---|---|
| SampleReport.print(rover) | 1 | 快速查詢 樣本數=6 | 快速查詢 樣本數=6 |
| SampleReport.print(empty) | 1 | 快速查詢 樣本數=0 | 快速查詢 樣本數=0 |

即使 rover 的宣告型態是 Rover，由於呼叫時只有一個引數，編譯器仍會選擇 print(SampleSource)。該方法再轉交共用報表，因此只顯示樣本數，不顯示能源。

## 六、回歸測試

| 測試程式 | 預期結果 | 實際結果 | 判定 |
|---|---|---|---|
| SampleReportDemo | 三行，樣本數6、4、0 | 相符 | 通過 |
| SampleOverloadDemo | 六行報表 | 相符 | 通過 |
| CompareMissions 一般車 | 能源6、樣本5、行動3 | 相符 | 通過 |
| CompareMissions 重型車 | 能源8、樣本6、行動2 | 相符 | 通過 |
| QuickSampleDemo | 樣本數6、0 | 相符 | 通過 |

## 七、學習心得

透過本次實驗，我了解方法過載與方法覆寫的差異。過載是在編譯時依照引數個數與宣告型態選擇方法，而覆寫則是在執行時依照實際物件決定執行的方法。

本次也學習到，即使 AI 提供的程式可以正常編譯，執行結果仍可能不符合需求。因此必須實際測試、找出錯誤原因，並在修正後重新執行相同案例，才能確認程式的正確性。