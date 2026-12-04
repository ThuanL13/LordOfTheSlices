package com.pizza.util;
import java.util.Scanner;

public class InputValidator {
    // Prevents unnecessary creation of utility objects
    private InputValidator() {
    }
    // Reads and validates numeric customer input
    public static int readNumber(Scanner read, String prompt, int min, int max) {
        while(true) {
            System.out.println(prompt);
            try {
                // Converts customer input into integer
                int number = Integer.parseInt(read.nextLine().trim());
                // Checks whether number is in range
                if (number >= min && number <= max) {
                    return number;
                }
            }
            catch (NumberFormatException e) {
            }
            // Invalid input will display below message
            System.out.println("Invalid Choice. Please try again.");
        }
    }
}