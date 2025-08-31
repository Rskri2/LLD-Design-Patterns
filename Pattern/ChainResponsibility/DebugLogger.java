package Pattern.ChainResponsibility;

public class DebugLogger extends Logger{

    public  DebugLogger(){

    }
    public  DebugLogger(Logger logger){
        super.setNextLogger(logger);
    }
    public void log(int logLevel,String message){
        if(logLevel == 1){
            System.out.println("DEBUG "+ message);
        }else super.log(logLevel, message);
    }
}
