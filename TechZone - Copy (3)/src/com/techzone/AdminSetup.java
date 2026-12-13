package com.techzone;

import com.techzone.service.AdminService;
import java.util.Scanner;

public class AdminSetup {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AdminService adminService = new AdminService();

        System.out.println("===== TECHZONE ADMIN SETUP =====");

        System.out.print("Enter administrator name: ");
        String name = scanner.nextLine();

        System.out.print("Enter administrator email: ");
        String email = scanner.nextLine();

        System.out.print("Enter administrator password: ");
        String password = scanner.nextLine();

        boolean registered = adminService.registerAdmin(
                name, email, password
        );

        if (registered) {
            System.out.println(
                    "\nAdministrator account created successfully!"
            );
        } else {
            System.out.println(
                    "\nAdministrator registration failed."
            );
        }

        scanner.close();
    }
}
