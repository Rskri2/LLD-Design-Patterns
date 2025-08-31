package Pattern.VendingMachine;

import Pattern.VendingMachine.States.Impl.IdleState;
import Pattern.VendingMachine.States.State;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    private List<Coin> coinList;
    State state;
    private Inventory inventory;
    VendingMachine(){
        state = new IdleState();
        inventory = new Inventory(10);
        coinList = new ArrayList<>();
    }
    public Inventory getInventory(){
        return inventory;
    }
    public void setState(State state){
        this.state = state;
    }
    public State getState(){
        return state;
    }
    public List<Coin> getCoinList(){
        return coinList;
    }
    public void setCoinList(ArrayList<Coin> coinList){
        this.coinList = coinList;
    }
}
