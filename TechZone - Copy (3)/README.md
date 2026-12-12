# TechZone – Java E-Commerce Management System

## 1. Project Overview

TechZone is a Java-based e-commerce management system that allows customers to browse products, manage shopping carts, place orders, make payments, and receive product deliveries.

The system uses Java for application development and MySQL for database management. It provides separate interfaces for customers and administrators.

The project demonstrates object-oriented programming, database connectivity, CRUD operations, transaction management, and a layered software architecture.

## 2. Project Objectives

The main objectives of the project are to:

- Develop an online shopping management system using Java.
- Implement customer registration and authentication.
- Allow customers to browse and purchase products.
- Implement shopping cart functionality.
- Manage customer orders and order history.
- Simulate M-Pesa and card payments.
- Support physical and digital product deliveries.
- Provide an administrator panel for managing products, customers, orders, payments, and deliveries.
- Connect the application to a MySQL database using JDBC.

## 3. Technologies Used

- **Programming Language:** Java
- **Database:** MySQL
- **Database Management:** phpMyAdmin
- **Database Server:** XAMPP
- **Database Connectivity:** JDBC
- **IDE:** Visual Studio Code
- **Version:** Java (JDK)

## 4. System Features

### Customer Features

- Customer registration.
- Customer login and authentication.
- View customer profile.
- Update customer profile.
- Delete customer account.
- Browse available products.
- Add products to shopping cart.
- View shopping cart.
- Update cart item quantities.
- Remove cart items.
- Clear shopping cart.
- Checkout and place orders.
- View order history.

### Payment Features

The system supports two simulated payment methods:

- M-Pesa payment.
- Card payment.

The application generates transaction references and saves payment records in the database.

**Note:** Payment processing is simulated and is not connected to live payment providers.

### Delivery Features

The system supports:

- Physical product delivery.
- Digital product delivery.
- Delivery tracking references.
- Delivery record storage.
- Delivery status management through the administrator panel.

### Administrator Features

Administrators can:

- Log in securely.
- View all products.
- Add products.
- Update products.
- Delete products.
- View registered customers.
- View customer orders.
- View items in an order.
- View payment records.
- View delivery records.
- Update delivery status.
- View administrator accounts.
- Remove administrator accounts.

## 5. Project Structure

```text
TechZone/
│
├── src/
│   └── com/techzone/
│       │
│       ├── Main.java
│       ├── AdminSetup.java
│       ├── AdminMenu.java
│       │
│       ├── database/
│       │   └── DBConnection.java
│       │
│       ├── model/
│       │   ├── Product.java
│       │   ├── PhysicalProduct.java
│       │   ├── DigitalProduct.java
│       │   ├── Customer.java
│       │   ├── Cart.java
│       │   ├── CartItem.java
│       │   ├── Order.java
│       │   ├── OrderItem.java
│       │   └── Admin.java
│       │
│       ├── dao/
│       │   ├── ProductDAO.java
│       │   ├── CustomerDAO.java
│       │   ├── OrderDAO.java
│       │   ├── PaymentDAO.java
│       │   ├── CartDAO.java
│       │   ├── DeliveryDAO.java
│       │   ├── AdminDAO.java
│       │   └── AdminManagementDAO.java
│       │
│       ├── service/
│       │   ├── ProductService.java
│       │   ├── CustomerService.java
│       │   ├── OrderService.java
│       │   ├── CartService.java
│       │   ├── PasswordUtil.java
│       │   └── AdminService.java
│       │
│       ├── payment/
│       │   ├── Payment.java
│       │   ├── MpesaPayment.java
│       │   └── CardPayment.java
│       │
│       └── delivery/
│           ├── Delivery.java
│           ├── PhysicalDelivery.java
│           └── DigitalDelivery.java
│
├── lib/
│   └── mysql-connector-j.jar
│
├── README.md
└── out/
```

## 6. Database Configuration

The project uses a MySQL database named:

`techzone_db`

The database contains the following main tables:

1. products
2. customers
3. shopping_carts
4. cart_items
5. orders
6. order_items
7. payments
8. deliveries
9. admins

### Database Setup

1. Install and open XAMPP.
2. Start Apache and MySQL.
3. Open phpMyAdmin.
4. Create a database named `techzone_db`.
5. Create the required tables using the SQL statements prepared for the project.
6. Configure the database connection in `DBConnection.java`.

The JDBC connection should use the correct MySQL database name, username, password, and port configured on your computer.

## 7. How to Run the Project

### Requirements

- Java Development Kit (JDK).
- XAMPP.
- MySQL.
- Visual Studio Code.
- MySQL Connector/J.

### Step 1: Start MySQL

Open XAMPP and start MySQL.

### Step 2: Open the Project

Open the TechZone project folder in Visual Studio Code.

### Step 3: Compile the Project

Open the terminal in the project root directory and run:

```powershell
javac -cp "lib\*" -d out (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

### Step 4: Create an Administrator Account

Run:

```powershell
java -cp "out;lib\*" com.techzone.AdminSetup
```

Follow the prompts to create an administrator account.

### Step 5: Run the Application

Run:

```powershell
java -cp "out;lib\*" com.techzone.Main
```

### Step 6: Use the System

The main menu provides the following options:

1. Customer Registration
2. Customer Login
3. Admin Login
0. Exit

Customers can register and log in to shop, while administrators can log in to manage the system.

## 8. Object-Oriented Programming Concepts

The project demonstrates the following OOP concepts:

- **Encapsulation:** Classes use fields and methods to manage object data.
- **Inheritance:** PhysicalProduct and DigitalProduct extend Product; delivery and payment classes also use inheritance.
- **Polymorphism:** Different payment and delivery implementations provide specialized behaviour.
- **Abstraction:** Abstract classes and interfaces define common behaviour for related classes.

## 9. Database Architecture

The application uses the DAO (Data Access Object) pattern to separate database operations from business logic.

- **Model Layer:** Represents system entities.
- **DAO Layer:** Handles communication with the MySQL database.
- **Service Layer:** Implements application business logic.
- **Main and Menu Classes:** Handle user interaction.
- **Payment Package:** Handles payment simulations.
- **Delivery Package:** Handles physical and digital delivery processing.

## 10. Security

The project includes password hashing using PBKDF2WithHmacSHA256 with randomly generated salts.

Prepared statements are used for database operations to help prevent SQL injection.

## 11. Testing

The following system functionalities were tested:

- Customer registration and login.
- Product browsing.
- Shopping cart operations.
- Order placement.
- M-Pesa payment simulation.
- Card payment simulation.
- Physical delivery processing.
- Digital delivery processing.
- Order history retrieval.
- Administrator login.
- Product management.
- Customer management.
- Order management.
- Payment and delivery management.
- Database record creation and updates.

The application was successfully connected to MySQL, and the tested operations were reflected in the database.

## 12. Limitations

- M-Pesa and card payments are simulated and are not connected to live payment gateways.
- Delivery processing is simulated and does not use an external logistics provider.
- The application uses a console-based interface.

## 13. Conclusion

TechZone demonstrates how Java and MySQL can be used to develop an e-commerce management system.

The project brings together object-oriented programming, database connectivity, customer management, product management, shopping cart operations, order processing, payment simulation, and delivery management.

It provides a foundation for further development into a fully integrated online shopping platform.

---

**Project Name:** TechZone E-Commerce Management System  
**Programming Language:** Java  
**Database:** MySQL  
**Database Connectivity:** JDBC