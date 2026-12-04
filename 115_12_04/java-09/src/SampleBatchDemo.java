public class SampleBatchDemo {
    public static void main(String[] args) {
        SampleBatch batch = new SampleBatch(3, 8);
        SampleBatch empty = new SampleBatch(0, 0);

        SampleReport.print("混合樣本", batch);
        SampleReport.print("空盒", empty);
        SampleReport.print("再次讀取", batch);
    }
}
