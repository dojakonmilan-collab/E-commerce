
package com.techzone.service;

import com.techzone.dao.CustomerDAO;
import com.techzone.model.Customer;

public class CustomerService {

    private final CustomerDAO customerDAO = new CustomerDAO();

    // Register a new customer
    public boolean registerCustomer(
            String name, String email, String phone,
            String address, String password) {

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.length() < 8) {

            System.out.println("Enter valid details. Password must have at least 8 characters.");
            return false;
        }

        String passwordHash = PasswordUtil.hashPassword(password);

        Customer customer = new Customer(
            name.trim(),
            email.trim().toLowerCase(),
            phone,
            address,
            passwordHash
        );

        return customerDAO.registerCustomer(customer);
    }

    // Login customer
    public Customer loginCustomer(String email, String password) {

        if (email == null || password == null) {
            return null;
        }

        Customer customer = customerDAO.getCustomerByEmail(
            email.trim().toLowerCase()
        );

        if (customer == null) {
            return null;
        }

        boolean valid = PasswordUtil.verifyPassword(
            password, customer.getPasswordHash()
        );

        return valid ? customer : null;
    }

    // Find customer
    public Customer getCustomerById(int id) {
        return customerDAO.getCustomerById(id);
    }

    // Update customer details
    public boolean updateCustomer(Customer customer) {
        return customerDAO.updateCustomer(customer);
    }

    // Delete customer
    public boolean deleteCustomer(int id) {
        return customerDAO.deleteCustomer(id);
    }
}
