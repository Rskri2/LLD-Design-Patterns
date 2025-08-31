package Pattern.VendingMachine.States.Impl;
import Pattern.VendingMachine.Coin;
import Pattern.VendingMachine.Item;
import Pattern.VendingMachine.States.State;
import Pattern.VendingMachine.VendingMachine;

import java.util.List;

public class HasMoneyState implements State{
    public HasMoneyState(){
        System.out.println("In has money state");
    }
    @Override
    public void clickInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        return;
    }

    @Override
    public void insertCoins(VendingMachine vendingMachine, Coin coin) throws Exception {
        System.out.println("Accepted the coin");
        vendingMachine.getCoinList().add(coin);
    }

    @Override
    public void startProductSelection(VendingMachine vendingMachine) throws Exception {
        vendingMachine.setState(new SelectProduct());
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int code) throws Exception {
        throw  new Exception("Select start product selection button");
    }

    @Override
    public List<Coin> getFullRefund(VendingMachine vendingMachine) throws Exception {
        System.out.println("Amount in the money tray");
        List<Coin> coinList = vendingMachine.getCoinList();
        vendingMachine.setState(new IdleState(vendingMachine));
        return coinList;
    }

    @Override
    public void getChange(int amount) throws Exception {
        throw  new Exception("Select start product selection button");
    }

    @Override
    public Item dispense(VendingMachine vendingMachine, int code) throws Exception {
        throw new Exception("Select start product selection button");
    }

    @Override
    public void updateInventory(VendingMachine vendingMachine, Item item, int code) throws Exception {
        throw new Exception("Cant update the inventory now ");
    }
}
