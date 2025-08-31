package Pattern.VendingMachine.States.Impl;
import Pattern.VendingMachine.Coin;
import Pattern.VendingMachine.Item;
import Pattern.VendingMachine.States.State;
import Pattern.VendingMachine.VendingMachine;

import java.util.ArrayList;
import java.util.List;

public class  IdleState implements State{
    public IdleState(){
        System.out.println("Machine is idle");
    }
    public IdleState(VendingMachine vendingMachine){
        System.out.println("Machine is idle");
        vendingMachine.setCoinList(new ArrayList<>());
    }
    @Override
    public void clickInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        vendingMachine.setState(new HasMoneyState());
    }

    @Override
    public void insertCoins(VendingMachine vendingMachine,Coin coin) throws Exception {
        throw new Exception("click insert coin button");
    }

    @Override
    public void startProductSelection(VendingMachine vendingMachine) throws Exception {
        throw new Exception("click insert coin button");
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int code) throws Exception {
        throw new Exception("click insert coin button");
    }

    @Override
    public List<Coin> getFullRefund(VendingMachine vendingMachine) throws Exception {
        throw new Exception("click insert coin button");
    }

    @Override
    public void getChange(int amount) throws Exception {
        throw new Exception("click insert coin button");
    }

    @Override
    public Item dispense(VendingMachine vendingMachine, int code) throws Exception {
        throw new Exception("click insert coin button");
    }

    @Override
    public void updateInventory(VendingMachine vendingMachine, Item item, int code) throws Exception {

    }
}
