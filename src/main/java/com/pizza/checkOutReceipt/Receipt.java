package com.pizza.checkOutReceipt;

import com.pizza.model.Order;
import com.pizza.util.OrderFormatter;

import java.util.Locale;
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
        StringBuilder receipt = new StringBuilder();

        // Formats the date and time for the customer
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a", Locale.US);

        // Creates reusable separators
        String doubleLine = "=".repeat(OrderFormatter.WIDTH);
        String singleLine = "-".repeat(OrderFormatter.WIDTH);

        // Receipt header
        receipt.append(doubleLine).append("\n");
        receipt.append("       LORD OF THE SLICES\n");
        receipt.append("        CUSTOMER RECEIPT\n");
        receipt.append(doubleLine).append("\n");

        // Adds the date and time
        receipt.append("Date: ").append(dateTime.format(formatter)).append("\n");
        receipt.append(singleLine).append("\n");
        // Uses shared order formatting
        receipt.append(OrderFormatter.formatItems(order));

        // Adds the total cost of the order
        receipt.append(OrderFormatter.formatPrice("Total:", order.getSubtotal()));
        // Receipt footer
        receipt.append(doubleLine).append("\n");
        receipt.append("\n");
        receipt.append("     Thank you for visiting\n");
        receipt.append("       Lord of the Slices!\n");
        receipt.append("\n");

        return receipt.toString();
    }
}
