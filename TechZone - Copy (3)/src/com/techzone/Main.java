

package com.techzone;

import com.techzone.database.DBConnection;

import com.techzone.model.Product;
import com.techzone.model.Customer;
import com.techzone.model.Admin;
import com.techzone.model.Cart;
import com.techzone.model.CartItem;
import com.techzone.model.Order;

import com.techzone.service.ProductService;
import com.techzone.service.CustomerService;
import com.techzone.service.CartService;
import com.techzone.service.OrderService;
import com.techzone.service.AdminService;

import com.techzone.dao.PaymentDAO;
import com.techzone.dao.DeliveryDAO;

import com.techzone.payment.Payment;
import com.techzone.payment.MpesaPayment;
import com.techzone.payment.CardPayment;

import com.techzone.delivery.Delivery;
import com.techzone.delivery.PhysicalDelivery;
import com.techzone.delivery.DigitalDelivery;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final ProductService productService = new ProductService();
    private static final CustomerService customerService = new CustomerService();
    private static final CartService cartService = new CartService();
    private static final OrderService orderService = new OrderService();
    private static final AdminService adminService = new AdminService();

    private static final AdminMenu adminMenu = new AdminMenu();

    private static final PaymentDAO paymentDAO = new PaymentDAO();
    private static final DeliveryDAO deliveryDAO = new DeliveryDAO();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("       WELCOME TO TECHZONE");
        System.out.println("=================================");

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Cannot start without database connection.");
                return;
            }

            System.out.println("Database connected successfully!");

        } catch (Exception e) {
            System.out.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        while (true) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Customer Registration");
            System.out.println("2. Customer Login");
            System.out.println("3. Admin Login");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {

                case 1 -> registerCustomer();

                case 2 -> loginCustomer();

                case 3 -> adminLogin();

                case 0 -> {
                    System.out.println("Thank you for using TechZone!");
                    return;
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    // ================= ADMIN LOGIN =================

    private static void adminLogin() {

        scanner.nextLine();

        System.out.println("\n========== ADMIN LOGIN ==========");

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        Admin admin = adminService.loginAdmin(email, password);

        if (admin == null) {
            System.out.println("Invalid administrator email or password.");
            return;
        }

        System.out.println("\nWelcome, " + admin.getName() + "!");

        adminMenu.showMenu(admin);
    }

    // ================= PRODUCT BROWSING =================

    private static void viewProducts() {

        System.out.println("\nDEBUG: Browse Products method started.");

        try {

            List<Product> products = productService.getAllProducts();

            if (products == null) {
                System.out.println("ERROR: Product list returned null.");
                return;
            }

            System.out.println("DEBUG: Products retrieved: " + products.size());

            if (products.isEmpty()) {
                System.out.println("No products found in the database.");
                return;
            }

            System.out.println("\n========== AVAILABLE PRODUCTS ==========");

            for (Product product : products) {

                System.out.println("----------------------------------");
                System.out.println("Product ID: " + product.getId());
                System.out.println("Name: " + product.getName());
                System.out.println("Description: " + product.getDescription());
                System.out.println("Category: " + product.getCategory());
                System.out.println("Type: " + product.getProductType());
                System.out.println("Price: KSh " + product.getPrice());
                System.out.println("Quantity: " + product.getQuantity());
            }

            System.out.println("----------------------------------");
            System.out.println("Total products available: " + products.size());

        } catch (Exception e) {

            System.out.println("ERROR: Could not display products.");
            System.out.println("Reason: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ================= CUSTOMER MANAGEMENT =================

    private static void registerCustomer() {

        scanner.nextLine();

        System.out.println("\n====== CUSTOMER REGISTRATION ======");

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Confirm password: ");
        String confirm = scanner.nextLine();

        if (!password.equals(confirm)) {
            System.out.println("Passwords do not match.");
            return;
        }

        if (customerService.registerCustomer(
                name, email, phone, address, password)) {

            System.out.println("Registration successful!");

        } else {
            System.out.println("Registration failed. Check your details or email.");
        }
    }

    private static void loginCustomer() {

        scanner.nextLine();

        System.out.println("\n====== CUSTOMER LOGIN ======");

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        Customer customer = customerService.loginCustomer(email, password);

        if (customer == null) {
            System.out.println("Invalid email or password.");
            return;
        }

        System.out.println("Welcome, " + customer.getName() + "!");
        customerMenu(customer);
    }

    private static void customerMenu(Customer customer) {

        while (true) {

            System.out.println("\n====== CUSTOMER MENU ======");
            System.out.println("1. View Profile");
            System.out.println("2. Update Profile");
            System.out.println("3. Delete Account");
            System.out.println("4. Browse Products");
            System.out.println("5. Add Product to Cart");
            System.out.println("6. View Shopping Cart");
            System.out.println("7. Update Cart Item");
            System.out.println("8. Remove Cart Item");
            System.out.println("9. Clear Shopping Cart");
            System.out.println("10. Checkout / Place Order");
            System.out.println("11. View Order History");
            System.out.println("0. Logout");
            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {

                case 1 -> System.out.println(customer);

                case 2 -> updateCustomerProfile(customer);

                case 3 -> {
                    deleteCustomerAccount(customer);
                    return;
                }

                case 4 -> viewProducts();

                case 5 -> addProductToCart(customer);

                case 6 -> viewShoppingCart(customer);

                case 7 -> updateCartItem(customer);

                case 8 -> removeCartItem(customer);

                case 9 -> clearShoppingCart(customer);

                case 10 -> checkout(customer);

                case 11 -> viewOrderHistory(customer);

                case 0 -> {
                    System.out.println("Logged out.");
                    return;
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void updateCustomerProfile(Customer customer) {

        scanner.nextLine();

        System.out.print("New name: ");
        String name = scanner.nextLine();

        System.out.print("New email: ");
        String email = scanner.nextLine();

        System.out.print("New phone: ");
        String phone = scanner.nextLine();

        System.out.print("New address: ");
        String address = scanner.nextLine();

        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);

        if (customerService.updateCustomer(customer)) {
            System.out.println("Profile updated successfully!");
        } else {
            System.out.println("Profile update failed.");
        }
    }

    private static void deleteCustomerAccount(Customer customer) {

        System.out.print("Are you sure? Type YES to confirm: ");
        String answer = scanner.next();

        if (!answer.equalsIgnoreCase("YES")) {
            System.out.println("Account deletion cancelled.");
            return;
        }

        if (customerService.deleteCustomer(customer.getId())) {
            System.out.println("Account deleted.");
        } else {
            System.out.println("Could not delete account. Existing carts or orders may prevent deletion.");
        }
    }

    // ================= SHOPPING CART =================

    private static void addProductToCart(Customer customer) {

        viewProducts();

        System.out.print("Enter product ID: ");
        int productId = readInt();

        System.out.print("Enter quantity: ");
        int quantity = readInt();

        if (cartService.addToCart(customer.getId(), productId, quantity)) {
            System.out.println("Product added to cart!");
        } else {
            System.out.println("Could not add product. Check product ID, quantity and stock.");
        }
    }

    private static void viewShoppingCart(Customer customer) {

        Cart cart = cartService.getCart(customer.getId());

        if (cart == null || cart.getItems().isEmpty()) {
            System.out.println("Your shopping cart is empty.");
            return;
        }

        BigDecimal total = BigDecimal.ZERO;

        System.out.println("\n========== YOUR SHOPPING CART ==========");

        for (CartItem item : cart.getItems()) {

            System.out.println("Cart Item ID: " + item.getId());
            System.out.println("Product: " + item.getProduct().getName());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.println("Unit Price: KSh " + item.getProduct().getPrice());
            System.out.println("Subtotal: KSh " + item.getSubtotal());
            System.out.println("----------------------------------");

            total = total.add(item.getSubtotal());
        }

        System.out.println("TOTAL: KSh " + total);
    }

    private static void updateCartItem(Customer customer) {

        viewShoppingCart(customer);

        System.out.print("Enter Cart Item ID: ");
        int itemId = readInt();

        System.out.print("Enter new quantity: ");
        int quantity = readInt();

        if (cartService.updateCartItem(customer.getId(), itemId, quantity)) {
            System.out.println("Cart updated successfully!");
        } else {
            System.out.println("Update failed. Check item ID, quantity and available stock.");
        }
    }

    private static void removeCartItem(Customer customer) {

        viewShoppingCart(customer);

        System.out.print("Enter Cart Item ID: ");
        int itemId = readInt();

        if (cartService.removeCartItem(customer.getId(), itemId)) {
            System.out.println("Item removed successfully!");
        } else {
            System.out.println("Could not remove item.");
        }
    }

    private static void clearShoppingCart(Customer customer) {

        System.out.print("Are you sure you want to empty your cart? YES/NO: ");
        String answer = scanner.next();

        if (!answer.equalsIgnoreCase("YES")) {
            System.out.println("Operation cancelled.");
            return;
        }

        if (cartService.clearCart(customer.getId())) {
            System.out.println("Shopping cart emptied!");
        } else {
            System.out.println("Could not clear cart.");
        }
    }

    // ================= ORDER, PAYMENT AND DELIVERY =================

    private static void checkout(Customer customer) {

        System.out.println("\n========== CHECKOUT ==========");

        Cart cart = cartService.getCart(customer.getId());

        if (cart == null || cart.getItems().isEmpty()) {
            System.out.println("Your shopping cart is empty.");
            return;
        }

        viewShoppingCart(customer);

        System.out.print("Place this order? YES/NO: ");
        String answer = scanner.next();

        if (!answer.equalsIgnoreCase("YES")) {
            System.out.println("Checkout cancelled.");
            return;
        }

        int previousHighestId = 0;

        List<Order> ordersBefore =
                orderService.getOrdersByCustomer(customer.getId());

        for (Order order : ordersBefore) {
            if (order.getId() > previousHighestId) {
                previousHighestId = order.getId();
            }
        }

        if (!orderService.placeOrder(customer.getId())) {
            System.out.println("Order could not be completed.");
            return;
        }

        List<Order> ordersAfter =
                orderService.getOrdersByCustomer(customer.getId());

        Order newOrder = null;

        for (Order order : ordersAfter) {

            if (order.getId() > previousHighestId) {

                if (newOrder == null || order.getId() > newOrder.getId()) {
                    newOrder = order;
                }
            }
        }

        if (newOrder == null) {
            System.out.println("Order was created, but its details could not be retrieved.");
            return;
        }

        BigDecimal amount = newOrder.getTotal();

        System.out.println("\nORDER CREATED SUCCESSFULLY!");
        System.out.println("Order ID: " + newOrder.getId());
        System.out.println("Amount: KSh " + amount);

        System.out.println("\n========== PAYMENT METHOD ==========");
        System.out.println("1. M-Pesa");
        System.out.println("2. Card");
        System.out.println("0. Cancel payment");
        System.out.print("Choose payment method: ");

        int choice = readInt();

        Payment payment;

        if (choice == 1) {
            payment = new MpesaPayment();

        } else if (choice == 2) {
            payment = new CardPayment();

        } else if (choice == 0) {
            System.out.println("Payment cancelled. Order remains pending.");
            return;

        } else {
            System.out.println("Invalid payment method. Order remains pending.");
            return;
        }

        if (!payment.processPayment(amount)) {
            System.out.println("Payment failed. Order remains pending.");
            return;
        }

        boolean paymentSaved = paymentDAO.savePayment(
                newOrder.getId(),
                payment,
                amount
        );

        if (!paymentSaved) {
            System.out.println("Payment could not be saved.");
            System.out.println("Check the database before attempting another payment.");
            return;
        }

        System.out.println("\n========== PAYMENT SUCCESSFUL ==========");
        System.out.println("Order ID: " + newOrder.getId());
        System.out.println("Amount: KSh " + amount);
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.println("Transaction Reference: "
                + payment.getTransactionReference());

        boolean hasPhysical = false;
        boolean hasDigital = false;

        for (CartItem item : cart.getItems()) {

            String type = item.getProduct().getProductType();

            if ("PHYSICAL".equalsIgnoreCase(type)) {
                hasPhysical = true;
            }

            if ("DIGITAL".equalsIgnoreCase(type)) {
                hasDigital = true;
            }
        }

        if (hasPhysical) {

            Delivery physical = new PhysicalDelivery();

            if (physical.processDelivery(
                    newOrder.getId(), customer.getAddress())) {

                boolean physicalSaved = deliveryDAO.saveDelivery(
                        newOrder.getId(),
                        physical,
                        customer.getAddress()
                );

                if (physicalSaved) {
                    System.out.println("Physical delivery record saved.");
                } else {
                    System.out.println("Could not save physical delivery record.");
                }

            } else {
                System.out.println("Physical delivery could not be created. Check customer address.");
            }
        }

        if (hasDigital) {

            Delivery digital = new DigitalDelivery();

            if (digital.processDelivery(newOrder.getId(), null)) {

                boolean digitalSaved = deliveryDAO.saveDelivery(
                        newOrder.getId(),
                        digital,
                        null
                );

                if (digitalSaved) {
                    System.out.println("Digital delivery record saved.");
                } else {
                    System.out.println("Could not save digital delivery record.");
                }

            } else {
                System.out.println("Digital delivery could not be created.");
            }
        }

        System.out.println("\nOrder Status: PAID");
        System.out.println("Thank you for shopping with TechZone!");
    }

    private static void viewOrderHistory(Customer customer) {

        List<Order> orders =
                orderService.getOrdersByCustomer(customer.getId());

        System.out.println("\n========== ORDER HISTORY ==========");

        if (orders.isEmpty()) {
            System.out.println("You have not placed any orders yet.");
            return;
        }

        for (Order order : orders) {

            System.out.println("Order ID: " + order.getId());
            System.out.println("Total: KSh " + order.getTotal());
            System.out.println("Status: " + order.getStatus());
            System.out.println("Date: " + order.getOrderDate());
            System.out.println("----------------------------------");
        }
    }

    // ================= INPUT HELPERS =================

    private static int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid whole number: ");
            scanner.next();
        }

        return scanner.nextInt();
    }

    private static BigDecimal readPrice() {

        try {
            return new BigDecimal(scanner.next().trim());

        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
            return null;
        }
    }
}
