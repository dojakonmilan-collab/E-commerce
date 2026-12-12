
package com.techzone.model;

import java.math.BigDecimal;

public class CartItem {

    private int id;
    private int cartId;
    private Product product;
    private int quantity;

    public CartItem(int id, int cartId, Product product, int quantity) {
        this.id = id;
        this.cartId = cartId;
        this.product = product;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public int getCartId() {
        return cartId;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
