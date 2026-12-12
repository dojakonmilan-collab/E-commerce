
package com.techzone.dao;

import com.techzone.database.DBConnection;
import com.techzone.delivery.Delivery;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeliveryDAO {

    public boolean saveDelivery(int orderId, Delivery delivery,
                                String address) {

        if (orderId <= 0 || delivery == null) {
            return false;
        }

        String sql = "INSERT INTO deliveries " +
                "(order_id, delivery_type, delivery_address, " +
                "tracking_number, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, orderId);
                stmt.setString(2, delivery.getDeliveryType());
                stmt.setString(3, address);
                stmt.setString(4, delivery.getTrackingNumber());
                stmt.setString(5, "PENDING");

                return stmt.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Delivery database error: "
                    + e.getMessage());
            return false;
        }
    }
}
