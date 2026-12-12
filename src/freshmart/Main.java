package freshmart;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static PricingStrategySelector selector = new PricingStrategySelector();
    static InventoryManager inventory = new InventoryManager();
    static CustomerManager customers = new CustomerManager();
    static OrderManager orders = new OrderManager(selector);
    static InvoiceGenerator invoices = new InvoiceGenerator(selector);

    public static void main(String[] args) {
        // starting products
        inventory.addProduct(new Product("P001", "Carrot", Category.VEGETABLES, 250, 100, StockStatus.IN_STOCK));
        inventory.addProduct(new Product("P002", "Apple", Category.FRUITS, 400, 100, StockStatus.IN_STOCK));
        inventory.addProduct(new Product("P003", "Milk", Category.DAIRY, 300, 100, StockStatus.IN_STOCK));
        inventory.addProduct(new Product("P004", "Soap", Category.HOUSEHOLD_ESSENTIALS, 150, 100, StockStatus.IN_STOCK));

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== FreshMart ===");
            System.out.println("1. Administrator");
            System.out.println("2. Customer");
            System.out.println("0. Exit");
            choice = readInt("Choose: ");
            if (choice == 1) {
                adminMenu();
            } else if (choice == 2) {
                customerMenu();
            } else if (choice != 0) {
                System.out.println("Invalid choice");
            }
        }
        System.out.println("Bye");
    }

    // ---------- menus ----------

    static void adminMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Administrator ---");
            System.out.println("1. Add product");
            System.out.println("2. Update product");
            System.out.println("3. Remove product");
            System.out.println("4. Update stock");
            System.out.println("5. View inventory by category");
            System.out.println("0. Back");
            choice = readInt("Choose: ");
            if (choice == 1) {
                addProduct();
            } else if (choice == 2) {
                updateProduct();
            } else if (choice == 3) {
                removeProduct();
            } else if (choice == 4) {
                updateStock();
            } else if (choice == 5) {
                showByCategory();
            } else if (choice != 0) {
                System.out.println("Invalid choice");
            }
        }
    }

    static void customerMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Customer ---");
            System.out.println("1. Register");
            System.out.println("2. Update my account");
            System.out.println("3. Browse products by category");
            System.out.println("4. Search products");
            System.out.println("5. Place order");
            System.out.println("6. View order history");
            System.out.println("7. Cancel order");
            System.out.println("0. Back");
            choice = readInt("Choose: ");
            if (choice == 1) {
                registerCustomer();
            } else if (choice == 2) {
                updateAccount();
            } else if (choice == 3) {
                showByCategory();
            } else if (choice == 4) {
                searchProducts();
            } else if (choice == 5) {
                placeOrder();
            } else if (choice == 6) {
                viewHistory();
            } else if (choice == 7) {
                cancelOrder();
            } else if (choice != 0) {
                System.out.println("Invalid choice");
            }
        }
    }

    // ---------- administrator ----------

    static void addProduct() {
        String id = readText("Product ID: ");
        String name = readText("Name: ");
        Category category = readCategory();
        double price = readDouble("Unit price: ");
        int quantity = readInt("Stock quantity: ");
        StockStatus status = readStatus();

        Product p = new Product(id, name, category, price, quantity, status);
        if (inventory.addProduct(p)) {
            System.out.println("Product added");
        } else {
            System.out.println("Product ID already exists");
        }
    }

    static void updateProduct() {
        String id = readText("Product ID: ");
        if (inventory.findById(id) == null) {
            System.out.println("Product not found");
            return;
        }
        String name = readText("New name: ");
        Category category = readCategory();
        double price = readDouble("New unit price: ");
        inventory.updateProduct(id, name, category, price);
        System.out.println("Product updated");
    }

    static void removeProduct() {
        String id = readText("Product ID: ");
        if (inventory.removeProduct(id)) {
            System.out.println("Product removed");
        } else {
            System.out.println("Product not found");
        }
    }

    static void updateStock() {
        String id = readText("Product ID: ");
        if (inventory.findById(id) == null) {
            System.out.println("Product not found");
            return;
        }
        int quantity = readInt("New stock quantity: ");
        StockStatus status = readStatus();
        inventory.updateStock(id, quantity, status);
        System.out.println("Stock updated");
    }

    // used by admin and customer
    static void showByCategory() {
        Category category = readCategory();
        ArrayList<Product> list = inventory.getProductsByCategory(category);
        if (list.isEmpty()) {
            System.out.println("No products");
        }
        for (Product p : list) {
            System.out.println(p + " | Qty: " + p.getStockQuantity());
        }
    }

    // ---------- customer ----------

    static void registerCustomer() {
        String nic = readText("NIC: ");
        String name = readText("Full name: ");
        String contact = readText("Contact number: ");
        String address = readText("Delivery address: ");
        String email = readText("Email: ");

        Customer c = new Customer(nic, name, contact, address, email);
        if (customers.registerCustomer(c)) {
            System.out.println("Registered");
        } else {
            System.out.println("Registration failed (empty field or NIC already used)");
        }
    }

    static void updateAccount() {
        String nic = readText("Your NIC: ");
        if (customers.findByNic(nic) == null) {
            System.out.println("Customer not registered");
            return;
        }
        String name = readText("New full name: ");
        String contact = readText("New contact number: ");
        String address = readText("New delivery address: ");
        String email = readText("New email: ");

        if (customers.updateCustomer(nic, name, contact, address, email)) {
            System.out.println("Account updated");
        } else {
            System.out.println("Update failed (empty field)");
        }
    }

    static void searchProducts() {
        String keyword = readText("Product name or ID: ");
        ArrayList<Product> list = inventory.searchProducts(keyword);
        if (list.isEmpty()) {
            System.out.println("No products found");
        }
        for (Product p : list) {
            System.out.println(p);
        }
    }

    static void placeOrder() {
        Customer c = customers.findByNic(readText("Your NIC: "));
        if (c == null) {
            System.out.println("Customer not registered");
            return;
        }

        OrderBuilder builder = orders.newOrderBuilder().setCustomer(c);

        // add products one by one
        String id = readText("Product ID (press Enter to finish): ");
        while (!id.isEmpty()) {
            Product p = inventory.findById(id);
            if (p == null) {
                System.out.println("Product not found");
            } else {
                int quantity = readInt("Quantity: ");
                builder.addItem(p, quantity);
            }
            id = readText("Product ID (press Enter to finish): ");
        }

        String date = readText("Delivery date (yyyy-mm-dd): ");
        String slot = readText("Time slot (example 9AM-12PM): ");

        try {
            builder.setDeliveryDate(LocalDate.parse(date)).setTimeSlot(slot);
            Order order = orders.placeOrder(builder.build());
            System.out.println(invoices.generateInvoice(order));
        } catch (DateTimeParseException e) {
            System.out.println("Order not placed: wrong date format");
        } catch (IllegalStateException e) {
            System.out.println("Order not placed: " + e.getMessage());
        }
    }

    static void viewHistory() {
        String nic = readText("Your NIC: ");
        if (customers.findByNic(nic) == null) {
            System.out.println("Customer not registered");
            return;
        }
        ArrayList<Order> list = orders.getOrdersByCustomer(nic);
        if (list.isEmpty()) {
            System.out.println("No orders");
        }
        for (Order o : list) {
            System.out.println("Order " + o.getOrderId() + " | " + o.getDeliveryDate()
                    + " | " + o.getTimeSlot() + " | " + o.getStatus());
        }
    }

    static void cancelOrder() {
        String nic = readText("Your NIC: ");
        int orderId = readInt("Order ID: ");
        if (orders.cancelOrder(orderId, nic)) {
            System.out.println("Order cancelled");
        } else {
            System.out.println("Cannot cancel (order not found, not yours, or already out for delivery)");
        }
    }

    // ---------- reading input ----------

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    static int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Enter a number");
            }
        }
    }

    static double readDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Enter a number");
            }
        }
    }

    static Category readCategory() {
        System.out.println("1. Vegetables  2. Fruits  3. Dairy  4. Household Essentials");
        while (true) {
            int c = readInt("Category (1-4): ");
            if (c >= 1 && c <= 4) {
                return Category.values()[c - 1];
            }
            System.out.println("Choose 1 to 4");
        }
    }

    static StockStatus readStatus() {
        System.out.println("1. In Stock  2. Low Stock  3. Out of Stock");
        while (true) {
            int s = readInt("Stock status (1-3): ");
            if (s >= 1 && s <= 3) {
                return StockStatus.values()[s - 1];
            }
            System.out.println("Choose 1 to 3");
        }
    }
}