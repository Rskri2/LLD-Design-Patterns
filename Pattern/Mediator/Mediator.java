package Pattern.Mediator;

public interface Mediator {
    void placeBid(int bidAmount, Colleague colleague);
    void addBidder(Colleague colleague);
}
