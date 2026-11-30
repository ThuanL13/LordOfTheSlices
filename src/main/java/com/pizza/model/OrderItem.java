package com.pizza.model;

import java.math.BigDecimal;

public interface OrderItem {
    // Returning price for every order item
    BigDecimal getPrice();
    // Returning description for every order item
    BigDecimal getDescription();
}
