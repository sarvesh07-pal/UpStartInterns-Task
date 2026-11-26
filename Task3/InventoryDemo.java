public class InventoryDemo {
    
    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        inventory.addItems(new Item(101,"laptop" , 50000, 5));
        inventory.addItems(new Item(102,"Mouse" , 500, 3));
        inventory.addItems(new Item(103,"Keyboard" , 1200, 10));
        inventory.addItems(new Item(104,"Monitor" , 15000, 2));

        System.out.println("\n----- All Inventory Items -----");
        inventory.displayAllItems();

        System.out.println("\n--- Items Sorted By Name ---");
        inventory.sortByName();

        System.out.println("\n--- Items Sorted By Price ---");
        inventory.sortByPrice();;

        System.out.println("\n--- Items Sorted By Quantity ---");
        inventory.sortByQuantity();

        System.out.println("\n--- Low Stock Report ---");
        inventory.lowStockReport(5);
        
        System.out.println("\n ----- Search Item -----");
        inventory.searchitem(102);

        inventory.searchitem(105);
    }
}
