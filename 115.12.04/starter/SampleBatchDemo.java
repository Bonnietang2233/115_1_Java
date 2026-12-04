// 類別：SampleBatchDemo（兩批樣本的報表入口）
// 作用：用既有的 SampleReport.print 印出兩批樣本合計；不新增、不修改報表方法。
public class SampleBatchDemo {
    public static void main(String[] args) {
        // 案例一：兩批 3 份、8 份，預期合計 11。
        // 若漏算第一批會印 8，漏算第二批會印 3，三個數字都不同，分得出是哪一批漏了。
        SampleBatch mixed = new SampleBatch(3, 8);
        SampleReport.print("混合樣本", mixed);

        // 案例二（邊界）：兩批都是 0，預期 0。
        SampleBatch none = new SampleBatch(0, 0);
        SampleReport.print("空批次", none);

        // 案例三（一致性）：同一個物件再讀一次，預期仍是 11。
        SampleReport.print("再次讀取", mixed);
    }
}
