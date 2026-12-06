import java.util.ArrayList;
import java.util.Scanner;

/*
 * Laundry Management System
 * A simple console-based Java mini project.
 *
 * Features:
 * 1. Customer registration
 * 2. Laundry order booking
 * 3. Order status tracking
 * 4. Bill calculation
 * 5. Payment status
 *
 * Compile: javac LaundryManagementSystem.java
 * Run:     java LaundryManagementSystem
 */

public class LaundryManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<LaundryOrder> orders = new ArrayList<>();

    static int nextOrderId = 1001;
    static Customer currentCustomer = null;

    static class Customer {
        String name;
        String phone;

        Customer(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }
    }

    static class LaundryOrder {
        int orderId;
        String customerName;
        String service;
        int quantity;
        double pricePerItem;
        double extraCharges;
        double discount;
        String status;
        boolean paid;

        LaundryOrder(int orderId, String customerName, String service,
                     int quantity, double pricePerItem) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.service = service;
            this.quantity = quantity;
            this.pricePerItem = pricePerItem;
            this.extraCharges = 0;
            this.discount = 0;
            this.status = "Order Placed";
            this.paid = false;
        }

        double calculateBill() {
            return (quantity * pricePerItem) + extraCharges - discount;
        }
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n========== LAUNDRY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Customer Registration");
            System.out.println("2. Place Laundry Order");
            System.out.println("3. View / Track Orders");
            System.out.println("4. Update Order Status");
            System.out.println("5. Generate Bill and Make Payment");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    registerCustomer();
                    break;
                case 2:
                    placeOrder();
                    break;
                case 3:
                    viewOrders();
                    break;
                case 4:
                    updateOrderStatus();
                    break;
                case 5:
                    generateBillAndPayment();
                    break;
                case 6:
                    System.out.println("Thank you for using the Laundry Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);

        sc.close();
    }

    static void registerCustomer() {
        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        System.out.print("Enter customer name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Name and phone number cannot be empty.");
            return;
        }

        currentCustomer = new Customer(name, phone);
        customers.add(currentCustomer);

        System.out.println("Registration successful!");
        System.out.println("Welcome, " + currentCustomer.name + ".");
    }

    static void placeOrder() {
        System.out.println("\n--- PLACE LAUNDRY ORDER ---");

        if (currentCustomer == null) {
            System.out.println("Please register a customer first.");
            return;
        }

        System.out.println("Select a service:");
        System.out.println("1. Washing       - Rs. 40 per item");
        System.out.println("2. Wash and Iron - Rs. 60 per item");
        System.out.println("3. Dry Cleaning  - Rs. 80 per item");
        System.out.print("Enter service choice: ");

        int serviceChoice = readInt();
        String service;
        double price;

        switch (serviceChoice) {
            case 1:
                service = "Washing";
                price = 40;
                break;
            case 2:
                service = "Wash and Iron";
                price = 60;
                break;
            case 3:
                service = "Dry Cleaning";
                price = 80;
                break;
            default:
                System.out.println("Invalid service choice.");
                return;
        }

        System.out.print("Enter number of clothes: ");
        int quantity = readInt();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        LaundryOrder order = new LaundryOrder(
                nextOrderId++, currentCustomer.name, service, quantity, price
        );
        orders.add(order);

        System.out.println("Order placed successfully!");
        System.out.println("Your Order ID is: " + order.orderId);
    }

    static void viewOrders() {
        System.out.println("\n--- ORDER DETAILS ---");

        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        for (LaundryOrder order : orders) {
            System.out.println("------------------------------------");
            System.out.println("Order ID       : " + order.orderId);
            System.out.println("Customer       : " + order.customerName);
            System.out.println("Service        : " + order.service);
            System.out.println("Quantity       : " + order.quantity);
            System.out.println("Order Status   : " + order.status);
            System.out.println("Payment Status : " + (order.paid ? "Paid" : "Pending"));
        }
        System.out.println("------------------------------------");
    }

    static void updateOrderStatus() {
        System.out.println("\n--- UPDATE ORDER STATUS ---");

        LaundryOrder order = findOrder();
        if (order == null) {
            return;
        }

        System.out.println("Select new status:");
        System.out.println("1. Washing");
        System.out.println("2. Processing");
        System.out.println("3. Ready for Delivery");
        System.out.println("4. Delivered");
        System.out.print("Enter choice: ");

        int choice = readInt();

        switch (choice) {
            case 1:
                order.status = "Washing";
                break;
            case 2:
                order.status = "Processing";
                break;
            case 3:
                order.status = "Ready for Delivery";
                break;
            case 4:
                order.status = "Delivered";
                break;
            default:
                System.out.println("Invalid status choice.");
                return;
        }

        System.out.println("Order status updated successfully!");
        System.out.println("Current Status: " + order.status);
    }

    static void generateBillAndPayment() {
        System.out.println("\n--- BILLING AND PAYMENT ---");

        LaundryOrder order = findOrder();
        if (order == null) {
            return;
        }

        System.out.print("Enter additional charges (enter 0 if none): Rs. ");
        double extra = readDouble();

        System.out.print("Enter discount (enter 0 if none): Rs. ");
        double discount = readDouble();

        if (extra < 0 || discount < 0) {
            System.out.println("Charges and discount cannot be negative.");
            return;
        }

        order.extraCharges = extra;
        order.discount = discount;

        double total = order.calculateBill();

        if (total < 0) {
            System.out.println("Discount cannot be greater than the bill amount.");
            order.extraCharges = 0;
            order.discount = 0;
            return;
        }

        System.out.println("\n========== CUSTOMER BILL ==========");
        System.out.println("Order ID          : " + order.orderId);
        System.out.println("Customer Name     : " + order.customerName);
        System.out.println("Service           : " + order.service);
        System.out.println("Quantity          : " + order.quantity);
        System.out.printf("Price per Item    : Rs. %.2f%n", order.pricePerItem);
        System.out.printf("Service Amount    : Rs. %.2f%n",
                order.quantity * order.pricePerItem);
        System.out.printf("Additional Charges: Rs. %.2f%n", order.extraCharges);
        System.out.printf("Discount          : Rs. %.2f%n", order.discount);
        System.out.printf("Total Amount      : Rs. %.2f%n", total);
        System.out.println("===================================");

        if (order.paid) {
            System.out.println("Payment has already been completed.");
        } else {
            System.out.print("Confirm payment? (yes/no): ");
            String answer = sc.nextLine().trim();

            if (answer.equalsIgnoreCase("yes")) {
                order.paid = true;
                System.out.println("Payment successful!");
            } else {
                System.out.println("Payment is pending.");
            }
        }
    }

    static LaundryOrder findOrder() {
        if (orders.isEmpty()) {
            System.out.println("No orders are available.");
            return null;
        }

        System.out.print("Enter Order ID: ");
        int id = readInt();

        for (LaundryOrder order : orders) {
            if (order.orderId == id) {
                return order;
            }
        }

        System.out.println("Order not found. Please check the Order ID.");
        return null;
    }

    static int readInt() {
        while (true) {
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    static double readDouble() {
        while (true) {
            String input = sc.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid amount: ");
            }
        }
    }
}
