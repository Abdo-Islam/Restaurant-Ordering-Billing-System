package Menu;

import Order.Item;
import java.util.ArrayList;

public class VeganMenuFactory implements MenuFactory {
    @Override
    public Menu createMenu() {
        Menu veganMenu = new veganMenu();
        veganMenu.items.add(new Item("Vegan Burger", 9.99, "Burger"));
        veganMenu.items.add(new Item("Quinoa Salad", 8.49, "Salad"));
        veganMenu.items.add(new Item("Vegan Pasta", 10.99, "Pasta"));
        veganMenu.items.add(new Item("Cheese Lovers Pizza", 10.99, "Pizza"));
        veganMenu.desserts.add(new Item("Vegan Brownie", 4.99, "Dessert"));
        veganMenu.desserts.add(new Item("Ice Cream", 3.99, "Dessert"));
        return veganMenu;
    }
}

class veganMenu extends Menu {
    public veganMenu() {
        items = new ArrayList<>();
        desserts = new ArrayList<>();
    }
}
