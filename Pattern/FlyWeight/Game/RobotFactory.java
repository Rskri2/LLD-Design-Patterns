package Pattern.FlyWeight.Game;

import java.util.HashMap;
import java.util.Map;

public class RobotFactory {
    private static final Map<String, Robot> robotMap = new HashMap<>();

    public static Robot getRobot(String type){
        if(robotMap.containsKey(type)){
            return robotMap.get(type);

        }
        if(type.equals("HUMANOID")){
            Sprites humanoidSprite = new HumanoidSprite();
            Robot robot = new HumanoidRobot("HUMANOID", humanoidSprite);
            robotMap.put(type, robot);
            return robot;
        }
        return null;
    }
}
