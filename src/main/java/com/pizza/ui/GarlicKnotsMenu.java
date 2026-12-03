package com.pizza.ui;

import com.pizza.model.GarlicKnots;
import java.util.Scanner;

import com.pizza.util.InputValidator;

public class GarlicKnotsMenu {
    private final Scanner read;

    public GarlicKnotsMenu(Scanner read) {
        this.read = read;
    }

    // Building Garlic Knots order
    public GarlicKnots garlicKnotsDisplay() {
        System.out.println();
        System.out.println("================================");
        System.out.println("       LORD OF THE SLICES");
        System.out.println("         GARLIC KNOTS");
        System.out.println("================================");
        System.out.println("\nGarlic knots: $1.50 per serving");

        // Customer selects the amount of servings they want
        int quantity = InputValidator.readNumber(read, "Enter the amount of servings you'd like",
                1, Integer.MAX_VALUE);
        // Creates garlic knots using inputted quantity
        GarlicKnots garlicKnots = new GarlicKnots(quantity);

        // Displays selection
        System.out.println();
        System.out.println("Garlic knots added!");
        System.out.println(garlicKnots.getDescription());
        System.out.println("Price: $" + garlicKnots.getPrice());
        return garlicKnots;
    }
}
