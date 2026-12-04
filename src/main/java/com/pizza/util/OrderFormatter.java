package com.pizza.util;
import com.pizza.model.Order;
import com.pizza.model.OrderItem;
import com.pizza.model.Pizza;
import com.pizza.model.Topping;
import com.pizza.model.Sauce;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.Locale;

public final class OrderFormatter {
    // Sets the standard width for checkout and receipts
    public static final int WIDTH = 32;

    // Prevents unnecessary creation of utility objects
    private OrderFormatter() {}
    // Formats all items in the customer's order
    public static String formatItems(Order order) {
        StringBuilder summary = new StringBuilder();
        for (OrderItem item : order.getItems()) {
            // Uses special formatting for pizzas
            if (item instanceof Pizza pizza) {formatPizza(summary, pizza);
            }
            else {
                appendWrapped(summary, item.getDescription());
            }
            // Displays aligned item price
            summary.append("\n");
            summary.append(formatPrice("Price:", item.getPrice()));
            // Separates individual order items
            summary.append("-".repeat(WIDTH)).append("\n");
        }
        return summary.toString();
    }
    // Formats pizza information
    private static void formatPizza(StringBuilder summary, Pizza pizza) {
        // Displays signature name if available
        if (pizza.getSignatureName() != null && !pizza.getSignatureName().isBlank()) {
            appendWrapped(summary, pizza.getSize() + " " + pizza.getSignatureName());
        }
        else {
            summary.append(pizza.getSize()).append(" pizza\n");
        }
        // Displays crust type
        summary.append(pizza.getCrust()).append(" crust\n");

        // Displays stuffed crust if selected
        if (pizza.hasStuffedCrust()) {
            summary.append("Stuffed crust\n");
        }
        // Displays toppings on separate lines
        if (!pizza.getToppings().isEmpty()) {
            summary.append("\nToppings:\n");
            for (Map.Entry<Topping, Integer> entry : pizza.getToppings().entrySet()) {
                summary.append("  ").append(entry.getKey().name().replace("_", " "))
                        .append(" x")
                        .append(entry.getValue())
                        .append("\n");
            }
        }
        // Displays sauces on separate lines
        if (!pizza.getSauces().isEmpty()) {
            summary.append("\nSauces:\n");
            for (Sauce sauce : pizza.getSauces()) {
                summary.append("  ")
                        .append(sauce.name().replace("_", " "))
                        .append("\n");
            }
        }
    }
    // Wraps text to fit within the standard width
    private static void appendWrapped(
            StringBuilder summary, String text) {
        // Separates text into individual words
        String[] words = text.trim().split("\\s+");
        int lineLength = 0;
        for (String word : words) {
            // Starts a new line if the next word will not fit
            if (lineLength > 0 && lineLength + word.length() + 1 > WIDTH) {
                summary.append("\n");
                lineLength = 0;
            }
            // Adds spaces between words
            if (lineLength > 0) {
                summary.append(" ");
                lineLength++;
            }
            // Adds word and updates line length
            summary.append(word);
            lineLength += word.length();
        }
        summary.append("\n");
    }
    // Aligns price labels and dollar amounts
    public static String formatPrice(String label, BigDecimal price) {
        int priceWidth = 12;
        int labelWidth = WIDTH - priceWidth;
        // Formats price to two decimal places
        String amount = "$" + price.setScale(2, RoundingMode.HALF_UP).toPlainString();
        // Left-aligns label and right-aligns price
        return String.format(Locale.US, "%-" + labelWidth + "s%" + priceWidth + "s\n", label, amount);
    }
    // Returns wrapped text for displaying in console menus
    public static String wrapText(String text) {
        // Creates a StringBuilder to store wrapped text
        StringBuilder summary = new StringBuilder();
        // Reuses existing word-wrapping logic
        appendWrapped(summary, text);
        // Returns the formatted text
        return summary.toString();
    }
}
