package com.pizza.pricing;

import com.pizza.model.Pizza;
import com.pizza.model.PizzaSize;
import com.pizza.model.Topping;

import java.math.BigDecimal;
import java.util.Map;

public final class PizzaPricing {
    private PizzaPricing() {}
    // Calculates complete price of 1 pizza
    public static BigDecimal calculatePrice(Pizza pizza) {
        //Starting with base price
        BigDecimal price = getBasePrice(pizza.getSize());
        // Ads price of each topping and portions
        for (Map.Entry<Topping, Integer> entry : pizza.getToppings().entrySet()) {
            Topping topping = entry.getKey();
            int quantity = entry.getValue();
            price = price.add(getToppingPrice(pizza.getSize(), topping, quantity));
        }
        // Adds flat $1.00 charge for stuffed crust
        if (pizza.hasStuffedCrust()) {
            price = price.add(new BigDecimal("1.00"));
        }
        return price;
    }
    // Returns base price based on pizza size
    private static BigDecimal getBasePrice(PizzaSize size) {
        return switch (size) {
            case PERSONAL -> new BigDecimal("8.50");
            case MEDIUM ->  new BigDecimal("12.00");
            case LARGE -> new BigDecimal("16.50");
        };
    }
    // Calculates price for 1 topping, including extra
    private static BigDecimal getToppingPrice(PizzaSize size, Topping topping, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Topping quantity must be greater than 0");
        }
        // Regular Toppings must be included in base price
        if (!topping.isPremium()) {
            return BigDecimal.ZERO;
        }
        // Find the first portion and extra portion prices
        BigDecimal firstPortionPrice;
        BigDecimal extraPortionPrice;
        if (topping.isMeat()) {
            switch (size) {
                case PERSONAL -> {
                    firstPortionPrice = new BigDecimal("1.00");
                    extraPortionPrice = new BigDecimal("0.50");
                }
                case MEDIUM -> {
                    firstPortionPrice = new BigDecimal("2.00");
                    extraPortionPrice = new BigDecimal("1.00");
                }
                case LARGE -> {
                    firstPortionPrice = new BigDecimal("3.00");
                    extraPortionPrice = new BigDecimal("1.50");
                }
                default -> throw new IllegalStateException("Not an available size: " + size);
            }
        }
        else {
            // Cheese topping depends on pizza size
            switch (size) {
                case PERSONAL -> {
                    firstPortionPrice = new BigDecimal("0.75");
                    extraPortionPrice = new BigDecimal("0.30");
                }
                case MEDIUM -> {
                    firstPortionPrice = new BigDecimal("1.50");
                    extraPortionPrice = new BigDecimal("0.60");
                }
                case LARGE -> {
                    firstPortionPrice = new BigDecimal("2.25");
                    extraPortionPrice = new BigDecimal("0.90");
                }
                default -> throw new IllegalStateException("Not an available size: " + size);
            }
        }
        // First portion uses initial price
        BigDecimal toppingPrice = firstPortionPrice;
        // Every portion after first uses extra pricing
        int extraPortions = quantity - 1;
        toppingPrice = toppingPrice.add(extraPortionPrice.multiply(BigDecimal.valueOf(extraPortions)));
        return toppingPrice;
    }
}
