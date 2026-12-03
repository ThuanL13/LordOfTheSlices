package com.pizza.model;

import java.math.BigDecimal;

public class Drink implements OrderItem {
    private DrinkSize size;
    private DrinkFlavor flavor;

    // Constructor
    public Drink(DrinkFlavor flavor, DrinkSize size) {
        this.flavor = flavor;
        this.size = size;
    }
    public DrinkSize getSize() {
        return size;
    }
    // Allows drink size to be changed
    public void setSize(DrinkSize size) {
        this.size = size;
    }
    public DrinkFlavor getFlavor() {
        return flavor;
    }
    public void setFlavor(DrinkFlavor flavor) {
        this.flavor = flavor;
    }
    // Calculates and returns drink price based on size
    @Override
    public BigDecimal getPrice() {
        // Determine price using size
        return switch (size) {
            // Small - $2.00
            case SMALL -> new BigDecimal("2.00");
            // Medium - $2.50
            case MEDIUM -> new BigDecimal("2.50");
            //Large - $3.00
            case LARGE -> new BigDecimal("3.00");
        };
    }
    // Returns description of the drink
    @Override
    public String getDescription() {
        return size + " " + flavor.name().replace("_", " ");
    }
}
