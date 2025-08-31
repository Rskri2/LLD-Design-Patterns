package Pattern.VendingMachine.States;

import Pattern.VendingMachine.Coin;
import Pattern.VendingMachine.Item;
import Pattern.VendingMachine.VendingMachine;

import java.util.List;

public interface State {
    void clickInsertCoinButton(VendingMachine vendingMachine) throws Exception;
    void insertCoins(VendingMachine vendingMachine, Coin coin) throws Exception;
    void startProductSelection(VendingMachine vendingMachine) throws Exception;
    void chooseProduct(VendingMachine vendingMachine,int code) throws Exception;
    List<Coin> getFullRefund(VendingMachine vendingMachine) throws Exception;
    void getChange(int amount) throws Exception;
    Item dispense(VendingMachine vendingMachine, int code)throws Exception;
    void updateInventory(VendingMachine vendingMachine, Item item, int code)throws Exception;
}
