package com.pizza.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    @Test
    void newOrderShouldBeEmpty() {
        Order order = new Order();
        assertTrue(order.isEmpty());
    }
    @Test
    void addItemsShouldUpdateSubtotal() {
        Order order = new Order();
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, Crust.THIN);
        Drink drink = new Drink(DrinkFlavor.COLA, DrinkSize.LARGE);
        GarlicKnots knots = new GarlicKnots(2);
        order.addItem(pizza);
        order.addItem(drink);
        order.addItem(knots);

        assertEquals(0, new BigDecimal(18.00).compareTo(order.getSubtotal()));
        assertFalse(order.isEmpty());
    }
    @Test
    void removingItemShouldUpdateSubtotal() {
        Order order = new Order();
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, Crust.THIN);
        Drink drink = new Drink(DrinkFlavor.COLA, DrinkSize.LARGE);
        order.addItem(pizza);
        order.addItem(drink);
        // Removing drink
        boolean removed = order.removeItem(drink);

        assertTrue(removed);
        assertEquals(0, new BigDecimal("12.00").compareTo(order.getSubtotal()));
    }
    @Test
    void removingMissingItemsShouldReturnFalse() {
        Order order = new Order();
        Drink drink = new Drink(DrinkFlavor.LEMONADE, DrinkSize.SMALL);
        order.addItem(drink);
        boolean removed = order.removeItem(new GarlicKnots(1));
        assertFalse(removed);
    }
    @Test
    void removingAllItemsShouldEmptyOrder() {
        Order order = new Order();
        Drink drink = new Drink(DrinkFlavor.ICED_TEA, DrinkSize.SMALL);
        order.addItem(drink);
        order.removeItem(drink);
        assertTrue(order.isEmpty());
    }
    @Test
    void AddingNullItemShouldThrowException() {
        Order order = new Order();
        assertThrows(IllegalArgumentException.class, () -> order.addItem(null));
    }
}