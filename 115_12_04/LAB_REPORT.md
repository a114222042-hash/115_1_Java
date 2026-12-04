
# Week 09 LAB REPORT

## 一、本週作業

完成 TODO 1～4，並新增 SampleBatch.java 和 SampleBatchDemo.java。

## 二、預測與實際結果

| 測試項目 | 預期結果 | 實際結果 |
|---|---|---|
| 第一批 3、第二批 8 | 11 | 11 |
| 兩批皆為 0 | 0 | 0 |
| 再次讀取 | 11 | 11 |

實際輸出：

混合樣本 樣本數=11
空盒 樣本數=0
再次讀取 樣本數=11

預期與實際結果一致。

## 三、漏算分析

如果漏算第一批，結果會是 8。
如果漏算第二批，結果會是 3。
正確結果應為 11，因此可以判斷是否漏算。

## 四、抽象類別與介面

Rover 使用抽象類別，讓不同探測車共用基本功能，並由子類別決定探索產量。

SampleBatch 實作 SampleSource 介面，不需要繼承 Rover，也能使用相同的報表方法。

## 五、執行結果

- CompareMissions：成功。
- SampleReportDemo：成功。
- SampleBatchDemo：成功。

三個程式皆正常結束，Exit code 為 0。
