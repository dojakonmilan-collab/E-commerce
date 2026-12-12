
package com.techzone.payment;

import java.math.BigDecimal;

public interface Payment {

    boolean processPayment(BigDecimal amount);

    String getPaymentMethod();

    String getTransactionReference();
}
