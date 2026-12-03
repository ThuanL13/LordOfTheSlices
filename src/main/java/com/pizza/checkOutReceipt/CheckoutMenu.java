package com.pizza.checkOutReceipt;

import com.pizza.model.Order;

import java.util.Locale;
import java.util.Scanner;

public class CheckoutMenu {
    private final Scanner read;
    public CheckoutMenu(Scanner read) {
        this.read = read;
    }

    // Displays order and confirmation
    public boolean checkoutDisplay(Order order) {
        // Preventing checkout if order is empty
        if (order.isEmpty()) {
            System.out.println("Your order is empty.");
            System.out.println("Please add a food or drink to checkout.");
            return false;
        }
        System.out.println();
        System.out.println("================================");
        System.out.println("       LORD OF THE SLICES");
        System.out.println("            CHECKOUT");
        System.out.println("================================");
        // Displays all items in the order
        System.out.println(order.getDescription());
        // Displays the order subtotal
        System.out.println("--------------------------------");
        System.out.println("Subtotal: $" + order.getSubtotal());
        System.out.println("--------------------------------");

        // Allows customer to confirm or cancel checkout
        while (true) {
            System.out.println();
            System.out.println("C) Confirm Order");
            System.out.println("X) Cancel Checkout");
            System.out.print("Choose an option: ");
            String choice = read.nextLine().trim().toUpperCase(Locale.ROOT);

            switch (choice) {
                case "C" -> {return true;} // Confirm
                case "X" -> {return false;} // Cancel
                default -> System.out.println("Invalid choice. Please enter C or X.");
            }
        }
    }
}