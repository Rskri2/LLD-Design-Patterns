package Pattern.Mediator;

public interface Colleague {
    void placeBid(int bidAmount);
    void receiveMessage(int bidAmount,String name);
    String getName();
}
