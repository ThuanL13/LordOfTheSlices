package com.pizza.model;

import com.pizza.pricing.PizzaPricing;

import java.math.BigDecimal;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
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
    // Stores signature pizza name
    private String signatureName;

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
    // Returns signature pizza name
    public String getSignatureName() {
        return signatureName;
    }
    // Assigns signature name to pizza
    public void setSignatureName(String signatureName) {
        this.signatureName = signatureName;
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
        // Receives current pizza and reads size, toppings, and stuffed crust selection
        return PizzaPricing.calculatePrice(this);
    }
    // Builds and returns description of pizza
    @Override
    public String getDescription() {
        // Creates Stringbuilder to build description
        StringBuilder description = new StringBuilder();
        // Adds pizza size
        description.append(size);
        // Checks whether pizz is a signature pizza
        if (signatureName != null && !signatureName.isBlank()) {
            description.append(" ").append(signatureName);
        }
        else {
            description.append(" pizza");
        }
        // Adds crust info
        description.append(", ")
                .append(crust)
                .append(" crust");
        // Adds stuffed crust info if chosen
        if (stuffedCrust) {
            description.append(", stuffed crust");
        }
        // Adds topping info if chosen
        if (!toppings.isEmpty()) {
            // Adds "toppings"
            description.append(", toppings: ");
            // Creates list to store topping description
            List<String> toppingDescriptions = toppings.entrySet()
                    .stream()
                    // Converts each topping entry to text for reading
                    .map(entry -> entry.getKey().name().replace("_", " ") +
                            " x" + entry.getValue())
                    .toList(); // Collects description to list
            // Joins topping descriptions with commas
            description.append(String.join(", ", toppingDescriptions));
        }
        // Adds sauce info if sauces exist
        if (!sauces.isEmpty()) {
            // Adds "sauces"
            description.append(", sauces: ");
            // Converts sauce enum values to text for reading, and joins with commas
            description.append(sauces.stream()
                    .map(Sauce::name)
                    .map(name -> name.replace("_", " "))
                    .sorted()
                    .collect(java.util.stream.Collectors.joining(", ")));
        }
        return description.toString();
    }
}
