package Pattern.Mediator;

public class Bidder implements Colleague{
    private String name;
    private Mediator mediator;
    public Bidder(String name, Mediator mediator){
        this.mediator = mediator;
        this.name = name;
    }

    @Override
    public void placeBid(int bidAmount) {
        mediator.placeBid(bidAmount, this);
    }

    @Override
    public void receiveMessage(int bidAmount, String name) {
        System.out.println(name+" placed bid of "+bidAmount);
    }

    @Override
    public String getName() {
        return name;
    }
}
