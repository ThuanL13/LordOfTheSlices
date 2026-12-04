package com.pizza.ui;
import com.pizza.model.Pizza;
import com.pizza.model.PizzaSize;
import com.pizza.model.Crust;
import com.pizza.model.Sauce;
import com.pizza.model.Topping;
import java.util.Scanner;
import java.util.Locale;
import com.pizza.util.InputValidator;
import com.pizza.util.OrderFormatter;

public class PizzaMenu {
    private final Scanner read;
    public PizzaMenu(Scanner read) {
        this.read = read;
    }
    // Builds customized pizza
    public Pizza pizzaDisplay() {
        // Creates reusable menu separator
        String doubleLine = "=".repeat(OrderFormatter.WIDTH);

// Displays custom pizza header
        System.out.println();
        System.out.println(doubleLine);
        System.out.println("       LORD OF THE SLICES");
        System.out.println("          CUSTOM PIZZA");
        System.out.println(doubleLine);

        // Select pizza size
        PizzaSize size = selectSize();
        // Select crust
        Crust crust = selectOption("Choose a crust:", Crust.values(), false);

        // Creates the pizza using selected crust and size
        Pizza pizza = new Pizza(size, crust);
        // Customize pizza w/ reusable method
        customizePizza(pizza);
        // Displays the completed pizza
        System.out.println();
        System.out.println(doubleLine);
        System.out.println("Pizza completed!");
        System.out.println(doubleLine);

        // Displays wrapped pizza description
        System.out.print(OrderFormatter.wrapText(pizza.getDescription()));
        System.out.println();

        // Displays aligned pizza price
        System.out.print(OrderFormatter.formatPrice("Price:", pizza.getPrice()));

        System.out.println(doubleLine);

        return pizza;
    }
    // Having customers choose pizza size
    public PizzaSize selectSize() {
        System.out.println("\nChoose a pizza size");
        System.out.println("1) Personal (8\") - $8.50");
        System.out.println("2) Medium (12\") - $12.00");
        System.out.println("3) Large (16\") - $16.50");
        int choice = InputValidator.readNumber(read,"Choose an option: ", 1,3);
        return switch (choice) {
            case 1 -> PizzaSize.PERSONAL;
            case 2 -> PizzaSize.MEDIUM;
            case 3 -> PizzaSize.LARGE;
            default -> throw new IllegalStateException("Unavailable Size: " + choice);
        };
    }
    // Allowing for multiple sauces to be added
    private void selectSauces(Pizza pizza) {
        while (true) {
            Sauce sauce = selectOption("Choose a sauce:", Sauce.values(), true);
            // Null means none selected
            if (sauce == null) {
                break;
            }
            pizza.addSauce(sauce);
            System.out.println(formatName(sauce) + " added.");
        }
    }
    // Allows multiple toppings and quantities
    private void selectToppings(Pizza pizza) {
        while (true) {
            Topping topping = selectOption("Choose a topping:", Topping.values(), true);
            // Exits when the customer selects done
            if (topping == null) {
                break;
            }
            // Asks how many portions customer wants
            int quantity = InputValidator.readNumber(read,"Enter number of portions: ",
                    1, Integer.MAX_VALUE);
            // Add the selected quantity to the pizza
            pizza.addTopping(topping, quantity);
            // Displays wrapped topping confirmation
            System.out.print(OrderFormatter.wrapText(quantity +
                    " portions of " + formatName(topping) + " added."));

            // Displays aligned current price
            System.out.print(OrderFormatter.formatPrice("Current price:", pizza.getPrice()));
        }
    }
    // Reusable method for choosing enum values
    private <T extends Enum<T>> T selectOption(String title, T[] options, boolean allowDone) {
        System.out.println();
        System.out.println(title);
        // Displays each available enum value
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + formatName(options[i]));
        }
        // Some menus would allow customer to finish selecting
        if (allowDone) {
            System.out.println("0) Done");
        }
        int choice = InputValidator.readNumber(read,"Choose an option: ", allowDone ? 0 : 1, options.length);
        if (choice == 0) {
            return null;
        }
        // Arrays start index at 0
        return options[choice - 1];
    }
    // reads and validates yes or no input
    private boolean readYesOrNo(String prompt) {
        while (true) {
            System.out.println(prompt + " (Y/N): ");
            String choice = read.nextLine().trim().toUpperCase(Locale.ROOT);
            if (choice.equals("Y")) {
                return true;
            }
            if (choice.equals("N")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }
    // Converts enum names into readable menu labels
    private String formatName(Enum<?> value) {
        String name = value.name().toLowerCase(Locale.ROOT).replace("_", " ");
        return name.substring(0,1).toUpperCase(Locale.ROOT) + name.substring(1);
    }
    // Allows customization of any pizza
    public void customizePizza(Pizza pizza) {
        // Asks customer if they want stuffed crust
        pizza.setStuffedCrust(readYesOrNo("Add stuffed crust for $1.00"));
        // Allows additional sauces
        selectSauces(pizza);
        // Allows additional toppings
        selectToppings(pizza);
    }
}
