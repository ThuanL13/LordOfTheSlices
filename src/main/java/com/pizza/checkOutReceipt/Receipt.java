package com.pizza.checkOutReceipt;

import com.pizza.model.Order;
import com.pizza.model.OrderItem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {
    private final Order order;
    private final LocalDateTime dateTime;

    // Constructor to record order and current date/time
    public Receipt(Order order) {
        this.order = order;
        this.dateTime = LocalDateTime.now();
    }

    // Returns the date and time of the receipt
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    // Formats and returns the completed receipt
    public String generateReceipt() {
        // Used to build the receipt one section at a time
        StringBuilder receipt = new StringBuilder();
        // Formats the date and time for the customer
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
        // Receipt header
        receipt.append("================================\n");
        receipt.append("       LORD OF THE SLICES\n");
        receipt.append("         CUSTOMER RECEIPT\n");
        receipt.append("================================\n");
        // Adds the date and time
        receipt.append("Date: ")
                .append(dateTime.format(formatter))
                .append("\n");
        receipt.append("--------------------------------\n");

        // Loops through every item in the order
        for (OrderItem item : order.getItems()) {
            // Adds the item's description
            receipt.append(item.getDescription())
                    .append("\n");
            // Adds the item's price
            receipt.append("Price: $")
                    .append(item.getPrice())
                    .append("\n\n");
        }
        // Adds the total cost of the order
        receipt.append("--------------------------------\n");
        receipt.append("Total: $")
                .append(order.getSubtotal())
                .append("\n");
        receipt.append("================================\n");
        receipt.append(
                "Thank you for visiting Lord of the Slices!\n");
        // Converting StringBuilder to string
        return receipt.toString();
    }
}
