// 類別：SampleReport（樣本報表）
// 意義：地面站的共用報表工具。
// 作用：用一個 static 方法印出任何樣本來源的樣本數，每次一行。
public class SampleReport {
    // TODO 4：寫共用的 print 方法。從收到的來源讀取數量。
    // print：印出一行「標籤 樣本數=數量」。
    // 參數型態用介面 SampleSource，探測車和樣本盒都能傳進來；只讀取，不改任何狀態。
    public static void print(String label, SampleSource source) {
        System.out.println(label + " 樣本數=" + source.getSamples());
    }
}
