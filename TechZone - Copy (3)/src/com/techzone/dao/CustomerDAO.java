
package com.techzone.dao;

import com.techzone.database.DBConnection;
import com.techzone.model.Customer;

import java.sql.*;

public class CustomerDAO {

    // Register customer
    public boolean registerCustomer(Customer customer) {

        String sql = "INSERT INTO customers " +
                "(name, email, phone, address, password_hash) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, customer.getName());
                ps.setString(2, customer.getEmail());
                ps.setString(3, customer.getPhone());
                ps.setString(4, customer.getAddress());
                ps.setString(5, customer.getPasswordHash());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Email already registered.");
            return false;

        } catch (SQLException e) {
            System.out.println("Registration error: " + e.getMessage());
            return false;
        }
    }

    // Find customer by email
    public Customer getCustomerByEmail(String email) {

        String sql = "SELECT * FROM customers WHERE email = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return mapCustomer(rs);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Customer search error: " + e.getMessage());
        }

        return null;
    }

    // Find customer by ID
    public Customer getCustomerById(int id) {

        String sql = "SELECT * FROM customers WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return mapCustomer(rs);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Customer search error: " + e.getMessage());
        }

        return null;
    }

    // Update customer details
    public boolean updateCustomer(Customer customer) {

        String sql = "UPDATE customers SET name=?, email=?, " +
                "phone=?, address=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, customer.getName());
                ps.setString(2, customer.getEmail());
                ps.setString(3, customer.getPhone());
                ps.setString(4, customer.getAddress());
                ps.setInt(5, customer.getId());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
            return false;
        }
    }

    // Delete customer
    public boolean deleteCustomer(int id) {

        String sql = "DELETE FROM customers WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
            return false;
        }
    }

    private Customer mapCustomer(ResultSet rs) throws SQLException {

        return new Customer(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("phone"),
            rs.getString("address"),
            rs.getString("password_hash")
        );
    }
}
