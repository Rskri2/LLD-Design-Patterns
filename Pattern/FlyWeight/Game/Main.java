package Pattern.FlyWeight.Game;

public class Main {
    public static void main(String[] args) {
        Robot robot = RobotFactory.getRobot("HUMANOID");

        robot.display(1, 2);
    }
}
