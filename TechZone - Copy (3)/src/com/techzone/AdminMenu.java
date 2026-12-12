
package com.techzone;

import com.techzone.model.Admin;
import com.techzone.model.Product;
import com.techzone.service.ProductService;
import com.techzone.dao.AdminDAO;
import com.techzone.dao.AdminManagementDAO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {

    private final Scanner scanner = new Scanner(System.in);

    private final ProductService productService = new ProductService();
    private final AdminDAO adminDAO = new AdminDAO();
    private final AdminManagementDAO managementDAO =
            new AdminManagementDAO();

    public void showMenu(Admin admin) {

        while (true) {

            System.out.println("\n========== TECHZONE ADMIN PANEL ==========");
            System.out.println("Administrator: " + admin.getName());

            System.out.println("\n--- PRODUCT MANAGEMENT ---");
            System.out.println("1. View All Products");
            System.out.println("2. Add Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");

            System.out.println("\n--- CUSTOMER AND ORDER MANAGEMENT ---");
            System.out.println("5. View All Customers");
            System.out.println("6. View All Orders");
            System.out.println("11. View Items in an Order");

            System.out.println("\n--- PAYMENT AND DELIVERY MANAGEMENT ---");
            System.out.println("7. View Payment Records");
            System.out.println("8. View Delivery Records");
            System.out.println("9. Update Delivery Status");

            System.out.println("\n--- ADMINISTRATION ---");
            System.out.println("10. View Administrator Accounts");
            System.out.println("12. Remove Administrator");
            System.out.println("0. Logout");

            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {

                case 1 -> viewProducts();
                case 2 -> addProduct();
                case 3 -> updateProduct();
                case 4 -> deleteProduct();

                case 5 -> managementDAO.viewAllCustomers();
                case 6 -> managementDAO.viewAllOrders();

                case 7 -> managementDAO.viewAllPayments();
                case 8 -> managementDAO.viewAllDeliveries();
                case 9 -> updateDeliveryStatus();

                case 10 -> viewAdmins();
                case 11 -> viewOrderItems();
                case 12 -> removeAdmin(admin);

                case 0 -> {
                    System.out.println("Admin logged out.");
                    return;
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    // ================= PRODUCT MANAGEMENT =================

    private void viewProducts() {

        List<Product> products = productService.getAllProducts();

        System.out.println("\n========== ALL PRODUCTS ==========");

        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
            System.out.println("--------------------------------");
        }
    }

    private void addProduct() {

        scanner.nextLine();

        System.out.print("Product name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Category: ");
        String category = scanner.nextLine();

        System.out.print("Type (PHYSICAL/DIGITAL): ");
        String type = scanner.nextLine().trim().toUpperCase();

        if (!type.equals("PHYSICAL") && !type.equals("DIGITAL")) {
            System.out.println("Invalid product type.");
            return;
        }

        System.out.print("Price: ");
        BigDecimal price = readPrice();

        System.out.print("Quantity: ");
        int quantity = readInt();

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0
                || quantity < 0) {
            System.out.println("Invalid price or quantity.");
            return;
        }

        Product product = new Product(
                name, description, category, type, price, quantity
        );

        if (productService.addProduct(product)) {
            System.out.println("Product added successfully.");
        } else {
            System.out.println("Could not add product.");
        }
    }

    private void updateProduct() {

        viewProducts();

        System.out.print("Enter product ID to update: ");
        int id = readInt();

        Product existing = productService.getProductById(id);

        if (existing == null) {
            System.out.println("Product not found.");
            return;
        }

        scanner.nextLine();

        System.out.print("New name: ");
        String name = scanner.nextLine();

        System.out.print("New description: ");
        String description = scanner.nextLine();

        System.out.print("New category: ");
        String category = scanner.nextLine();

        System.out.print("New type (PHYSICAL/DIGITAL): ");
        String type = scanner.nextLine().trim().toUpperCase();

        if (!type.equals("PHYSICAL") && !type.equals("DIGITAL")) {
            System.out.println("Invalid product type.");
            return;
        }

        System.out.print("New price: ");
        BigDecimal price = readPrice();

        System.out.print("New quantity: ");
        int quantity = readInt();

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0
                || quantity < 0) {
            System.out.println("Invalid price or quantity.");
            return;
        }

        Product updated = new Product(
                id, name, description, category, type, price, quantity
        );

        if (productService.updateProduct(updated)) {
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product update failed.");
        }
    }

    private void deleteProduct() {

        viewProducts();

        System.out.print("Enter product ID to delete: ");
        int id = readInt();

        System.out.print("Confirm deletion? YES/NO: ");
        String answer = scanner.next();

        if (!answer.equalsIgnoreCase("YES")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        if (productService.deleteProduct(id)) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product deletion failed.");
        }
    }

    // ================= ADMINISTRATION =================

    private void viewAdmins() {

        System.out.println("\n========== ADMINISTRATORS ==========");

        List<Admin> admins = adminDAO.getAllAdmins();

        if (admins.isEmpty()) {
            System.out.println("No administrators found.");
            return;
        }

        for (Admin admin : admins) {
            System.out.println(admin);
            System.out.println("--------------------------------");
        }
    }

    private void removeAdmin(Admin currentAdmin) {

        int totalAdmins = adminDAO.countAdmins();

        if (totalAdmins <= 1) {
            System.out.println(
                    "Cannot remove the last administrator."
            );
            return;
        }

        viewAdmins();

        System.out.print("Enter administrator ID to remove: ");
        int adminId = readInt();

        if (adminId <= 0) {
            System.out.println("Invalid administrator ID.");
            return;
        }

        if (adminId == currentAdmin.getId()) {
            System.out.println(
                    "You cannot remove your own administrator account."
            );
            return;
        }

        System.out.print(
                "Are you sure you want to remove this administrator? YES/NO: "
        );

        String answer = scanner.next();

        if (!answer.equalsIgnoreCase("YES")) {
            System.out.println("Administrator removal cancelled.");
            return;
        }

        if (adminDAO.deleteAdmin(adminId)) {
            System.out.println(
                    "Administrator removed successfully."
            );
        } else {
            System.out.println(
                    "Administrator removal failed. Check the ID."
            );
        }
    }

    // ================= ORDER MANAGEMENT =================

    private void viewOrderItems() {

        System.out.print("Enter Order ID: ");
        int orderId = readInt();

        if (orderId <= 0) {
            System.out.println("Invalid order ID.");
            return;
        }

        managementDAO.viewOrderItems(orderId);
    }

    // ================= DELIVERY MANAGEMENT =================

    private void updateDeliveryStatus() {

        managementDAO.viewAllDeliveries();

        System.out.print("Enter Delivery ID: ");
        int deliveryId = readInt();

        if (deliveryId <= 0) {
            System.out.println("Invalid delivery ID.");
            return;
        }

        System.out.println("\nSelect new delivery status:");
        System.out.println("1. PENDING");
        System.out.println("2. IN_TRANSIT");
        System.out.println("3. DELIVERED");
        System.out.println("4. CANCELLED");
        System.out.print("Choose status: ");

        int choice = readInt();

        String status;

        switch (choice) {
            case 1 -> status = "PENDING";
            case 2 -> status = "IN_TRANSIT";
            case 3 -> status = "DELIVERED";
            case 4 -> status = "CANCELLED";

            default -> {
                System.out.println("Invalid status.");
                return;
            }
        }

        if (managementDAO.updateDeliveryStatus(deliveryId, status)) {
            System.out.println(
                    "Delivery status updated successfully!"
            );
        } else {
            System.out.println(
                    "Delivery status update failed."
            );
        }
    }

    // ================= INPUT HELPERS =================

    private int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid whole number: ");
            scanner.next();
        }

        return scanner.nextInt();
    }

    private BigDecimal readPrice() {

        try {
            return new BigDecimal(scanner.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
            return null;
        }
    }
}
