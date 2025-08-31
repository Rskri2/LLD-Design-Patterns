package Pattern.FlyWeight.Game;

public class HumanoidRobot implements Robot{
    final private String type;
    final private Sprites body;
    HumanoidRobot(String type, Sprites body){
        this.type = type;
        this.body = body;
    }

    public String getType() {
        return type;
    }

    public Sprites getBody() {
        return body;
    }

    @Override
    public void display(int coordinateX, int coordinateY) {
        System.out.println("Displaying the humanoid robot at"+coordinateX+","+coordinateY);
    }
}
