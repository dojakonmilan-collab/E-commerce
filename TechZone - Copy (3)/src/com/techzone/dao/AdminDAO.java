
package com.techzone.dao;

import com.techzone.database.DBConnection;
import com.techzone.model.Admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    // ================= REGISTER ADMIN =================

    public boolean registerAdmin(Admin admin) {

        String sql = "INSERT INTO admins (name, email, password_hash) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, admin.getName());
                stmt.setString(2, admin.getEmail());
                stmt.setString(3, admin.getPasswordHash());

                return stmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Admin registration error: " + e.getMessage());
            return false;
        }
    }

    // ================= FIND ADMIN BY EMAIL =================

    public Admin getAdminByEmail(String email) {

        String sql = "SELECT * FROM admins WHERE email = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, email);

                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {
                        return mapAdmin(rs);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Admin search error: " + e.getMessage());
        }

        return null;
    }

    // ================= FIND ADMIN BY ID =================

    public Admin getAdminById(int id) {

        String sql = "SELECT * FROM admins WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return null;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, id);

                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {
                        return mapAdmin(rs);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Admin search error: " + e.getMessage());
        }

        return null;
    }

    // ================= GET ALL ADMINS =================

    public List<Admin> getAllAdmins() {

        List<Admin> admins = new ArrayList<>();

        String sql = "SELECT * FROM admins ORDER BY id";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return admins;

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    admins.add(mapAdmin(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Admin listing error: " + e.getMessage());
        }

        return admins;
    }

    // ================= COUNT ADMINS =================

    public int countAdmins() {

        String sql = "SELECT COUNT(*) FROM admins";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return 0;

            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            System.out.println("Admin count error: " + e.getMessage());
        }

        return 0;
    }

    // ================= DELETE ADMIN =================

    public boolean deleteAdmin(int adminId) {

        String sql = "DELETE FROM admins WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) return false;

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, adminId);

                return stmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Admin deletion error: " + e.getMessage());
            return false;
        }
    }

    // ================= MAP ADMIN =================

    private Admin mapAdmin(ResultSet rs) throws SQLException {

        return new Admin(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password_hash")
        );
    }
}
