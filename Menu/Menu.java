package Menu;

import Order.Item;

import java.util.List;

public abstract class Menu {
    public List<Item> items;
    public List<Item> desserts;
    public List<Item> addOns; 
    public void displayItems() {
        int index = 1;
        for (Item item : items) {
            System.out.println(index + "- " +item.getName() + " - $" + item.getPrice());
            index++;
        }
    }
    public void displayDesserts() {
        int index = 1;
        for (Item dessert : desserts) {
            System.out.println(index + "- " + dessert.getName() + " - $" + dessert.getPrice());
            index++;
        }
    }
    public void displayAddOns() {
        addOns = List.of(
            new Item("Extra Sauce", 1.50, "Add-On"),
            new Item("Side Salad", 3.00, "Add-On"),
            new Item("Breadsticks", 2.50, "Add-On")
        );
        int index = 1;
        for (Item addOn : addOns) {
            System.out.println(index + "- " + addOn.getName() + " - $" + addOn.getPrice());
            index++;
        }
    }

}
