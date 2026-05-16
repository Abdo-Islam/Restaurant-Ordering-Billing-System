package Order;

public class addOns extends Item {
    
    private Item baseItem;
    
    public addOns(Item baseItem, String name, double price) {
        super(baseItem.name + " + " + name, baseItem.price + price, baseItem.type);
        this.baseItem = baseItem;
    }
    public double getPrice() {
        return baseItem.getPrice() + super.getPrice();
    }
}
