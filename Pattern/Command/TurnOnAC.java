package Pattern.Command;

public class TurnOnAC implements ICommand{
    AirConditioner ac;
    public TurnOnAC(AirConditioner ac){
        this.ac = ac;
    }
    @Override
    public void execute() {
        ac.turnOn();
    }
}
