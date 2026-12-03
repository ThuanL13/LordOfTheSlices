package com.pizza;

import com.pizza.ui.HomeMenu;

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
    private
}
