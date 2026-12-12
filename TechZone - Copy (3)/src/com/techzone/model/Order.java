
package com.techzone.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private int id;
    private int customerId;
    private BigDecimal total;
    private String status;
    private Timestamp orderDate;
    private List<OrderItem> items;

    public Order(int id, int customerId, BigDecimal total,
                 String status, Timestamp orderDate) {

        this.id = id;
        this.customerId = customerId;
        this.total = total;
        this.status = status;
        this.orderDate = orderDate;
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
