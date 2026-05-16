package Order;
import java.util.ArrayList;
import java.util.List;

public class Order {
    public List<Item> items;
    private List<observers> observersList;
    public double Amount;
    public String type;
    public double discountedAmount;
    public Order() {
        items = new ArrayList<>();
        observersList = new ArrayList<>();
        observersList.add(new Kitchen());
        observersList.add(new Waiter());
    }
    public void addItem(Item item) {
        items.add(item);
    }

    public void displayOrder() {
        for (Item item : items) {
            System.out.println("- " + item.getName() + ": $" + item.getPrice());
        }
    }

    public void setType(String type) {
        this.type = type;
    }
    
    public void addObserver(observers observer) {
        observersList.add(observer);
    }
    public void notifyObservers() {
        for (observers observer : observersList) {
            observer.update(this);
        }
        System.out.println(type + " order");
    }
    public double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice();
        }
        this.Amount = total;
        return total;
    }

}

interface observers {
    void update(Order order);
}

class Kitchen implements observers {
    public void update(Order order) {
        System.out.println("Kitchen notified of new order.");
    }
}

class Waiter implements observers {
    public void update(Order order) {
        System.out.println("Waiter notified of new order.");
    }
}
