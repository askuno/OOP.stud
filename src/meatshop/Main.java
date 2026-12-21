package meatshop;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printTitle("1. CREATING PRODUCTS (parameterized + no-arg constructors)");
        Product beef = new Product("Beef tenderloin", 5200, 20, false);
        Product lamb = new Product("Lamb ribs", 4800, 15, false);
        Product chicken = new Product("Chicken fillet", 2300, 30, true);
        Product emptyProduct = new Product();   // no-arg constructor
        System.out.println(beef.getInfo());
        System.out.println(lamb.getInfo());
        System.out.println(chicken.getInfo());
        System.out.println(emptyProduct.getInfo());

        printTitle("2. PRODUCT FROM USER INPUT (Scanner)");
        System.out.print("Product name: ");
        String name = scanner.nextLine();
        System.out.print("Price per kg (tg): ");
        double price = readDouble(scanner);
        System.out.print("Stock (kg): ");
        double stock = readDouble(scanner);
        System.out.print("Is it frozen? (yes/no): ");
        boolean frozen = scanner.nextLine().trim().equalsIgnoreCase("yes");
        Product userProduct = new Product(name, price, stock, frozen);
        System.out.println("Created: " + userProduct.getInfo());

        printTitle("3. GETTERS & SETTERS (before / after)");
        System.out.println("Before: " + emptyProduct.getInfo());
        emptyProduct.setName("Horse meat (kazy)");
        emptyProduct.setPricePerKg(6500);
        emptyProduct.setStockKg(8);
        emptyProduct.setFrozen(true);
        System.out.println("After:  " + emptyProduct.getInfo());
        System.out.println("Trying to set negative price:");
        emptyProduct.setPricePerKg(-100);
        System.out.println("Price is still: " + emptyProduct.getPricePerKg() + " tg");

        printTitle("4. PRODUCT METHODS");
        System.out.printf("Price of 2.5 kg %s: %.0f tg%n", beef.getName(), beef.calculatePrice(2.5));
        System.out.println("Chicken in stock: " + chicken.isInStock());
        System.out.println("Restocking lamb by 10 kg...");
        lamb.restock(10);
        System.out.println(lamb.getInfo());

        printTitle("5. CUSTOMERS (different objects - different states)");
        Customer aliya = new Customer("Aliya", "+77011234567", 1200, false);
        Customer guest = new Customer();
        System.out.println(aliya.getInfo());
        System.out.println(guest.getInfo());
        System.out.println("Guest sets phone via setter:");
        guest.setPhone("87011234567");   // invalid -> validation message
        guest.setPhone("+77779876543");
        guest.setName("Daniyar");
        System.out.println(guest.getInfo());

        printTitle("6. ORDER");
        Order order = new Order(101, "Astana, Kabanbay Batyr 53", 0, false);
        Order emptyOrder = new Order();
        System.out.println("Empty order: " + emptyOrder.getInfo());
        order.addItem(beef, 2);
        order.addItem(chicken, 1.5);
        order.addItem(lamb, 100);        // not enough stock
        System.out.println(order.getInfo());
        System.out.printf("Aliya's discount: %d%% -> final price: %.0f tg%n",
                aliya.getDiscountPercent(), order.getFinalPrice(aliya));

        System.out.println("\nAliya pays, gets bonus and may become VIP:");
        System.out.println("Before: " + aliya.getInfo());
        aliya.addBonusForPurchase(order.getFinalPrice(aliya));
        aliya.upgradeToVipIfEligible();
        System.out.println("After:  " + aliya.getInfo());

        order.markDelivered();
        System.out.println(order.getInfo());
        order.addItem(beef, 1);          // already delivered

        printTitle("7. ARRAY OF PRODUCTS + LOOP");
        Product[] catalog = {beef, lamb, chicken, emptyProduct, userProduct};
        double stockValue = 0;
        for (Product p : catalog) {
            System.out.println(p.getInfo());
            stockValue += p.calculatePrice(p.getStockKg());
        }
        System.out.printf("Total value of all stock: %.0f tg%n", stockValue);

        printTitle("8. STATIC FIELD VIA STATIC METHOD");
        System.out.println("Total products created: " + Product.getTotalProducts());

        scanner.close();
    }

    private static void printTitle(String title) {
        System.out.println("\n========== " + title + " ==========");
    }

    /** Reads a number; accepts both "5200.5" and "5200,5". */
    private static double readDouble(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Enter a number: ");
            }
        }
    }
}
