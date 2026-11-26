public class Item {
   
    private int itemCode;
    private String name;
    private double price;
    private int quantity;


    //constructor
    public Item(int itemCode, String name, double price, int quantity) {
        this.itemCode = itemCode;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    //geetter
    public int getItemCode() {
        return itemCode;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void displayItem() {
        System.out.println(
            itemCode + " | " + name + " | " + price + " | " + quantity
        );
    }
}
