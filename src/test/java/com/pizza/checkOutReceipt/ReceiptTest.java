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
import java.util.Date;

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
    void testGenerateReceipt() {
        Order order = createSampleOrder();
        Receipt receipt = new Receipt(order);
        String contents = receipt.generateReceipt();
        System.out.println(contents);
        assertTrue(contents.contains("LORD OF THE SLICES"),
                "Missing restaurant name");
        assertTrue(contents.contains("CUSTOMER RECEIPT"),
                "Missing receipt header");
        assertTrue(contents.contains("Date: "),
                "Missing receipt date");
        assertTrue(contents.contains("LARGE ICED TEA"),
                "Incorrect drink description");
        assertTrue(contents.contains("Total: $6.00"),
                "Incorrect order total");
        assertTrue(contents.contains(
                        "Thank you for visiting Lord of the Slices!"),
                "Missing thank you message");
    }
    // Tests timestamp on receipt
    @Test
    void receiptDateTime() {
        Receipt receipt = new Receipt(createSampleOrder());
        assertNotNull(receipt.getDateTime());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");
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
}