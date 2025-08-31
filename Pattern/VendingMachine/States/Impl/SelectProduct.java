package Pattern.VendingMachine.States.Impl;
import Pattern.VendingMachine.Coin;
import Pattern.VendingMachine.Item;
import Pattern.VendingMachine.States.State;
import Pattern.VendingMachine.VendingMachine;

import java.util.List;

public class SelectProduct implements State{

    @Override
    public void clickInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        System.out.println("You cant click on the insert coin button the selection state");;
    }

    @Override
    public void insertCoins(VendingMachine vendingMachine, Coin coin) throws Exception {
        System.out.println("You cant insert coins now");
    }

    @Override
    public void startProductSelection(VendingMachine vendingMachine) throws Exception {
        return;
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int code) throws Exception {
        Item item = vendingMachine.getInventory().getItems(code);
        List<Coin> coinList= vendingMachine.getCoinList();
        int amount = 0;
        for(Coin coin:coinList){
            amount += coin.amount;
        }
        if(amount < item.amount){
            System.out.println("You paid"+amount+"the amount of the item is"+item.amount);
            getFullRefund(vendingMachine);
            return;
        }
        vendingMachine.setState(new DispenseState(vendingMachine, code));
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
        throw new Exception("Cant get exchange in select state");
    }

    @Override
    public Item dispense(VendingMachine vendingMachine, int code) throws Exception {
        throw new Exception("Select a product first");
    }

    @Override
    public void updateInventory(VendingMachine vendingMachine, Item item, int code) throws Exception {
        throw new Exception("Cant update the inventory in the select state");
    }
}
