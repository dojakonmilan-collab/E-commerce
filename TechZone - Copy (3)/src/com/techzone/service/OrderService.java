
package com.techzone.service;

import com.techzone.dao.OrderDAO;
import com.techzone.model.Order;

import java.util.List;

public class OrderService {

    private final OrderDAO orderDAO = new OrderDAO();

    public boolean placeOrder(int customerId) {
        return orderDAO.placeOrder(customerId);
    }

    public List<Order> getOrdersByCustomer(int customerId) {
        return orderDAO.getOrdersByCustomer(customerId);
    }
}
