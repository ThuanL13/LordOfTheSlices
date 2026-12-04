package com.pizza.ui;

import com.pizza.model.Drink;
import com.pizza.model.DrinkFlavor;
import com.pizza.model.DrinkSize;

import java.util.Locale;
import java.util.Scanner;
import com.pizza.util.InputValidator;
import com.pizza.util.OrderFormatter;

public class DrinkMenu {
    private final Scanner read;

    public DrinkMenu(Scanner read) {
        this.read = read;
    }

    // Builds custom drink
    public Drink drinkDisplay() {
        // Creates reusable menu separator
        String doubleLine = "=".repeat(OrderFormatter.WIDTH);

        // Displays drink menu header
        System.out.println();
        System.out.println(doubleLine);
        System.out.println("       LORD OF THE SLICES");
        System.out.println("           DRINK MENU");
        System.out.println(doubleLine);

        // Customer selects drink size and flavor
        DrinkSize size = selectSize();
        DrinkFlavor flavor = selectFlavor();

        // Creates the drink
        Drink drink = new Drink(flavor, size);
        // Displays completed drink selection
        System.out.println();
        System.out.println(doubleLine);
        System.out.println("Drink completed!");
        System.out.println(doubleLine);

        // Displays wrapped drink description
        System.out.print(OrderFormatter.wrapText(drink.getDescription()));
        System.out.println();

        // Displays aligned drink price
        System.out.print(OrderFormatter.formatPrice("Price:", drink.getPrice()));
        System.out.println(doubleLine);

        return drink;
    }
    // Allows customer to choose drink size
    private DrinkSize selectSize() {
        System.out.println("\nChoose a drink size: ");
        System.out.println("1) Small - $2.00");
        System.out.println("2) Medium - $2.50");
        System.out.println("3) Large - $3.00");

        int choice = InputValidator.readNumber(read,"Choose an option: ", 1, 3);

        return switch (choice) {
            case 1 -> DrinkSize.SMALL;
            case 2 -> DrinkSize.MEDIUM;
            case 3 -> DrinkSize.LARGE;
            default -> throw new IllegalStateException(
                    "Unavailable size: " + choice);
        };
    }
    // Allows customer to choose drink flavor
    private DrinkFlavor selectFlavor() {
        // Stores all drink flavors in array
        DrinkFlavor[] flavors = DrinkFlavor.values();
        System.out.println("\nChoose a drink flavor: ");
        //Displaying all flavors
        for (int i = 0; i < flavors.length; i++) {
            System.out.println((i + 1) + ") " + formatName(flavors[i]));
        }
        int choice = InputValidator.readNumber(read,"Choose an option: ", 1, flavors.length);
        // Converts menu selection to an array index
        return flavors[choice - 1];
    }
    // Converts enum names to readable menu
    private String formatName(Enum<?> value) {
        String name = value.name().toLowerCase(Locale.ROOT).replace("_", " ");
        return name.substring(0,1).toUpperCase(Locale.ROOT) + name.substring(1);
    }
}
