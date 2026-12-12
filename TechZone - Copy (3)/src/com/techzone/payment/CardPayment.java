
package com.techzone.payment;

import java.math.BigDecimal;
import java.util.UUID;

public class CardPayment implements Payment {

    private String transactionReference;

    @Override
    public boolean processPayment(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        transactionReference = "CARD-" +
                UUID.randomUUID().toString()
                .substring(0, 8).toUpperCase();

        System.out.println("Card payment simulated successfully.");
        System.out.println("Transaction Reference: " +
                transactionReference);

        return true;
    }

    @Override
    public String getPaymentMethod() {
        return "CARD";
    }

    @Override
    public String getTransactionReference() {
        return transactionReference;
    }
}
