package com.pizza.checkOutReceipt;
import com.pizza.model.Order;
import com.pizza.model.Drink;
import com.pizza.model.DrinkSize;
import com.pizza.model.DrinkFlavor;
import com.pizza.model.GarlicKnots;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.FileAlreadyExistsException;
import java.time.format.DateTimeFormatter;
import com.pizza.model.Pizza;
import com.pizza.model.PizzaSize;
import com.pizza.model.Crust;
import com.pizza.model.Topping;
import com.pizza.model.Sauce;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {
    // Creating a temp directory for testing
    @TempDir
    Path tempDir;
    // Sample order to reuse
    private Order createSampleOrder() {
        Order order = new Order();
        order.addItem(new Drink(DrinkFlavor.ICED_TEA, DrinkSize.LARGE));
        order.addItem(new GarlicKnots(2));
        return order;
    }
    // Tests generated receipt
    @Test
    void generateReceipt() {
        Order order = createSampleOrder();
        Receipt receipt = new Receipt(order);
        String contents = receipt.generateReceipt();
        // Displays generated receipt
        System.out.println(contents);

        // Normalizes extra spaces and line breaks for testing
        String normalizedContents = contents.replaceAll("\\s+", " ");
        assertTrue(contents.contains("LORD OF THE SLICES"), "Missing restaurant name");
        assertTrue(contents.contains("CUSTOMER RECEIPT"), "Missing receipt header");
        assertTrue(contents.contains("Date: "), "Missing receipt date");
        assertTrue(contents.contains("LARGE ICED TEA"), "Incorrect drink description");
        assertTrue(normalizedContents.contains("Total: $6.00"), "Incorrect order total");
        assertTrue(normalizedContents.contains("Thank you for visiting Lord of the Slices!"),
                "Missing thank you message");
    }
    // Tests timestamp on receipt
    @Test
    void receiptDateTime() {
        Receipt receipt = new Receipt(createSampleOrder());
        assertNotNull(receipt.getDateTime());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a", Locale.US);
        String expectedDate = receipt.getDateTime().format(formatter);
        assertTrue(receipt.generateReceipt().contains("Date: " + expectedDate));
    }
    // Testing creating and saving receipt file
    @Test
    void saveReceipt() throws IOException {
        Receipt receipt = new Receipt(createSampleOrder());
        ReceiptWriter writer = new ReceiptWriter(tempDir);
        Path filePath = writer.saveReceipt(receipt);
        //Verifies file exists
        assertTrue(Files.isRegularFile(filePath));
        // Reads the content of saved file
        String contents = Files.readString(filePath);
        // Verifying file matches generated receipt
        assertEquals(receipt.generateReceipt(), contents);
    }
    // Tests required filename format
    @Test
    void receiptFileName() throws IOException {
        Receipt receipt = new Receipt(createSampleOrder());
        ReceiptWriter writer = new ReceiptWriter(tempDir);
        Path filePath = writer.saveReceipt(receipt);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String expectedFileName = receipt.getDateTime().format(formatter) + ".txt";
        assertEquals(expectedFileName, filePath.getFileName().toString());
    }
    // Tests creating a directory that doesn't exist
    @Test
    void createReceiptDirectory() throws IOException {
        Path receiptFolder = tempDir.resolve("receipts");
        ReceiptWriter writer = new ReceiptWriter(receiptFolder);
        Receipt receipt = new Receipt(createSampleOrder());
        assertFalse(Files.exists(receiptFolder));
        writer.saveReceipt(receipt);
        assertTrue(Files.isDirectory(receiptFolder));
    }
    // Test for preventing an existing receipt from being overwritten
    @Test
    void preventReceiptOverWrite() throws IOException {
        Receipt receipt = new Receipt(createSampleOrder());
        ReceiptWriter writer = new ReceiptWriter(tempDir);
        Path filePath = writer.saveReceipt(receipt);
        String originalContents = Files.readString(filePath);
        // Attempting to save the same receipt again
        assertThrows(FileAlreadyExistsException.class, () ->writer.saveReceipt(receipt));
        // Verifying original was preserved
        assertEquals(originalContents, Files.readString(filePath));
    }
    // Tests that receipt lines do not exceed 32 characters
    @Test
    void receiptWidth() {
        // Creates a pizza with a long signature name
        Pizza pizza = new Pizza(PizzaSize.LARGE, Crust.REGULAR);
        pizza.setSignatureName("The Fellowship of the Slice");

        // Adds toppings and sauces
        pizza.addTopping(Topping.MOZZARELLA, 1);
        pizza.addTopping(Topping.PEPPERONI, 2);
        pizza.addTopping(Topping.BELL_PEPPERS, 1);
        pizza.addSauce(Sauce.MARINARA);
        pizza.setStuffedCrust(true);

        // Creates sample order containing drinks and garlic knots
        Order order = createSampleOrder();

        // Adds signature pizza to sample order
        order.addItem(pizza);

        // Generates receipt
        Receipt receipt = new Receipt(order);
        String contents = receipt.generateReceipt();

        // Displays receipt for visual verification
        System.out.println(contents);

        // Checks every line of the receipt
        for (String line : contents.lines().toList()) {
            assertTrue(line.length() <= 32, "Receipt line is too long: " + line);
        }
        // Verifies that wrapping preserves the signature name
        assertTrue(contents.replaceAll("\\s+", " ")
                .contains("LARGE The Fellowship of the Slice"));
    }
    // Tests that prices and total are aligned correctly
    @Test
    void priceAlignment() {
        Receipt receipt = new Receipt(createSampleOrder());
        String contents = receipt.generateReceipt();

        // Retrieves the total line
        String totalLine = contents.lines().filter(line -> line.startsWith("Total:"))
                .findFirst()
                .orElseThrow();

        // Verifies the total occupies exactly 32 characters
        assertEquals(32, totalLine.length());

        // Verifies the total is correct and right-aligned
        assertTrue(totalLine.endsWith("$6.00"));

        // Retrieves all individual price lines
        var priceLines = contents.lines().filter(line -> line.startsWith("Price:")).toList();

        // Verifies both items have price lines
        assertEquals(2, priceLines.size());

        // Verifies individual prices are aligned
        for (String line : priceLines) {
            assertEquals(32, line.length());
            assertTrue(line.endsWith("$3.00"));
        }
    }
}