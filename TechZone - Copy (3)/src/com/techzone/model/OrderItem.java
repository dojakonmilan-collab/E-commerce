

package com.techzone.model;

import java.math.BigDecimal;

public class OrderItem {

    private int id;
    private int orderId;
    private Product product;
    private int quantity;
    private BigDecimal unitPrice;

    public OrderItem(int id, int orderId, Product product,
                     int quantity, BigDecimal unitPrice) {

        this.id = id;
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getId() {
        return id;
    }

    public int getOrderId() {
        return orderId;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
