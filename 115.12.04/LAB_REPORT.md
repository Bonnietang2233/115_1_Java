# 第九週 LAB_REPORT

JDK：javac 27.0.1.1。程式放在 `115.12.04/starter`，在 `115.12.04` 執行 `javac -encoding UTF-8 -d out starter/*.java`。

## A 第八週基準（改 TODO 之前）

CompareMissions：
```
=== 一般探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
步驟 3: 指令=2, 結果=成功, 能源=6
指令次數[0..3]=[0, 2, 1, 0]
步數=3, 成功=3, 拒絕=0, 略過=0
最低能源=6
最終能源=6, 樣本數=5, 行動次數=3 -> 任務成功
電量百分比=30.0
=== 重型探測車 ===
=== 任務回放 ===
步驟 1: 指令=1, 結果=成功, 能源=14
步驟 2: 指令=1, 結果=成功, 能源=8
指令次數[0..3]=[0, 2, 0, 0]
步數=2, 成功=2, 拒絕=0, 略過=1
最低能源=8
最終能源=8, 樣本數=6, 行動次數=2 -> 任務成功
電量百分比=40.0
```

SampleReportDemo：
```
尚未完成
```

- 一般車兩次探索只有 4 份，所以讀到第 3 個指令（掃描）才達標，6/5/3。
- 重型車探索一次得 3 份，兩次探索後已有 6 份、成功停止，掃描沒被讀取（略過=1），8/6/2。

## B 抽象 Rover（TODO 1、2）

- TODO 1：StandardRover 加上 `@Override protected int exploreYield()`，回傳 2。
- TODO 2：Rover 改為 `public abstract class Rover`，`exploreYield()` 改為抽象方法 `protected abstract int exploreYield();`。
- 先做 TODO 1 再做 TODO 2，否則 StandardRover 還沒覆寫，會先出現「does not override abstract method」的編譯錯誤。

### 回歸檢查（改完之後）
CompareMissions 輸出與 A 段基準逐字相同：一般車 6/5/3 任務成功、讀 3 步；重型車 8/6/2 任務成功、讀 2 步、略過=1。

HeavyRoverTry：
```
鑽探: 成功 （預期 成功） 相符
鑽探後: 12/3/1/1 （預期 12/3/1/1） 相符
探索: 成功 （預期 成功） 相符
探索後: 6/6/2/1 （預期 6/6/2/1） 相符
任務完成後鑽探: 任務已停止 （預期 任務已停止） 相符
完成後狀態維持: 6/6/2/1 （預期 6/6/2/1） 相符
能源不足: 能源不足 （預期 能源不足） 相符
能源不足時狀態維持: 7/0/0/0 （預期 7/0/0/0） 相符
能源剛好足夠: 成功 （預期 成功） 相符
能源剛好足夠時的狀態: 0/3/1/1 （預期 0/3/1/1） 相符
能源耗盡後無法充電: 任務已停止 （預期 任務已停止） 相符
初始能源為零: 任務已停止 （預期 任務已停止） 相符
耗盡後狀態維持: 0/0/0/0 （預期 0/0/0/0） 相符
初始已達標: 任務已停止 （預期 任務已停止） 相符
達標後狀態維持: 20/5/0/0 （預期 20/5/0/0） 相符
```
輸出相同只能證明行為沒變；編譯器的限制要靠 B4 實驗確認。

### B4 編譯實驗（實驗一，在 experiments 副本）
- 改動：CompareMissions 第 11 行 `new StandardRover(20, 0)` 改為 `new Rover(20, 0)`。
- 本人預測：能編譯。
- 實際：
```
CompareMissions.java:11: error: Rover is abstract; cannot be instantiated
        Rover normal = new Rover(20, 0);
                       ^
1 error
```
- 預測錯誤。原因：Rover 已改為抽象類別，`exploreYield()` 沒有內容，所以不能直接建立物件，只能建立已補上產量的具體子類別（StandardRover、HeavyRover）。
- Mission 為何仍可把欄位宣告為 Rover：抽象類別可以當作宣告型態，只是不能 new。放進 Mission 的實際物件一定是 StandardRover 或 HeavyRover，呼叫 `execute` 時，探索產量依實際物件決定。

## C 共用報表（TODO 3、4）

- TODO 3a：SampleSource 宣告 `int getSamples();`，契約是回傳非負數、讀取不改狀態。
- TODO 3b：`public abstract class Rover implements SampleSource`，既有的 `getSamples()` 加上 `@Override`。
- TODO 3c：SampleTray `implements SampleSource`，`getSamples()` 回傳自己的欄位（不寫死數字）。
- TODO 4：`SampleReport.print(String label, SampleSource source)`，SampleReportDemo 呼叫三次。

SampleReportDemo：
```
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```
- 重型車：探索兩次 3＋3＝6，執行的是繼承自 Rover 的 getSamples()。
- 樣本盒、空盒：執行 SampleTray 自己的 getSamples()，分別回傳建構時的 4、0。兩個盒子印出不同的數字，表示方法是從各自的物件取值。
- SampleTray 不 extends Rover：樣本盒沒有能源、不會探索，不是一種探測車；它只是「能提供樣本數」，所以用介面接上報表。

## E 審查模擬 AI 回覆（ai/SampleReport.java）
- 模擬 AI 的報表參數型態是 `Rover`。
- 本人預測：三個呼叫中只有重型探測車能通過編譯。
- 在 ai-check 實際編譯：
```
SampleReportDemo.java:16: error: incompatible types: SampleTray cannot be converted to Rover
        SampleReport.print("樣本盒", tray);
SampleReportDemo.java:17: error: incompatible types: SampleTray cannot be converted to Rover
        SampleReport.print("空盒", empty);
2 errors
```
- 預測正確。最小修正：只把參數型態改成 `SampleSource`，輸出格式與 `source.getSamples()` 保留。
- 重測：
```
重型探測車 樣本數=6
樣本盒 樣本數=4
空盒 樣本數=0
```

## 課後作業：SampleBatch

- `SampleBatch implements SampleSource`，建構子收兩批數量（0 至 100），`getSamples()` 回傳兩批合計。
- 沿用同一個 `SampleReport.print`，沒有新增或修改報表方法。

SampleBatchDemo：
```
混合樣本 樣本數=11
空批次 樣本數=0
再次讀取 樣本數=11
```

| 案例 | 兩批數量 | 預期 | 實際 |
|---|---|---|---|
| 主案例 | 3、8 | 11 | 11 |
| 邊界：兩批皆 0 | 0、0 | 0 | 0 |
| 一致性：同一物件再讀一次 | 3、8 | 11 | 11 |

- 能抓出漏算：若漏算第一批會印 8，漏算第二批會印 3，正確是 11，三個數字都不同，所以看得出是哪一批漏了。兩批若選一樣的數字，漏算哪一批都會印同一個數，就分不出來。
- 加入 SampleBatch 後，SampleReportDemo 仍是 6、4、0，原本的車與樣本盒結果不變。

### 責任差別
Rover 用抽象類別，因為所有探測車有共同的狀態（能源、樣本、行動次數）和共同的探索流程，只有「探索產量」每種車不同；把產量設成抽象方法，新車種忘了交代產量就無法編譯。SampleBatch 不是探測車，沒有能源也不會探索，它和樣本盒一樣只需要「提供樣本數」這一個能力，所以實作 SampleSource 介面就能接上同一份報表，報表不用改。
