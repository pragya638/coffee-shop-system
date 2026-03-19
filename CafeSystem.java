import java.util.ArrayList;
import java.util.Scanner;

public class CafeSystem {

    ArrayList<Coffee> menu;
    ArrayList<OrderItem> order;
    Scanner scanner = new Scanner(System.in);

    public void initializeMenu() {
        menu = new ArrayList<>();
        menu.add(new Coffee("Espresso", 2.5));
        menu.add(new Coffee("Latte", 3.5));
        menu.add(new Coffee("Cappuccino", 3.0));
        menu.add(new Coffee("Americano", 2.0));
    }

    
    public void takeOrder() {
        System.out.println("Menu:");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i).getName() + " - $" + menu.get(i).getPrice());
        }

        System.out.println("Enter coffee number:");
        int choice = scanner.nextInt();

        if (choice < 1 || choice > menu.size()) {
            System.out.println("Invalid choice");
            return;
        }

        Coffee selectedCoffee = menu.get(choice - 1);

        System.out.println("Enter quantity:");
        int quantity = scanner.nextInt();

        if (quantity < 1) {
            System.out.println("Invalid quantity");
            return;
        }

        
        boolean found = false;

        for (OrderItem item : order) {
            if (item.getCoffee().getName().equals(selectedCoffee.getName())) {
                item.setQuantity(item.getQuantity() + quantity);
                found = true;
                break;
            }
        }

        if (!found) {
            order.add(new OrderItem(selectedCoffee, quantity));
        }

        System.out.println("Item added successfully!");
    }

    public void removeOrder() {
        if (order.isEmpty()) {
            System.out.println("No items to remove.");
            return;
        }

        
        for (int i = 0; i < order.size(); i++) {
            System.out.println((i + 1) + ". " + order.get(i).getCoffee().getName());
        }

        System.out.println("Enter item number to remove:");
        int itemNumber = scanner.nextInt();

        if (itemNumber < 1 || itemNumber > order.size()) {
            System.out.println("Invalid choice");
            return;
        }

        order.remove(itemNumber - 1);
        System.out.println("Item removed!");
    }

    public void updateQuantity() {
        if (order.isEmpty()) {
            System.out.println("No items to update.");
            return;
        }

        for (int i = 0; i < order.size(); i++) {
            System.out.println((i + 1) + ". " + order.get(i).getCoffee().getName());
        }

        System.out.println("Enter item number:");
        int itemNumber = scanner.nextInt();

        if (itemNumber < 1 || itemNumber > order.size()) {
            System.out.println("Invalid choice");
            return;
        }

        System.out.println("Enter new quantity:");
        int newQuantity = scanner.nextInt();

        if (newQuantity < 1) {
            System.out.println("Invalid quantity");
            return;
        }

        order.get(itemNumber - 1).setQuantity(newQuantity);
        System.out.println("Quantity updated!");
    }

    public void printReceipt() {
        if (order.isEmpty()) {
            System.out.println("No items ordered.");
            return;
        }

        double total = 0;

        System.out.println("\nHere is your receipt:");
        System.out.println("-----------------------------");

        for (OrderItem item : order) {
            System.out.println(item.getCoffee().getName() + " x " + item.getQuantity()
                    + " = $" + item.getTotalPrice());
            total += item.getTotalPrice();
        }

        System.out.println("-----------------------------");
        System.out.println("Total: $" + total);
    }

   
    public void start() {
        order = new ArrayList<>();
        initializeMenu();

        boolean running = true;

        while (running) {
            System.out.println("\n==== Coffee System ====");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Update Quantity");
            System.out.println("4. View Bill");
            System.out.println("5. Exit");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    takeOrder();
                    break;
                case 2:
                    removeOrder();
                    break;
                case 3:
                    updateQuantity();
                    break;
                case 4:
                    printReceipt();
                    break;
                case 5:
                    running = false;
                    System.out.println("\nFinal Bill:");
                    printReceipt();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        scanner.close();
    }
}