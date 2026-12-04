package com.pizza.ui;
import java.util.Locale;
import java.util.Scanner;
import com.pizza.util.OrderFormatter;

public class HomeMenu {
    private final Scanner read;

    public HomeMenu(Scanner read) {
        this.read = read;
    }

    // Displays home menu and returns selections
    public String showMenu() {
        // Creates reusable menu separator
        String doubleLine = "=".repeat(OrderFormatter.WIDTH);
        while (true) {
            // Displays home menu header
            System.out.println();
            System.out.println(doubleLine);
            System.out.println("       LORD OF THE SLICES");
            System.out.println("           HOME MENU");
            System.out.println(doubleLine);

            // Displays available home menu options
            System.out.println("N) New Order");
            System.out.println("X) Exit");

            // Reads user choice and trims extra spacing
            String choice = read.nextLine().trim().toUpperCase(Locale.ROOT);
            // Returns valid menu selections
            switch (choice) {
                case "N", "X" -> {
                    return choice;
                }
                // Explains valid choices if there was incorrect input
                default -> System.out.println("Invalid choice. Please enter N or X.");
            }
        }
    }
}
