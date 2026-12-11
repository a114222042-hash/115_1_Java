public class SampleReport {

    // 共用報表
    public static void print(String label, SampleSource source) {
        print(label, source.getSamples());
    }

    // 車輛詳報
    public static void print(String label, Rover rover) {
        System.out.println(label + " 樣本數=" + rover.getSamples()
                + " 能源=" + rover.getEnergy());
    }

    // 整數版本
    public static void print(String label, int samples) {
        System.out.println(label + " 樣本數=" + samples);
    }

    // 課後作業：樣本快速查詢
    public static void print(SampleSource source) {
        print("快速查詢", source);
    }
}