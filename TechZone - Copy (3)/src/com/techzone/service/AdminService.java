
package com.techzone.service;

import com.techzone.dao.AdminDAO;
import com.techzone.model.Admin;

public class AdminService {

    private final AdminDAO adminDAO = new AdminDAO();

    // Register administrator
    public boolean registerAdmin(String name, String email, String password) {

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.length() < 8) {

            System.out.println(
                    "Invalid details. Password must have at least 8 characters."
            );
            return false;
        }

        if (adminDAO.getAdminByEmail(email.trim()) != null) {
            System.out.println(
                    "An administrator with this email already exists."
            );
            return false;
        }

        String passwordHash = PasswordUtil.hashPassword(password);

        Admin admin = new Admin(
                name.trim(),
                email.trim(),
                passwordHash
        );

        return adminDAO.registerAdmin(admin);
    }

    // Login administrator
    public Admin loginAdmin(String email, String password) {

        if (email == null || password == null) {
            return null;
        }

        Admin admin = adminDAO.getAdminByEmail(email.trim());

        if (admin == null) {
            return null;
        }

        boolean valid = PasswordUtil.verifyPassword(
                password,
                admin.getPasswordHash()
        );

        return valid ? admin : null;
    }
}
