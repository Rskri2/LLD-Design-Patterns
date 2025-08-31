package Pattern.VendingMachine;

public class Item {
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public int getPrice() {
        return amount;
    }

    public void setPrice(int amount) {
        this.amount = amount;
    }

    public ItemType getType() {
        return itemType;
    }

    public void setType(ItemType itemType) {
        this.itemType = itemType;
    }

    int code;
    public int amount;
    ItemType itemType;

}
