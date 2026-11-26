import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;

public class Inventory {
    private HashMap<Integer, Item> items = new HashMap<>();

    public void addItems(Item item) {
        items.put(item.getItemCode(), item);
        System.out.println("Item added Successfully");
    }

    public void displayAllItems() {

        if(items.isEmpty()) {
            System.out.println("Inventory is Empty");
            return;
        }

        System.out.println("Code | Name | price | Quantity");


        for(Item item : items.values()) {
            item.displayItem();
        }
    }

    public void searchitem(int itemCode) {
        Item item = items.get(itemCode);

        if(item != null) {
            System.out.println("Item Found");
            item.displayItem();
        } else {
            System.out.println("Item is not found");
        }
    }


// Sort items by price (Low to High)
public void sortByPrice() {

    ArrayList<Item> itemList = new ArrayList<>(items.values());

    itemList.sort(Comparator.comparingDouble(Item::getPrice));

    for (Item item : itemList) {
        item.displayItem();
    }
}


    public void sortByName() {

    ArrayList<Item> itemList = new ArrayList<>(items.values());

    itemList.sort(
     Comparator.comparing(Item::getName, String.CASE_INSENSITIVE_ORDER)
    );
    
    for (Item item : itemList) {
        item.displayItem();
    }
}


// Sort items by quantity (Low to High)
public void sortByQuantity() {

    ArrayList<Item> itemList = new ArrayList<>(items.values());

    itemList.sort(Comparator.comparingInt(Item::getQuantity));

    for (Item item : itemList) {
        item.displayItem();
    }
}

public void lowStockReport(int threshold) {

    System.out.println("Low Stock Items:");

    boolean found = false;

    for (Item item : items.values()) {

        if (item.getQuantity() <= threshold) {
            item.displayItem();
            found = true;
        }
    }

    if (!found) {
        System.out.println("No low-stock items.");
    }
}

}