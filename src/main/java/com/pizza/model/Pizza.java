package com.pizza.model;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

public class Pizza implements OrderItem{
    // Stores selected pizza size
    private PizzaSize size;
    // Stores selected crust type
    private Crust crust;
    // Stores each topping and portions
    private Map<Topping, Integer> toppings;
    // Stores sauces selected
    private EnumSet<Sauce> sauces;
    // Stores whether stuffed crust was chosen
    private boolean stuffedCrust;

    // Constructor
    public Pizza(PizzaSize size, Crust crust) {
        this.size = size;
        this.crust = crust;
        // Creates an empty map for toppings and quantities
        this.toppings = new EnumMap<>(Topping.class);
        // Creates an empty set for selected sauces
        this.sauces = EnumSet.noneOf(Sauce.class);
        this.stuffedCrust = false; // Does not have stuffed crust by default
    }
    // Returns pizza size
    public PizzaSize getSize() {
        return size;
    }
    // Changes pizza size
    public void  setSize(PizzaSize size) {
        this.size = size;
    }
    // Returns crust type
    public Crust getCrust() {
        return crust;
    }
    // Changes crust type
    public void setCrust(Crust crust) {
        this.crust = crust;
    }
    // Returns whether pizza has stuffed crust
    public boolean hasStuffedCrust() {
        return stuffedCrust;
    }
    // Allows to turn stuffed crust on or off
    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }
    // Returns toppings and quantities
    public Map<Topping, Integer> getToppings() {
        return toppings;
    }
    // Returns selected sauces
    public EnumSet<Sauce> getSauces() {
        return sauces;
    }
    // Adds topping to pizza
    public void addToppings(Topping topping) {
        // Adds one portion of selected topping
        // If it already exists, increases its quantity by 1
        toppings.merge(topping, 1, Integer::sum);
    }
    // Adds specified amount of topping
    public void addTopping(Topping topping, int quantity) {
        // Prevents invalid quantities from being added
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }
        // Adds requested quantity to existing
        toppings.merge(topping, quantity, Integer::sum);
    }
    // Removes topping from pizza
    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }
    // Adds sauce
    public void addSauce(Sauce sauce) {
        // Adds the sauce to set, which prevents same sauce from being added twice
        sauces.add(sauce);
    }
    // Removes sauce
    public void removeSauce(Sauce sauce) {
        sauces.remove(sauce);
    }
    // Calculates and returns current price of pizza
    @Override
    public BigDecimal getPrice() {
        // Stores base price depending on size
        BigDecimal price = switch (size) {
            // Personal - $8.50
            case PERSONAL -> new BigDecimal("8.50");
            // Medium - $12.00
            case MEDIUM ->  new BigDecimal("12.00");
            // Large - $16.50
            case LARGE -> new BigDecimal("16.50");
        };
        // Adds $1.00 if stuffed crust was chosen
        if (stuffedCrust) {
            price = price.add(new BigDecimal("1.00"));
        }
        return price;
    }
    // Builds and returns description of pizza
    @Override
    public String getDescription() {

    }
}
