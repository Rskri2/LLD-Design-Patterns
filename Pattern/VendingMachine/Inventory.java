package Pattern.VendingMachine;

import java.util.List;

public class Inventory {
    private List<Item> items;
    ItemShelf[] inventory;
    public Inventory(int itemCount){
        inventory = new ItemShelf[itemCount];
        initialiseEmptyInventory();
    }
    public void initialiseEmptyInventory(){
        int startCode = 101;
        for(int i = 0; i < inventory.length; i++){
            ItemShelf itemShelf = new ItemShelf();
            itemShelf.setCode(startCode++);
            itemShelf.setSoldOut(true);
            inventory[i] = itemShelf;
        }
    }
    public void addItem(Item item,int code){
        for (ItemShelf itemShelf : inventory) {
            if (itemShelf.getCode() == code){
                if(itemShelf.isSoldOut){
                    itemShelf.item = item;
                    itemShelf.isSoldOut = false;
                }
                return;
            }
        }
    }
    public ItemShelf[] getInventory() {
        return inventory;
    }

    public Item getItems(int code){
        for (ItemShelf itemShelf : inventory) {
            if (itemShelf.getCode() == code) return itemShelf.item;
        }
        return null;
    }
}
