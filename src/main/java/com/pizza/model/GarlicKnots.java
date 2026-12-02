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
}
