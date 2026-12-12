
package com.techzone.dao;

import com.techzone.database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminManagementDAO {

    // ================= CUSTOMER MANAGEMENT =================

    public void viewAllCustomers() {

        String sql = "SELECT id, name, email, phone, address, created_at " +
                     "FROM customers ORDER BY id DESC";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return;

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n========== REGISTERED CUSTOMERS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Customer ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("Address: " + rs.getString("address"));
                    System.out.println("Registered: " + rs.getTimestamp("created_at"));
                    System.out.println("--------------------------------------");
                }

                if (!found) {
                    System.out.println("No customers found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Customer retrieval error: " + e.getMessage());
        }
    }

    // ================= ORDER MANAGEMENT =================

    public void viewAllOrders() {

        String sql = "SELECT o.id, o.customer_id, c.name, c.email, " +
                     "o.total, o.status, o.order_date " +
                     "FROM orders o " +
                     "JOIN customers c ON o.customer_id = c.id " +
                     "ORDER BY o.id DESC";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return;

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n========== ALL CUSTOMER ORDERS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Order ID: " + rs.getInt("id"));
                    System.out.println("Customer ID: " + rs.getInt("customer_id"));
                    System.out.println("Customer: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Total: KSh " + rs.getBigDecimal("total"));
                    System.out.println("Status: " + rs.getString("status"));
                    System.out.println("Date: " + rs.getTimestamp("order_date"));
                    System.out.println("--------------------------------------");
                }

                if (!found) {
                    System.out.println("No orders found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Order retrieval error: " + e.getMessage());
        }
    }

    // View individual products belonging to an order
    public void viewOrderItems(int orderId) {

        String sql = "SELECT oi.id, oi.product_id, p.name, " +
                     "oi.quantity, oi.unit_price, " +
                     "(oi.quantity * oi.unit_price) AS line_total " +
                     "FROM order_items oi " +
                     "JOIN products p ON oi.product_id = p.id " +
                     "WHERE oi.order_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, orderId);

                try (ResultSet rs = stmt.executeQuery()) {

                    System.out.println("\n========== ORDER ITEMS ==========");
                    System.out.println("Order ID: " + orderId);

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println("Item ID: " + rs.getInt("id"));
                        System.out.println("Product ID: " + rs.getInt("product_id"));
                        System.out.println("Product: " + rs.getString("name"));
                        System.out.println("Quantity: " + rs.getInt("quantity"));
                        System.out.println("Unit Price: KSh " +
                                rs.getBigDecimal("unit_price"));
                        System.out.println("Line Total: KSh " +
                                rs.getBigDecimal("line_total"));
                        System.out.println("--------------------------------");
                    }

                    if (!found) {
                        System.out.println("No items found for this order.");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Order item retrieval error: " + e.getMessage());
        }
    }

    // ================= PAYMENT MANAGEMENT =================

    public void viewAllPayments() {

        String sql = "SELECT p.id, p.order_id, c.name, " +
                     "p.payment_method, p.amount, " +
                     "p.transaction_reference, p.status, p.payment_date " +
                     "FROM payments p " +
                     "JOIN orders o ON p.order_id = o.id " +
                     "JOIN customers c ON o.customer_id = c.id " +
                     "ORDER BY p.id DESC";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return;

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n========== PAYMENT RECORDS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Payment ID: " + rs.getInt("id"));
                    System.out.println("Order ID: " + rs.getInt("order_id"));
                    System.out.println("Customer: " + rs.getString("name"));
                    System.out.println("Method: " + rs.getString("payment_method"));
                    System.out.println("Amount: KSh " + rs.getBigDecimal("amount"));
                    System.out.println("Reference: " +
                            rs.getString("transaction_reference"));
                    System.out.println("Status: " + rs.getString("status"));
                    System.out.println("Date: " + rs.getTimestamp("payment_date"));
                    System.out.println("--------------------------------------");
                }

                if (!found) {
                    System.out.println("No payment records found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Payment retrieval error: " + e.getMessage());
        }
    }

    // ================= DELIVERY MANAGEMENT =================

    public void viewAllDeliveries() {

        String sql = "SELECT d.id, d.order_id, c.name, " +
                     "d.delivery_type, d.delivery_address, " +
                     "d.tracking_number, d.status, d.delivery_date " +
                     "FROM deliveries d " +
                     "JOIN orders o ON d.order_id = o.id " +
                     "JOIN customers c ON o.customer_id = c.id " +
                     "ORDER BY d.id DESC";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return;

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                System.out.println("\n========== DELIVERY RECORDS ==========");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Delivery ID: " + rs.getInt("id"));
                    System.out.println("Order ID: " + rs.getInt("order_id"));
                    System.out.println("Customer: " + rs.getString("name"));
                    System.out.println("Type: " + rs.getString("delivery_type"));
                    System.out.println("Address: " + rs.getString("delivery_address"));
                    System.out.println("Tracking Number: " +
                            rs.getString("tracking_number"));
                    System.out.println("Status: " + rs.getString("status"));
                    System.out.println("Delivery Date: " +
                            rs.getTimestamp("delivery_date"));
                    System.out.println("--------------------------------------");
                }

                if (!found) {
                    System.out.println("No delivery records found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Delivery retrieval error: " + e.getMessage());
        }
    }

    // Update delivery status
    public boolean updateDeliveryStatus(int deliveryId, String status) {

        if (deliveryId <= 0 || status == null) {
            return false;
        }

        String normalizedStatus = status.trim().toUpperCase();

        if (!normalizedStatus.equals("PENDING")
                && !normalizedStatus.equals("IN_TRANSIT")
                && !normalizedStatus.equals("DELIVERED")
                && !normalizedStatus.equals("CANCELLED")) {

            System.out.println("Invalid delivery status.");
            return false;
        }

        String sql = "UPDATE deliveries SET status = ?, " +
                     "delivery_date = CASE WHEN ? = 'DELIVERED' " +
                     "THEN CURRENT_TIMESTAMP ELSE delivery_date END " +
                     "WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, normalizedStatus);
                stmt.setString(2, normalizedStatus);
                stmt.setInt(3, deliveryId);

                return stmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Delivery update error: " + e.getMessage());
            return false;
        }
    }
}
