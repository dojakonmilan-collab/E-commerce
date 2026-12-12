
package com.techzone.payment;

import java.math.BigDecimal;
import java.util.UUID;

public class MpesaPayment implements Payment {

    private String transactionReference;

    @Override
    public boolean processPayment(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        transactionReference = "MPESA-" +
                UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();

        System.out.println("M-Pesa payment simulated successfully.");
        System.out.println("Transaction Reference: " +
                transactionReference);

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "MPESA";
    }

    @Override
    public String getTransactionReference() {
        return transactionReference;
    }
}
