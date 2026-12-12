
package com.techzone.model;

public class Customer {

    private int id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String passwordHash;

    public Customer(String name, String email, String phone,
                    String address, String passwordHash) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.passwordHash = passwordHash;
    }

    public Customer(int id, String name, String email,
                    String phone, String address, String passwordHash) {
        this(name, email, phone, address, passwordHash);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public String toString() {
        return "Customer ID: " + id +
               "\nName: " + name +
               "\nEmail: " + email +
               "\nPhone: " + phone +
               "\nAddress: " + address;
    }
}
