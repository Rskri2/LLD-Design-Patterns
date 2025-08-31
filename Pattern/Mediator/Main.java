package Pattern.Mediator;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        AuctionMediator auction = new AuctionMediator(new ArrayList<>());
        Colleague ram = new Bidder("bidder", auction);
        Colleague shyam = new Bidder("Shyam", auction);
        auction.addBidder(shyam);
        auction.addBidder(ram);
        shyam.placeBid(200);
        ram.placeBid(200);
    }
}
