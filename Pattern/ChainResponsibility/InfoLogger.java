package Pattern.ChainResponsibility;

public class InfoLogger extends Logger{
    public InfoLogger(){

    }
    public InfoLogger(Logger logger){
        super.setNextLogger(logger);
    }
    public void log(int logLevel, String message){
        if(logLevel == 3){
            System.out.println("INFO "+message);
        }
        else super.log(logLevel, message);
    }
}
