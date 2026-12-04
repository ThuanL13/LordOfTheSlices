package com.pizza.util;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;

class InputValidatorTest {
    // Testing for valid numeric input from customer
    @Test
    void validNumber() {
        Scanner read = new Scanner("2\n");
        int result = InputValidator.readNumber(read, "Choose an option: ", 1,3);
        assertEquals(2,result);
    }
    // Rejecting non-numeric input
    @Test
    void invalidNumber() {
        Scanner read= new Scanner("hello\n2\n");
        int result = InputValidator.readNumber(read, "Choose an option: ", 1,3);
        assertEquals(2,result);
    }
    // Rejecting numbers outside allowed range
    @Test
    void outOfRangeNumbers() {
        Scanner read = new Scanner("0\n5\n3\n");
        int results = InputValidator.readNumber(read, "Choose an option: ", 1, 3);
        assertEquals(3, results);
    }
    // Rejecting decimal input
    @Test
    void decimalInput() {
        Scanner read = new Scanner("2.5\n2\n");
        int results = InputValidator.readNumber(read,"Choose an option: ", 1,3);
        assertEquals(2, results);
    }
    // Testing positive quantities
    @Test
    void positiveQuantities() {
        Scanner read = new Scanner("-1\n0\n4\n");
        int result = InputValidator.readNumber(read, "Enter quantity: ", 1, Integer.MAX_VALUE);
        assertEquals(4, result);
    }
}