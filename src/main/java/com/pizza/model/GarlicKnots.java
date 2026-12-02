package com.pizza.model;

import java.math.BigDecimal;

public class GarlicKnots implements OrderItem{
    // Stores servings of garlic knots
    private int quantity;
    // Stores price of one serving of garlic knots
    private static final BigDecimal PRICE_PER_ORDER = new BigDecimal("1.50");

    // Constructor
    public GarlicKnots(int quantity) {
        // Stops customer from ordering 0 or - quantity
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be more than 0.");
        }
        // Stores quantity after validation
        this.quantity = quantity;
    }
    // Returns quantity ordered
    public int getQuantity() {
        return quantity;
    }
    // Allows quantity to be changed
    public void setQuantity(int quantity) {
        // Making sure new quantity is valid
        if (quantity <= 0) {
            throw new IllegalArgumentException("Amount ordered must be more than 0.");
        }
        this.quantity = quantity;
    }
    // Calculating total price for all servings
    @Override
    public BigDecimal getPrice() {
        // Multiplying price per serving by quantity
        return PRICE_PER_ORDER.multiply(BigDecimal.valueOf(quantity));
    }
    // Returns description of order
    @Override
    public String getDescription() {
        return quantity + " order(s) of Garlic Knots.";
    }
}
