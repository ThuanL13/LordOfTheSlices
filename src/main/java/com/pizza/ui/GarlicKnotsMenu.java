package com.pizza.ui;

import com.pizza.model.GarlicKnots;

import java.util.Scanner;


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
        int quantity = selectQuantity();
        GarlicKnots garlicKnots = new GarlicKnots(quantity);

        // Displays selection
        System.out.println();
        System.out.println("Garlic knots added!");
        System.out.println(garlicKnots.getDescription());
        System.out.println("Price: $" + garlicKnots.getPrice());
        return garlicKnots;
    }

    // Reads and validates customer quantity
    private int selectQuantity() {
        while (true) {
            System.out.print("Enter the amount of servings you'd like: ");
            try {
                int quantity = Integer.parseInt(read.nextLine().trim());

                // Quantity must be > 0
                if (quantity > 0) {
                    return quantity;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Please enter a positive whole number.");
        }
    }
}
