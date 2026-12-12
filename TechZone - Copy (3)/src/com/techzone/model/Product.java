package com.techzone.model;

import java.math.BigDecimal;

public class Product {

    private int id;
    private String name;
    private String description;
    private String category;
    private String productType;
    private BigDecimal price;
    private int quantity;

    public Product(String name, String description,
                   String category, String productType,
                   BigDecimal price, int quantity) {

        this.name = name;
        this.description = description;
        this.category = category;
        this.productType = productType;
        this.price = price;
        this.quantity = quantity;
    }

    public Product(int id, String name, String description,
                   String category, String productType,
                   BigDecimal price, int quantity) {

        this(name, description, category, productType, price, quantity);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getProductType() {
        return productType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               "\nName: " + name +
               "\nDescription: " + description +
               "\nCategory: " + category +
               "\nType: " + productType +
               "\nPrice: KSh " + price +
               "\nQuantity: " + quantity +
               "\n----------------------------";
    }
}