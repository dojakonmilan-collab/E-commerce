
package com.techzone.model;

import java.math.BigDecimal;

public class PhysicalProduct extends Product {

    public PhysicalProduct(int id, String name, String description,
                           String category, BigDecimal price, int quantity) {

        super(id, name, description, category, "PHYSICAL", price, quantity);
    }
}
