
package com.techzone.dao;

import com.techzone.database.DBConnection;
import com.techzone.model.Cart;
import com.techzone.model.CartItem;
import com.techzone.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {

    // Get an existing cart or create one
    public int getOrCreateCart(int customerId) {

        String selectSQL =
            "SELECT id FROM shopping_carts WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return -1;

            try (PreparedStatement ps = conn.prepareStatement(selectSQL)) {
                ps.setInt(1, customerId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt("id");
                    }
                }
            }

            String insertSQL =
                "INSERT INTO shopping_carts (customer_id) VALUES (?)";

            try (PreparedStatement ps = conn.prepareStatement(
                    insertSQL, Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, customerId);
                ps.executeUpdate();

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        return keys.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Cart error: " + e.getMessage());
        }

        return -1;
    }

    // Add a product or increase its quantity
    public boolean addToCart(int customerId, int productId, int quantity) {

        if (quantity <= 0) return false;

        String productSQL =
            "SELECT product_type, quantity FROM products WHERE id = ?";

        String cartItemSQL =
            "SELECT id, quantity FROM cart_items " +
            "WHERE cart_id = ? AND product_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            conn.setAutoCommit(false);

            try {
                String productType;
                int stock;

                try (PreparedStatement ps = conn.prepareStatement(productSQL)) {
                    ps.setInt(1, productId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }

                        productType = rs.getString("product_type");
                        stock = rs.getInt("quantity");
                    }
                }

                int cartId = -1;

                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT id FROM shopping_carts WHERE customer_id = ?")) {

                    ps.setInt(1, customerId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) cartId = rs.getInt("id");
                    }
                }

                if (cartId == -1) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO shopping_carts (customer_id) VALUES (?)",
                            Statement.RETURN_GENERATED_KEYS)) {

                        ps.setInt(1, customerId);
                        ps.executeUpdate();

                        try (ResultSet keys = ps.getGeneratedKeys()) {
                            if (keys.next()) cartId = keys.getInt(1);
                        }
                    }
                }

                int existingQuantity = 0;
                int cartItemId = -1;

                try (PreparedStatement ps = conn.prepareStatement(cartItemSQL)) {
                    ps.setInt(1, cartId);
                    ps.setInt(2, productId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            cartItemId = rs.getInt("id");
                            existingQuantity = rs.getInt("quantity");
                        }
                    }
                }

                int newQuantity = existingQuantity + quantity;

                if ("PHYSICAL".equals(productType) && newQuantity > stock) {
                    conn.rollback();
                    System.out.println("Not enough stock available.");
                    return false;
                }

                if (cartItemId != -1) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE cart_items SET quantity = ? WHERE id = ?")) {
                        ps.setInt(1, newQuantity);
                        ps.setInt(2, cartItemId);
                        ps.executeUpdate();
                    }
                } else {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO cart_items (cart_id, product_id, quantity) " +
                            "VALUES (?, ?, ?)")) {
                        ps.setInt(1, cartId);
                        ps.setInt(2, productId);
                        ps.setInt(3, quantity);
                        ps.executeUpdate();
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }

        } catch (SQLException e) {
            System.out.println("Add to cart failed: " + e.getMessage());
            return false;
        }
    }

    // View customer's cart
    public Cart getCart(int customerId) {

        int cartId = getOrCreateCart(customerId);

        if (cartId == -1) return null;

        Cart cart = new Cart(cartId, customerId);
        List<CartItem> items = new ArrayList<>();

        String sql =
            "SELECT ci.id, ci.cart_id, ci.quantity, " +
            "p.id AS product_id, p.name, p.description, p.category, " +
            "p.product_type, p.price, p.quantity AS stock " +
            "FROM cart_items ci " +
            "JOIN products p ON ci.product_id = p.id " +
            "WHERE ci.cart_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, cartId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Product product = new Product(
                            rs.getInt("product_id"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("category"),
                            rs.getString("product_type"),
                            rs.getBigDecimal("price"),
                            rs.getInt("stock")
                        );

                        CartItem item = new CartItem(
                            rs.getInt("id"),
                            rs.getInt("cart_id"),
                            product,
                            rs.getInt("quantity")
                        );

                        items.add(item);
                    }
                }
            }

            cart.setItems(items);
            return cart;

        } catch (SQLException e) {
            System.out.println("Could not retrieve cart: " + e.getMessage());
            return null;
        }
    }

    // Update quantity of an existing cart item
    public boolean updateCartItem(int customerId, int cartItemId, int quantity) {

        if (quantity <= 0) return false;

        String sql =
            "UPDATE cart_items ci " +
            "JOIN shopping_carts sc ON ci.cart_id = sc.id " +
            "JOIN products p ON ci.product_id = p.id " +
            "SET ci.quantity = ? " +
            "WHERE ci.id = ? AND sc.customer_id = ? " +
            "AND (p.product_type = 'DIGITAL' OR ? <= p.quantity)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, quantity);
                ps.setInt(2, cartItemId);
                ps.setInt(3, customerId);
                ps.setInt(4, quantity);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Update cart failed: " + e.getMessage());
            return false;
        }
    }

    // Remove an item from the cart
    public boolean removeCartItem(int customerId, int cartItemId) {

        String sql =
            "DELETE ci FROM cart_items ci " +
            "JOIN shopping_carts sc ON ci.cart_id = sc.id " +
            "WHERE ci.id = ? AND sc.customer_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, cartItemId);
                ps.setInt(2, customerId);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Remove cart item failed: " + e.getMessage());
            return false;
        }
    }

    // Empty the cart
    public boolean clearCart(int customerId) {

        String sql =
            "DELETE ci FROM cart_items ci " +
            "JOIN shopping_carts sc ON ci.cart_id = sc.id " +
            "WHERE sc.customer_id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, customerId);
                ps.executeUpdate();
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Clear cart failed: " + e.getMessage());
            return false;
        }
    }
}
