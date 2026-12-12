package com.techzone.dao;

import com.techzone.database.DBConnection;
import com.techzone.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // Add product
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products " +
                "(name, description, category, product_type, price, quantity) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, product.getName());
                ps.setString(2, product.getDescription());
                ps.setString(3, product.getCategory());
                ps.setString(4, product.getProductType());
                ps.setBigDecimal(5, product.getPrice());
                ps.setInt(6, product.getQuantity());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error adding product: " + e.getMessage());
            return false;
        }
    }

    // Get all products
    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return products;

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {

                    Product product = new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("category"),
                            rs.getString("product_type"),
                            rs.getBigDecimal("price"),
                            rs.getInt("quantity")
                    );

                    products.add(product);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving products: " + e.getMessage());
        }

        return products;
    }

    // Find product by ID
    public Product getProductById(int id) {

        String sql = "SELECT * FROM products WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Product(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("description"),
                                rs.getString("category"),
                                rs.getString("product_type"),
                                rs.getBigDecimal("price"),
                                rs.getInt("quantity")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error finding product: " + e.getMessage());
        }

        return null;
    }

    // Update product
    public boolean updateProduct(Product product) {

        String sql = "UPDATE products SET name=?, description=?, " +
                "category=?, product_type=?, price=?, quantity=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, product.getName());
                ps.setString(2, product.getDescription());
                ps.setString(3, product.getCategory());
                ps.setString(4, product.getProductType());
                ps.setBigDecimal(5, product.getPrice());
                ps.setInt(6, product.getQuantity());
                ps.setInt(7, product.getId());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error updating product: " + e.getMessage());
            return false;
        }
    }

    // Delete product
    public boolean deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error deleting product: " + e.getMessage());
            return false;
        }
    }
}