package Pattern.VendingMachine.States.Impl;

import Pattern.VendingMachine.*;
import Pattern.VendingMachine.States.State;

import java.util.List;

public class DispenseState implements State {

    public DispenseState(VendingMachine vendingMachine, int code) throws Exception {
        System.out.println("In the dispense state");
        dispense(vendingMachine, code);
    }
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
        throw new Exception("cant choose product now");

    }

    @Override
    public List<Coin> getFullRefund(VendingMachine vendingMachine) throws Exception {
        throw new Exception("Cant refund now");
    }

    @Override
    public void getChange(int amount) throws Exception {
        System.out.println("Exchange in the tray"+amount);

    }

    @Override
    public Item dispense(VendingMachine vendingMachine, int code)throws Exception{

        List<Coin> coinList= vendingMachine.getCoinList();
        int amount = 0;
        for(Coin coin:coinList){
            amount += coin.amount;
        }
        Item item = vendingMachine.getInventory().getItems(code);
        getChange(amount-item.amount);
        ItemShelf[] inventory = vendingMachine.getInventory().getInventory();
        for(int i = 0; i < inventory.length; i++){
            if(inventory[i].getCode() == code){
                inventory[i].setSoldOut(true);
                break;
            }
        }
        return item;
    }

    @Override
    public void updateInventory(VendingMachine vendingMachine, Item item, int code) throws Exception {
        throw new Exception("Cant update the inventory now");
    }
}
