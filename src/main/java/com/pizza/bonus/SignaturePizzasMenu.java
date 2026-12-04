package com.pizza.bonus;
import com.pizza.model.SignaturePizzas;
import com.pizza.model.Pizza;
import com.pizza.model.PizzaSize;
import com.pizza.ui.PizzaMenu;
import com.pizza.util.InputValidator;

import com.pizza.model.Topping;
import com.pizza.model.Sauce;
import java.util.ArrayList;
import java.util.Locale;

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
        // Displays every signature pizza
        for (int i = 0; i < recipes.size(); i++) {
            SignaturePizzas recipe = recipes.get(i);

            // Displays pizza name
            System.out.println();
            System.out.println((i + 1) + ") " + recipe.getName());
            // Displays description
            System.out.println(" " + recipe.getDescription());
            // Displays ingredients in signature pizzas
            System.out.println(" Ingredients: " + recipe.getIngredients());
        }
        System.out.println();
        System.out.println("0) Return to Order menu");
        // Using shared numeric input validation
        int choice = InputValidator.readNumber(read, "Choose a signature pizza: ",
                0, recipes.size());
        // Returns to order menu without creating a pizza
        if (choice == 0) {
            return null;
        }
        // Retrieves selected recipe
        SignaturePizzas selectedRecipe = recipes.get(choice - 1);
        System.out.println();
        System.out.println("You selected: " + selectedRecipe.getName());
        // Reuses existing size selection
        PizzaSize size = pizzaMenu.selectSize();
        // Creates new pizza using chosen recipe
        Pizza pizza = selectedRecipe.createPizza(size);

        // Displays original recipe and starting price
        System.out.println();
        System.out.println("Included ingredients: ");
        System.out.println(selectedRecipe.getIngredients());
        System.out.println("Starting Price: $" + pizza.getPrice());

        // Allows customer to customize the pizza further
        System.out.println();
        System.out.println("Customize your signature pizza.");
        System.out.println("Select 0 when done removing or adding ingredients.");
        removeToppings(pizza);
        removeSauces(pizza);
        // Allows additional customization
        pizzaMenu.customizePizza(pizza);

        // Displays completed signature pizza
        System.out.println();
        System.out.println("Signature pizza completed!");
        System.out.println(pizza.getDescription());
        System.out.println("Price: $" + pizza.getPrice());
        return pizza;
    }
    // Allows to remove toppings
    private void removeToppings(Pizza pizza) {
        while (!pizza.getToppings().isEmpty()) {
            // Creates list of toppings currently on pizza
            List<Topping> toppings = new ArrayList<>(pizza.getToppings().keySet());
            System.out.println("\nRemove any unwanted toppings: ");
            // Displays only toppings currently on pizza
            for (int i = 0; i < toppings.size(); i++) {
                Topping topping = toppings.get(i);
                System.out.println((i + 1) +") " + formatName(topping) +
                        " x" + pizza.getToppings().get(topping));
            }
            System.out.println("0) Done");
            // Using shared numeric input validation
            int choice = InputValidator.readNumber(read,
                    "Choose a topping to remove: ", 0, toppings.size());
            // Stops removing toppings
            if (choice == 0) {
                return;
            }
            // Retrieves selected topping
            Topping topping = toppings.get(choice - 1);
            // Removing topping from pizza
            pizza.removeTopping(topping);
            System.out.println(formatName(topping) + " removed.");
            // Displaying updated priced
            System.out.println("Current price: $" + pizza.getPrice());
        }
    }
    // Allows customer to remove unwanted sauces
    private void removeSauces(Pizza pizza) {
        while (!pizza.getSauces().isEmpty()) {
            // Creates list of sauces on pizza
            List<Sauce> sauces = new ArrayList<>(pizza.getSauces());
            System.out.println("\nRemove any unwanted sauces: ");
            // Displays sauces on pizza
            for (int i = 0; i < sauces.size(); i++) {
                System.out.println((i + 1) +") " + formatName(sauces.get(i)));
            }
            System.out.println("0) Done");
            // Using numeric input validation
            int choice = InputValidator.readNumber(read,
                    "Choose a sauce to remove: ", 0, sauces.size());
            // Stops removing sauces
            if (choice == 0) {
                return;
            }
            // Retrieves and removes chosen sauces
            Sauce sauce = sauces.get(choice - 1);
            pizza.removeSauce(sauce);
            System.out.println(formatName(sauce) + " removed.");
        }
    }
    // Converts enums constants to readable names
    private String formatName(Enum<?> value) {
        String name = value.name().toLowerCase(Locale.ROOT).replace("_", " ");
        return name.substring(0,1).toUpperCase(Locale.ROOT) + name.substring(1);
    }
}
