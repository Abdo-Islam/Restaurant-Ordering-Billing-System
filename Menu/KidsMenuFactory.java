package Menu;

import Order.Item;
import java.util.ArrayList;
import java.util.List;

public class KidsMenuFactory implements MenuFactory {
    @Override
    public Menu createMenu() {
        Menu kidsMenu = new KidsMenu();
        kidsMenu.items.add(new Item("Chicken Nuggets", 5.99, "Chicken"));
        kidsMenu.items.add(new Item("Small Burger", 6.49, "Burger"));
        kidsMenu.items.add(new Item("Mini Pizza", 4.00, "Pizza"));
        kidsMenu.desserts.add(new Item("Fruit Cup", 2.99, "Dessert"));
        kidsMenu.desserts.add(new Item("Juice Box", 1.49, "Dessert"));
        return kidsMenu;
    }

}
class KidsMenu extends Menu {
    public KidsMenu() {
        items = new ArrayList<>();
        desserts = new ArrayList<>();
    }
}
