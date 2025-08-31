package Pattern.Command;

public class MyRemoteControl {
    ICommand command;
    public void setCommand(ICommand command){
        this.command = command;
    }
    public void execute(){
        command.execute();
    }
}
