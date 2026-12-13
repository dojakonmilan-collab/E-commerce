package com.techzone.model;

import java.math.BigDecimal;

public class DigitalProduct extends Product {

    public DigitalProduct(int id, String name, String description,
                          String category, BigDecimal price, int quantity) {

        super(id, name, description, category, "DIGITAL", price, quantity);
    }
}
