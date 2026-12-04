package com.pizza.bonus;
import com.pizza.model.SignaturePizzas;
import com.pizza.model.Pizza;
import com.pizza.model.PizzaSize;
import com.pizza.ui.PizzaMenu;
import com.pizza.util.InputValidator;

import java.util.List;
import java.util.Scanner;
public class SignaturePizzasMenu {
    private final Scanner read;
    // Stores loaded signature pizza recipes
    private final List<SignaturePizzas> recipes;
    // Reuses existing pizza menu methods
    private final PizzaMenu pizzaMenu;
    // Constructor
    public SignaturePizzasMenu(Scanner read, List<SignaturePizzas> recipes) {
        this.read = read;
        this.recipes = List.copyOf(recipes);
        this.pizzaMenu = new PizzaMenu(read);
    }
    // Displays signature pizzas and returns selected pizza
    public Pizza signaturePizzasDisplay() {
        System.out.println();
        System.out.println("================================");
        System.out.println("       LORD OF THE SLICES");
        System.out.println("         SIGNATURE PIZZAS");
        System.out.println("================================");
        // Checks if signature pizzas are available
        if (recipes.isEmpty()) {
            System.out.println("Signature pizzas are currently unavailable.");
            return null;
        }

    }
}
