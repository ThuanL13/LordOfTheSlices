package com.pizza.checkOutReceipt;

import com.pizza.model.Order;
import com.pizza.model.Drink;
import com.pizza.model.DrinkSize;
import com.pizza.model.DrinkFlavor;
import com.pizza.model.GarlicKnots;

import org.junit.jupiter.api.Test;

import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class CheckoutMenuTest {
    // Tests for order containing only a drink
    @Test
    void drinkOnlyConfirmOrder() {
        Order order = new Order();
        order.addItem(new Drink(DrinkFlavor.ORANGE_CREAM_SODA, DrinkSize.LARGE));
        Scanner read = new Scanner("C\n");
        CheckoutMenu menu = new CheckoutMenu(read);
        assertTrue(menu.checkoutDisplay(order));
    }
    // Testing for cancelling checkout without losing order
    @Test
    void cancelCheckoutNotLosingOrder() {
        Order order = new Order();
        order.addItem(new GarlicKnots(2));
        Scanner read = new Scanner("X\n");
        CheckoutMenu menu = new CheckoutMenu(read);
        assertFalse(menu.checkoutDisplay(order));
        //Verifying order was saved
        assertEquals(1, order.getItems().size());
    }
    // Preventing checkout with empty order
    @Test
    void emptyOrder() {
        Order order = new Order();
        Scanner read = new Scanner("");
        CheckoutMenu menu = new CheckoutMenu(read);
        assertFalse(menu.checkoutDisplay(order));
    }
    // Invalid input followed by valid confirmation
    @Test
    void invalidCheckoutInput() {
        Order order = new Order();
        order.addItem(new GarlicKnots(2));
        Scanner read = new Scanner("Z\nhello\nc\n");
        CheckoutMenu menu = new CheckoutMenu(read);
        assertTrue(menu.checkoutDisplay(order));
    }
    // Confirming an order containing only garlic knots
    @Test
    void garlicKnotsOnly() {
        Order order = new Order();
        order.addItem(new GarlicKnots(33));
        Scanner read = new Scanner("C\n");
        CheckoutMenu menu = new CheckoutMenu(read);
        assertTrue(menu.checkoutDisplay(order));
    }
}