package Order;

public class Item {
    public String name;
    public double price;
    public String type; 
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public Item(String name, double price, String type) {
        this.name = name;
        this.price = price;
        this.type = type;
    }
}

