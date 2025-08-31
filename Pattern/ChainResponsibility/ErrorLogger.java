package Pattern.ChainResponsibility;

public class ErrorLogger extends Logger{
    public ErrorLogger(){

    }
    public ErrorLogger(Logger logger){
        super.setNextLogger(logger);
    }
    public void log(int logLevel, String message){
        if(logLevel == 2){
            System.out.println("ERROR "+ message);
        }else super.log(logLevel,message);
    }

}
