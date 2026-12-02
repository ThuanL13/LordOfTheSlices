package com.pizza.ui;

import java.util.Scanner;

public class OrderMenu {
    private final Scanner read;
    public OrderMenu(Scanner read) {
        this.read = read;
    }
    // Displays order menu
    public String orderDisplay() {
        while (true) {
            System.out.println("==============================");
            System.out.println("       LORD OF THE SLICES");
            System.out.println("           ORDER MENU");
            System.out.println("================================");
            System.out.println("A) Add Pizza");
            System.out.println("D) Add Drink");
            System.out.println("G) Add Garlic Knots");
            System.out.println("C) Checkout");
            System.out.println("X) Cancel Order");
            System.out.println("Please select an option: ");
            String choice = read.nextLine().trim().toUpperCase();

            // Switches for options
            switch (choice) {
                case "A":
                case "D":
                case "G":
                case "C":
                case "X":
                    return choice;
                default:
                    System.out.println("Invalid choice. Please retry.");
            }
        }
    }
}
