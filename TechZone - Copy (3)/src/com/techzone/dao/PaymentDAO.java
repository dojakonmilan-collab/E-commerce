
package com.techzone.dao;

import com.techzone.database.DBConnection;
import com.techzone.payment.Payment;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PaymentDAO {

    public boolean savePayment(int orderId, Payment payment,
                               BigDecimal amount) {

        if (payment == null || amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0 ||
                payment.getTransactionReference() == null) {
            return false;
        }

        String sql = "INSERT INTO payments " +
                "(order_id, payment_method, amount, " +
                "transaction_reference, status) " +
                "VALUES (?, ?, ?, ?, ?)";

        String updateOrder = "UPDATE orders SET status = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection()) {

            if (conn == null) {
                return false;
            }

            conn.setAutoCommit(false);

            try {
                // Save payment record
                try (PreparedStatement stmt =
                        conn.prepareStatement(sql)) {

                    stmt.setInt(1, orderId);
                    stmt.setString(2, payment.getPaymentMethod());
                    stmt.setBigDecimal(3, amount);
                    stmt.setString(4,
                            payment.getTransactionReference());
                    stmt.setString(5, "SUCCESS");

                    stmt.executeUpdate();
                }

                // Mark order as paid
                try (PreparedStatement stmt =
                        conn.prepareStatement(updateOrder)) {

                    stmt.setString(1, "PAID");
                    stmt.setInt(2, orderId);

                    int updated = stmt.executeUpdate();

                    if (updated == 0) {
                        conn.rollback();
                        return false;
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Payment database error: "
                        + e.getMessage());
                return false;

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }
}
