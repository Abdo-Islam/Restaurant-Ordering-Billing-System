package Bill;

import Order.Order;
import Order.Item;

public class Bill {
    private payment paymentMethod;
    private Order order;
    private double total;
    public void generateBill() {
        order.displayOrder();
        total = order.calculateTotal();
        System.out.println("Total before discount: $" + total);
        for (Item item : order.items) {
            discount discountStrategy = null;
            if(item.type == "Chicken")
                discountStrategy = new chickenDiscount();
            else if(item.type == "Meet")
                discountStrategy = new meatDiscount();
            else if(item.type == "Pizza")
                discountStrategy = new pizzaDiscount();
            else {
                System.out.println("NO discount for " + item.name);
                continue;
            }
            total -= discountStrategy.applyDiscount(item);
        }
        System.out.println("Total after discount: $" + total);
        paymentMethod.pay();
    }
    public Bill(payment paymentMethod, Order order) {
        this.paymentMethod = paymentMethod;
        this.order = order;
        total = 0.0;
    }
    
}


interface discount {
    double applyDiscount(Item item);
}

class chickenDiscount implements discount {
    public double applyDiscount(Item item) {
        System.out.println("Applying Chicken discount on " + item.name + ", 10% from " + item.price);
        return item.price * 0.1; // 10% discount
    }
}

class meatDiscount implements discount {
    public double applyDiscount(Item item) {
    System.out.println("Applying discount 15% on Meet Item");
        return item.price * 0.15; // 15% discount
    }
}

class pizzaDiscount implements discount {
    public double applyDiscount(Item item) {
        System.out.println("Applying discount 5% on Pizza Item");
        return item.price * 0.05; // 5% discount
    }
}