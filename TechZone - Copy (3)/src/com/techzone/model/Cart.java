
package com.techzone.model;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private int id;
    private int customerId;
    private List<CartItem> items;

    public Cart(int id, int customerId) {
        this.id = id;
        this.customerId = customerId;
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }
}

