
package com.techzone.service;

import com.techzone.dao.CartDAO;
import com.techzone.model.Cart;

public class CartService {

    private final CartDAO cartDAO = new CartDAO();

    public boolean addToCart(int customerId, int productId, int quantity) {
        return cartDAO.addToCart(customerId, productId, quantity);
    }

    public Cart getCart(int customerId) {
        return cartDAO.getCart(customerId);
    }

    public boolean updateCartItem(int customerId, int cartItemId, int quantity) {
        return cartDAO.updateCartItem(customerId, cartItemId, quantity);
    }

    public boolean removeCartItem(int customerId, int cartItemId) {
        return cartDAO.removeCartItem(customerId, cartItemId);
    }

    public boolean clearCart(int customerId) {
        return cartDAO.clearCart(customerId);
    }
}
