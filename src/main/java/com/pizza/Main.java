package com.pizza;

import com.pizza.model.Order;
import com.pizza.ui.*;
import com.pizza.checkOutReceipt.Receipt;
import com.pizza.checkOutReceipt.ReceiptWriter;
import com.pizza.checkOutReceipt.CheckoutMenu;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import com.pizza.bonus.SignaturePizzasLoader;
import com.pizza.bonus.SignaturePizzasMenu;
import com.pizza.model.SignaturePizzas;
import com.pizza.model.Pizza;
import com.pizza.util.OrderFormatter;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Creates one shared scanner
        Scanner read = new Scanner(System.in);
        //Creates signature pizza loader
        SignaturePizzasLoader loader = new SignaturePizzasLoader();
        //Stores signature pizza recipes in memory
        List<SignaturePizzas> recipes;
        try {
            // Loads recipe file at start
            recipes = loader.loadRecipes();
        }
        catch (IOException e) {
            System.out.println("Unable to load signature pizzas.");
            // Displays wrapped error message
            System.out.print(OrderFormatter.wrapText("Error: " + e.getMessage()));
            // Allows continued running without signature pizzas
            recipes = List.of();
        }
        // Creates home menu
        HomeMenu homeMenu = new HomeMenu(read);
        // Controls whether the app is running
        boolean running = true;

        while (running) {
            // Displays home menu and receives customer choice
            String choice = homeMenu.showMenu();
            switch (choice) {
                // Starts new order
                case "N" -> handleOrder(read, recipes);
                // Exits the application
                case "X" -> running = false;
            }
        }
        // Displays farewell message
        System.out.println();
        System.out.println("=".repeat(OrderFormatter.WIDTH));
        System.out.println("     Thank you for visiting");
        System.out.println("       Lord of the Slices!");
        System.out.println("=".repeat(OrderFormatter.WIDTH));
        // Closes Scanner when application exits
        read.close();
    }

    // Handles the customer's current order
    private static void handleOrder(Scanner read, List<SignaturePizzas> recipes) {
        Order order = new Order();
        // Creates menu using shared scanner
        OrderMenu orderMenu =  new OrderMenu(read);
        PizzaMenu pizzaMenu = new PizzaMenu(read);
        DrinkMenu drinkMenu = new DrinkMenu(read);
        GarlicKnotsMenu garlicKnotsMenu = new GarlicKnotsMenu(read);
        // Signature Pizzas menu
        SignaturePizzasMenu signaturePizzasMenu = new SignaturePizzasMenu(read, recipes);
        // Initialized checkout and receipt writer
        CheckoutMenu checkoutMenu = new CheckoutMenu(read);
        ReceiptWriter receiptWriter = new ReceiptWriter();
        // Controls whether current order is active
        boolean ordering = true;
        while (ordering) {
            String choice = orderMenu.orderDisplay();

            switch (choice) {
                // Creates and adds customized pizza
                case "A" -> order.addItem(pizzaMenu.pizzaDisplay());
                // Adds signature pizza
                case "S" -> {
                    Pizza pizza = signaturePizzasMenu.signaturePizzasDisplay();
                    // Prevents adding nothing to order
                    if (pizza != null) {
                        order.addItem(pizza);
                    }
                }
                // Creates and adds drink
                case "D" -> order.addItem(drinkMenu.drinkDisplay());
                // Creates and adds garlic knots
                case "G" -> order.addItem(garlicKnotsMenu.garlicKnotsDisplay());
                // Displays checkout summary and receipts
                case "C" -> {
                    // Checks if customer confirms
                    if (checkoutMenu.checkoutDisplay(order)) {
                        // Creates receipt for current order
                        Receipt receipt = new Receipt(order);
                        try {
                            // Saving receipt
                            Path receiptPath = receiptWriter.saveReceipt(receipt);
                            // Displays order confirmation
                            String doubleLine = "=".repeat(OrderFormatter.WIDTH);

                            System.out.println();
                            System.out.println(doubleLine);
                            System.out.println("        ORDER CONFIRMED");
                            System.out.println(doubleLine);

                            System.out.println("Your order is confirmed!");
                            System.out.println("Receipt saved!");

                            // Displays receipt's file location
                            System.out.println();
                            System.out.println("Receipt location:");
                            System.out.println(receiptPath.toAbsolutePath());

                            // Displays thank-you message
                            System.out.println();
                            System.out.println("    Thank you for your order");
                            System.out.println("      from Lord of the Slices!");
                            System.out.println(doubleLine);

                            // Ends order and returns to menu
                            ordering = false;
                        }
                        catch (IOException e) {
                            // Handling errors for saving receipts
                            System.out.println("Unable to save receipt.");
                            // Displays wrapped error message
                            System.out.print(OrderFormatter.wrapText("Error: " + e.getMessage()));
                            System.out.println("Your order has been preserved.");
                            System.out.println("Please try to check out again.");
                        }
                    }
                }
                // Cancels current order
                case "X" -> {
                    System.out.println("Order cancelled.");
                    ordering = false;
                }
            }
        }
    }
}