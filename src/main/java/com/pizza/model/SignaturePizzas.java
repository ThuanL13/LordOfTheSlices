package com.pizza.model;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class SignaturePizzas {
    // Stores the information for a signature pizza recipe
    private final String name;
    private final String description;
    private final Crust crust;
    private final Sauce sauce;
    private final List<Topping> toppings;

    // Constructor
    public SignaturePizzas(String name, String description, Crust crust, Sauce sauce,
                          List<Topping> toppings) {
        this.name = name;
        this.description = description;
        this.crust = crust;
        this.sauce = sauce;

        // Prevents accidental modification of the recipe
        this.toppings = List.copyOf(toppings);
    }
    // Getters
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public Crust getCrust() {
        return crust;
    }
    public Sauce getSauce() {
        return sauce;
    }
    public List<Topping> getToppings() {
        return toppings;
    }
    // Creates new pizza using signature recipes
    public Pizza createPizza(PizzaSize size) {
        Pizza pizza = new Pizza(size, crust);
        // Assigns signature pizza name
        pizza.setSignatureName(name);
        // Adds signature sauce
        pizza.addSauce(sauce);
        // Adding 1 portion of each signature pizza's topping
        for (Topping topping : toppings) {
            pizza.addTopping(topping,1);
        }
        return pizza;
    }
    // Gives readable list of ingredients in signature pizzas
    public String getIngredients() {
        String toppingList = toppings.stream()
                .map(this::formatName)
                .collect(Collectors.joining(", "));
        return formatName(crust) + " crust, " + formatName(sauce) + " sauce, " + toppingList;
    }
    // Converting enum constants to readable names
    private String formatName(Enum<?> value) {
        return value.name().toLowerCase(Locale.ROOT).replace("_", " ");
    }
}
