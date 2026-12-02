package com.pizza.ui;
import java.util.Scanner;
public class HomeMenu {
    private final Scanner read;
    public HomeMenu(Scanner read) {
        this.read = read;
    }
    // Displays home menu and returns selections
    public String showMenu() {
        while (true) {
            System.out.println("================================");
            System.out.println("      LORD OF THE SLICES");
            System.out.println("================================");
            System.out.println("N) New Order");
            System.out.println("X) Exit");
            System.out.print("Please choose an option: ");
            // Reads user choice and trims extra spacing
            String choice = read.nextLine().trim();
            // Converts choice to uppercase
            choice = choice.toUpperCase();
            // Return N when the customer wants to start an order
            if (choice.equals("N")) {
                return "N";
            }
            // Return X when customer wants to exit
            if (choice.equals("X")) {
                return "X";
            }
            // Explains valid choices if there was incorrect input
            System.out.println("Invalid, Please enter N or X");
        }
    }
}
