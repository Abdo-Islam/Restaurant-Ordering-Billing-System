package Main;

import Menu.*;
import Order.*;
import Bill.*;

import java.util.Scanner;



public class ResturantFacade {
    public payment paymentMethod;
    public MenuFactory menuFactory;
    public Menu menu;
    public Bill bill; 
    public Order order;

    public void Resturant() {
        System.out.println("Welcome to the Restaurant Management System!");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Select Menu Type: \n1. Vegan \n2. Non-Vegan \n3. Kids");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                menuFactory = new VeganMenuFactory();
                break;
            case 2:
                menuFactory = new NonVeganMenuFactory();
                break;
            case 3:
                menuFactory = new KidsMenuFactory();
                break;
            default:
                System.out.println("Invalid choice. Defaulting to Vegan Menu.");
                menuFactory = new VeganMenuFactory();
        }
        menu = menuFactory.createMenu();
        order = new Order();
        while (true)
        {
            System.out.println("What would you like to do ?");
            System.out.println("0. Check Out and get the Bill");
            System.out.println("1. Add main dish to the order");
            System.out.println("2. add desseret");
            choice = scanner.nextInt();
            if(choice == 0) {
                break;
            }
            else if (choice == 1) {
                menu.displayItems();
                choice = scanner.nextInt();
                Item choosenItem = menu.items.get(choice-1);
                System.out.println("would you like any add-ons on this dish?\n 1-Yes, 2-NO ");
                choice = scanner.nextInt();
                if(choice == 1) {
                    menu.displayAddOns();
                    choice = scanner.nextInt();
                    Item temp = menu.addOns.get(choice-1);
                    addOns choosenAdd = new addOns(choosenItem, temp.name, temp.price);
                    choosenItem = choosenAdd;
                }
                order.addItem(choosenItem);
                System.out.println("meal added successfully.");
            }
            else if (choice == 2) {
                menu.displayDesserts();
                choice = scanner.nextInt();
                Item choosenItem = menu.desserts.get(choice - 1);
                order.addItem(choosenItem);
                System.out.println("dessert added successfully!");
            }
        }
        if (order.items.isEmpty())
        {
            System.out.println("There is no such item in the order.");
            System.out.println("CLOSING THE APP");
            return;
        }
        System.out.println("Choose the order type");
        System.out.println("1- dine-in\n2- dilevery\n3- takeaway");
        choice = scanner.nextInt();
        String type;
        switch (choice){
            case 1: type = "dine-in"; break;
            case 2: type = "dilevery"; break;
            case 3: type = "takeaway";break;
            default: System.out.println("error, default is dine-in");
                type = "dine-in";
        }
        order.setType(type);
        order.notifyObservers();
        System.out.println("how would you like to pay ?");
        System.out.println("1- cash");
        System.out.println("2- card");
        System.out.println("3- mobile wallet");
        choice = scanner.nextInt();
        switch (choice){
            case 1: paymentMethod = new CashPayment(); break;
            case 2: paymentMethod = new CardPayment(); break;
            case 3: paymentMethod = new WalletPayment();break;
            default: System.out.println("error, default is cash");
                paymentMethod = new CashPayment();
        }
        bill = new Bill(paymentMethod, order);
        bill.generateBill();
        System.out.println("Thank You for Visiting Our Resturant!!");

    }


}
