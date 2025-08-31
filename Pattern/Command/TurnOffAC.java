package Pattern.Command;

public class TurnOffAC implements ICommand{
    AirConditioner ac;
    public TurnOffAC(AirConditioner ac){
        this.ac = ac;
    }

    @Override
    public void execute() {
        ac.turnOff();
    }
}
