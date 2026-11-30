package com.pizza.model;

public enum Topping {
    // Premium meat toppings
    PEPPERONI(true, false),
    SAUSAGE(true, false),
    HAM(true,false),
    BACON(true,false),
    CHICKEN(true, false),
    MEATBALL(true, false),

    // Premium Cheeses
    MOZZARELLA(false, true),
    PARMESAN(false, true),
    RICOTTA(false, true),
    GOAT_CHEESE(false, true),
    FETA(false, true),

    // Regular Toppings
    ONIONS(false, false),
    MUSHROOMS(false, false),
    BELL_PEPPERS(false, false),
    OLIVES(false, false),
    TOMATOES(false, false),
    SPINACH(false, false),
    BASIL(false, false),
    PINEAPPLE(false, false),
    ANCHOVIES(false, false);

    // Stores if topping is meat
    private final boolean meat;
    // Whether topping is a cheese
    private final boolean cheese;

    // Constructor
    Topping(boolean meat, boolean cheese) {
        this.meat = meat;
        this.cheese = cheese;
    }
    // Returns true if topping is meat
    public boolean isMeat() {
        return meat;
    }
    // Returns true if topping is cheese
    public boolean isCheese() {
        return cheese;
    }
    // Returns true if topping is premium (meats and cheeses)
    public boolean isPremium() {
        return meat || cheese;
    }
}
