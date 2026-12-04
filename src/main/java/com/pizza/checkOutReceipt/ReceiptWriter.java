package com.pizza.checkOutReceipt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    // Stores location of receipts directory
    private final Path receiptDirectory;
    // Constructors
    // Default constructor for the main application
    public ReceiptWriter() {
        this(Path.of("receipts"));
    }
    // Overloaded constructor for custom directories
    public ReceiptWriter(Path receiptDirectory) {
        this.receiptDirectory = receiptDirectory;
    }
    // Saves receipt and returns file location
    public Path saveReceipt(Receipt receipt) throws IOException {
        // Creates receipt directory if it doesn't already exist
        Files.createDirectories(receiptDirectory);
        // filename format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        // Creates filename using receipt timestamp
        String fileName = receipt.getDateTime().format(formatter) + ".txt";
        // Combines directory and file name
        Path filePath = receiptDirectory.resolve(fileName);
        // Writes receipt to .txt file
        Files.writeString(filePath, receipt.generateReceipt(), StandardOpenOption.CREATE_NEW);
        return filePath;
    }
}
