package Pattern.ChainResponsibility;

public class Logger {
    Logger nextLogger;
    public void log(int logLevel, String message){
        if(nextLogger != null){
            nextLogger.log(logLevel, message);
        }
        else System.out.println("Error while logging");
    }
    public void setNextLogger(Logger nextLogger){
        this.nextLogger = nextLogger;
    }
}
