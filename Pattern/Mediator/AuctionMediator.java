package Pattern.Mediator;

import java.util.List;

public class AuctionMediator implements Mediator{
    List<Colleague> bidderList;
    public AuctionMediator(List<Colleague> bidderList){
        this.bidderList = bidderList;
    }

    @Override
    public void placeBid(int bidAmount, Colleague colleague) {
        for(Colleague bidder:bidderList){
            if(!(colleague.getName().equals(bidder.getName()))){
                bidder.receiveMessage(bidAmount, colleague.getName());
            }
        }
    }

    @Override
    public void addBidder(Colleague bidder) {
        bidderList.add(bidder);
    }
}
