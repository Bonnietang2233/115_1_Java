# 第 9 週 AI 使用紀錄

| 來源與目的 | 人工草案與 Prompt 摘要 | 回覆摘要與採納理由 | 人工驗證與最小修正 |
|---|---|---|---|
| 課堂模擬（教師撰寫的 ai/SampleReport.java，非真實 AI），核對共用報表的參數型態 | 人工草案：報表要從來源讀樣本數，方法不用參數，回傳 int；車和樣本盒都要提供，讀取不會改變狀態。驗收案例：重型探測車 樣本數=6、樣本盒 樣本數=4、空盒 樣本數=0 | 模擬回覆用 `print(String label, Rover source)`。讀取寫法 `source.getSamples()` 與輸出格式可用，採納；但參數型態 Rover 會把樣本盒排除在外，拒絕這一點 | 預測：三個呼叫只有重型探測車能通過。在 ai-check 編譯，第 16、17 行出現 `SampleTray cannot be converted to Rover`，預測正確。最小修正：只把參數型態改為 `SampleSource`，其他不動。重測 SampleReportDemo 得到 6、4、0 三行。證據見 LAB_REPORT E 段 |
| 真實 AI：Claude（Anthropic），協助完成 TODO 1–4 與課後作業 | 請 AI 依講義完成 StandardRover 覆寫、Rover 改抽象並實作 SampleSource、SampleTray 實作介面、SampleReport.print，以及 SampleBatch 兩批合計 | 採納：TODO 順序 1 → 2 → 3a → 3b → 3c → 4；報表參數用介面 SampleSource；SampleTray 回傳自己的欄位而非寫死數字；SampleBatch 實作既有介面，不改報表方法；主案例自選 3、8（漏算第一批印 8、漏算第二批印 3，與正確值 11 可區分） | 改前先跑基準（SampleReportDemo 印「尚未完成」）。改後 CompareMissions 與基準逐字相同（一般車 6/5/3、重型車 8/6/2），HeavyRoverTry 15 行相符，SampleReportDemo 6/4/0。B4 實驗預測「能編譯」，實際 `Rover is abstract; cannot be instantiated`，預測錯誤。SampleBatchDemo 得 11、0、11，加入後 SampleReportDemo 仍為 6/4/0 |

不得上傳個資、帳號密碼或未授權程式。