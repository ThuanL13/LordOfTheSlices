package com.pizza;

import com.pizza.model.Order;
import com.pizza.ui.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Creates one shared scanner
        Scanner read = new Scanner(System.in);
        // Creates home menu
        HomeMenu homeMenu = new HomeMenu(read);
        // Controls whether the app is running
        boolean running = true;

        while (running) {
            // Displays home menu and receives customer choice
            String choice = homeMenu.showMenu();
            switch (choice) {
                // Starts new order
                case "N" -> handleOrder(read);
                // Exits the application
                case "X" -> running = false;
            }
        }
        System.out.println();
        System.out.println("Thank you for visiting Lord of the Slices!");
        // Closes Scanner when application exits
        read.close();
    }

    // Handles the customer's current order
    private static void handleOrder(Scanner read) {
        Order order = new Order();
        // Creates menu using shared scanner
        OrderMenu orderMenu = new OrderMenu(read);
        PizzaMenu pizzaMenu = new PizzaMenu(read);
        DrinkMenu drinkMenu = new DrinkMenu(read);
        GarlicKnotsMenu garlicKnotsMenu = new GarlicKnotsMenu(read);
        // Controls whether current order is active
        boolean ordering = true;
        while (ordering) {
            String choice = orderMenu.orderDisplay();

            switch (choice) {
                // Creates and adds customized pizza
                case "A" -> order.addItem(pizzaMenu.pizzaDisplay());
                // Creates and adds drink
                case "D" -> order.addItem(drinkMenu.drinkDisplay());
                // Creates and adds garlic knots
                case "G" -> order.addItem(garlicKnotsMenu.garlicKnotsDisplay());
                // Displays checkout summary
                case "C" -> {
                    if (order.isEmpty()) {
                        System.out.println("Your order is empty.");
                    }
                    else {System.out.println();
                        System.out.println("ORDER SUMMARY: ");
                        System.out.println(order.getDescription());
                        System.out.println("Subtotal: $" + order.getSubtotal());
                        System.out.println("Checkout is not yet implemented.");
                    }
                }
                // Cancels current order
                case "X" -> {System.out.println("Order cancelled.");
                    ordering = false;
                }
            }
        }
    }
}