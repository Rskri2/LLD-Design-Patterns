package Pattern.ChainResponsibility;

public class Main {
    public static void main(String[] args) {
        Logger logger = new InfoLogger(new DebugLogger(new ErrorLogger()));
        logger.log(4, "Msg");
        logger.log(3, "Msg");
        logger.log(2, "Msg");
        logger.log(1, "Msg");
    }
}
