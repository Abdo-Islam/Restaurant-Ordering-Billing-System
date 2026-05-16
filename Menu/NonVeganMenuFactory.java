package Menu;

import Order.Item;
import java.util.ArrayList;

public class NonVeganMenuFactory implements MenuFactory {
    @Override
    public Menu createMenu() {
        Menu nonVeganMenu = new NonVeganMenu();
        nonVeganMenu.items.add(new Item("Grilled Chicken", 12.99, "Chicken"));
        nonVeganMenu.items.add(new Item("Beef Steak", 15.49, "Beef"));
        nonVeganMenu.items.add(new Item("Chicken ransh Pizza", 13.99, "Pizza"));
        nonVeganMenu.desserts.add(new Item("Fish and Chips", 11.99, "Fish"));
        nonVeganMenu.desserts.add(new Item("Shrimp Scampi", 14.99, "Seafood"));
        return nonVeganMenu;
    }
}


class NonVeganMenu extends Menu {
    public NonVeganMenu() {
        items = new ArrayList<>();
        desserts = new ArrayList<>();
    }
}
