package Pattern.VendingMachine;

public enum Coin {
    PENNY(1),
    NICKEL(2),
    DINE(5),
    QUARTER(10);
    public final int amount;
    Coin(int amount){
        this.amount = amount;
    }
}
