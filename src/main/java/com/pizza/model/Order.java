package com.pizza.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    // Stores all items in order
    // Each item has to implement OrderItem
    private final List<OrderItem> items = new ArrayList<>();
    // Adds item to order
    public void addItem(OrderItem item) {
        // Prevents null from being added as an order item
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }
        // Adds item to list
        items.add(item);
    }
    // Removes an item from order
    // Returns true if item was removed or false if not found
    public boolean removeItem(OrderItem item) {
        return items.remove(item);
    }
    // Returns read-only copy of order
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(new ArrayList<>(items));
    }
    // Checks whether the order currently has no items
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Calculates the subtotal by adding prices
    public BigDecimal getSubtotal() {
        // Start running total at 0
        BigDecimal subTotal = BigDecimal.ZERO;
        // Adds each item price to running total
        for (OrderItem item : items) {
            subTotal = subTotal.add(item.getPrice());
        }
        return subTotal;
    }
    // Returns readable description of every item in order
    public String getDescription() {
        // Order with no items described as empty
        if (items.isEmpty()) {
            return "Order is empty";
        }
        // Builds description 1 item at a time
        StringBuilder description = new StringBuilder();
        // Adds each item description and price on own line
        for (OrderItem item : items) {
            description.append(item.getDescription())
                    .append(" - $")
                    .append(item.getPrice())
                    .append(System.lineSeparator());
        }
        // Adds subtotal at end
        description.append("Subtotal: $")
                .append(getSubtotal());
        return description.toString(); // Returns complete order
    }
}
