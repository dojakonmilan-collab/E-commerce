
package com.techzone.dao;

import com.techzone.database.DBConnection;
import com.techzone.model.Order;
import com.techzone.model.OrderItem;
import com.techzone.model.Product;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    // Place an order using all items in the customer's cart
    public boolean placeOrder(int customerId) {

        String cartSQL =
            "SELECT id FROM shopping_carts WHERE customer_id = ? FOR UPDATE";

        String itemsSQL =
            "SELECT ci.id, ci.quantity, p.id AS product_id, p.name, " +
            "p.description, p.category, p.product_type, p.price, " +
            "p.quantity AS stock " +
            "FROM cart_items ci " +
            "JOIN products p ON ci.product_id = p.id " +
            "WHERE ci.cart_id = ? ORDER BY p.id FOR UPDATE";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            conn.setAutoCommit(false);

            try {
                int cartId;

                try (PreparedStatement ps = conn.prepareStatement(cartSQL)) {
                    ps.setInt(1, customerId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            System.out.println("Shopping cart not found.");
                            return false;
                        }

                        cartId = rs.getInt("id");
                    }
                }

                List<OrderItem> items = new ArrayList<>();
                BigDecimal total = BigDecimal.ZERO;

                try (PreparedStatement ps = conn.prepareStatement(itemsSQL)) {
                    ps.setInt(1, cartId);

                    try (ResultSet rs = ps.executeQuery()) {

                        while (rs.next()) {

                            int quantity = rs.getInt("quantity");
                            int stock = rs.getInt("stock");
                            String type = rs.getString("product_type");

                            if (quantity <= 0) {
                                conn.rollback();
                                System.out.println("Invalid cart quantity.");
                                return false;
                            }

                            if ("PHYSICAL".equals(type) && quantity > stock) {
                                conn.rollback();
                                System.out.println(
                                    "Insufficient stock for " + rs.getString("name")
                                );
                                return false;
                            }

                            Product product = new Product(
                                rs.getInt("product_id"),
                                rs.getString("name"),
                                rs.getString("description"),
                                rs.getString("category"),
                                type,
                                rs.getBigDecimal("price"),
                                stock
                            );

                            OrderItem item = new OrderItem(
                                rs.getInt("id"),
                                0,
                                product,
                                quantity,
                                rs.getBigDecimal("price")
                            );

                            items.add(item);

                            total = total.add(
                                item.getUnitPrice().multiply(
                                    BigDecimal.valueOf(quantity)
                                )
                            );
                        }
                    }
                }

                if (items.isEmpty()) {
                    conn.rollback();
                    System.out.println("Your shopping cart is empty.");
                    return false;
                }

                int orderId;

                String insertOrder =
                    "INSERT INTO orders (customer_id, total, status) " +
                    "VALUES (?, ?, 'PENDING')";

                try (PreparedStatement ps = conn.prepareStatement(
                        insertOrder, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, customerId);
                    ps.setBigDecimal(2, total);
                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Could not create order.");
                        }

                        orderId = keys.getInt(1);
                    }
                }

                String insertItem =
                    "INSERT INTO order_items " +
                    "(order_id, product_id, quantity, unit_price) " +
                    "VALUES (?, ?, ?, ?)";

                String reduceStock =
                    "UPDATE products SET quantity = quantity - ? " +
                    "WHERE id = ? AND product_type = 'PHYSICAL' " +
                    "AND quantity >= ?";

                try (PreparedStatement itemPS = conn.prepareStatement(insertItem);
                     PreparedStatement stockPS = conn.prepareStatement(reduceStock)) {

                    for (OrderItem item : items) {

                        itemPS.setInt(1, orderId);
                        itemPS.setInt(2, item.getProduct().getId());
                        itemPS.setInt(3, item.getQuantity());
                        itemPS.setBigDecimal(4, item.getUnitPrice());
                        itemPS.executeUpdate();

                        if ("PHYSICAL".equals(item.getProduct().getProductType())) {

                            stockPS.setInt(1, item.getQuantity());
                            stockPS.setInt(2, item.getProduct().getId());
                            stockPS.setInt(3, item.getQuantity());

                            if (stockPS.executeUpdate() != 1) {
                                throw new SQLException(
                                    "Stock update failed for " +
                                    item.getProduct().getName()
                                );
                            }
                        }
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(
                        "DELETE FROM cart_items WHERE cart_id = ?")) {

                    ps.setInt(1, cartId);
                    ps.executeUpdate();
                }

                conn.commit();

                System.out.println("Order placed successfully!");
                System.out.println("Order ID: " + orderId);
                System.out.println("Total: KSh " + total);

                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            System.out.println("Order failed: " + e.getMessage());
            return false;
        }
    }

    // Retrieve a customer's order history
    public List<Order> getOrdersByCustomer(int customerId) {

        List<Order> orders = new ArrayList<>();

        String sql =
            "SELECT id, customer_id, total, status, order_date " +
            "FROM orders WHERE customer_id = ? ORDER BY order_date DESC";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return orders;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, customerId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Order order = new Order(
                            rs.getInt("id"),
                            rs.getInt("customer_id"),
                            rs.getBigDecimal("total"),
                            rs.getString("status"),
                            rs.getTimestamp("order_date")
                        );

                        orders.add(order);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve orders: " + e.getMessage());
        }

        return orders;
    }
}
