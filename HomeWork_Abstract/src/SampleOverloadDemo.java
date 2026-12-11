public class SampleOverloadDemo {

    public static void main(String[] args) {

        Rover rover = new HeavyRover(20, 0);
        Mission mission = new Mission(rover);
        mission.run(new int[] {1, 1, 2});

        // TODO 4：六個過載呼叫
        SampleSource source = rover;

        SampleReport.print("重型探測車", rover);
        SampleReport.print("重型探測車", source);
        SampleReport.print("樣本盒", new SampleTray(4));
        SampleReport.print("空盒", new SampleTray(0));
        SampleReport.print("手動清點", 7);
        SampleReport.print("手動清點", 0);
    }
}