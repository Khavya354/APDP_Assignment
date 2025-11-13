// Author: Khavya

// 1. Single Responsibility Principle (SRP)
class MenuItem {
    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}

class BillPrinter {
    public void printBill(MenuItem item) {
        System.out.println("Bill for: " + item.getName());
        System.out.println("Amount: Rs. " + item.getPrice());
    }
}

// 2. Open/Closed Principle (OCP)
abstract class Payment {
    public abstract void pay(double amount);
}

class CashPayment extends Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " in cash.");
    }
}

class CardPayment extends Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using card.");
    }
}

// 3. Liskov Substitution Principle (LSP)
class Delivery {
    public void deliver(String item) {
        System.out.println("Delivering " + item + " normally.");
    }
}

class FastDelivery extends Delivery {
    @Override
    public void deliver(String item) {
        System.out.println("Delivering " + item + " quickly!");
    }
}

// 4. Interface Segregation Principle (ISP)
interface Orderable {
    void placeOrder();
}

interface Cancelable {
    void cancelOrder();
}

class OnlineOrder implements Orderable, Cancelable {
    public void placeOrder() { System.out.println("Order placed online."); }
    public void cancelOrder() { System.out.println("Order cancelled online."); }
}

// 5. Dependency Inversion Principle (DIP)
interface Notifier {
    void notifyUser(String message);
}

class EmailNotifier implements Notifier {
    public void notifyUser(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotifier implements Notifier {
    public void notifyUser(String message) {
        System.out.println("SMS: " + message);
    }
}

class OrderManager {
    private Notifier notifier;
    public OrderManager(Notifier notifier) { this.notifier = notifier; }
    public void completeOrder(String item) {
        notifier.notifyUser("Your order for " + item + " is ready!");
    }
}

// MAIN CLASS
public class solid_code {
    public static void main(String[] args) {
        System.out.println("SOLID Principles Demo - Restaurant System");

        // SRP
        MenuItem item = new MenuItem("Pizza", 1200);
        BillPrinter bill = new BillPrinter();
        bill.printBill(item);

        // OCP
        Payment payment = new CardPayment();
        payment.pay(item.getPrice());

        // LSP
        Delivery delivery = new FastDelivery();
        delivery.deliver(item.getName());

        // ISP
        OnlineOrder order = new OnlineOrder();
        order.placeOrder();
        order.cancelOrder();

        // DIP
        Notifier notifier = new SMSNotifier();
        OrderManager manager = new OrderManager(notifier);
        manager.completeOrder(item.getName());

        System.out.println("End of SOLID demo.");
    }
}