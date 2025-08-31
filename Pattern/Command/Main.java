package Pattern.Command;

public class Main {
    public static void main(String[] args) {
        AirConditioner ac = new AirConditioner();
        MyRemoteControl myRemoteControl = new MyRemoteControl();
        myRemoteControl.setCommand(new TurnOnAC(ac));
        myRemoteControl.execute();
    }
}
