public class QuickSampleDemo {

    public static void main(String[] args) {

        Rover rover = new HeavyRover(20, 0);
        Mission mission = new Mission(rover);
        mission.run(new int[] {1, 1, 2});

        SampleTray empty = new SampleTray(0);

        SampleReport.print(rover);
        SampleReport.print(empty);
    }
}