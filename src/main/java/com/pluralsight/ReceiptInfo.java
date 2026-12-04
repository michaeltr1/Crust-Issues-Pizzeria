package com.pluralsight;

import java.io.IOException;
import java.io.FileWriter;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptInfo {

    public static String save(OrderDetails order) throws IOException {
        LocalDateTime now = LocalDateTime.now();
        String fileName = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
        String path = "receipts/" + fileName;

        new File("receipts").mkdirs();

        FileWriter writer = new FileWriter(path);
        writer.write("Crust Issues Pizzeria\n\n");
        writer.write(order.getOrders());
        writer.close();

        return path;
    }
}