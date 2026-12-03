package com.pluralsight;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Creates Store file for text for receipts
public class Receiptinfo {
    static final String FOLDER = "Receipts";
    //reads file and returns
   public static String grab(OrderDetails order)
            throws IOException {
        LocalDateTime now = LocalDateTime.now();

        // yyyyMMdd-HHmmss.txt 20230329-121523.txt example given on capstone
        String fileName=now.format (DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";

        Files.createDirectories(Path.of(FOLDER));
        Path path = Path.of(FOLDER, fileName);

        // Pizza Shop Name + format for
        String recieptDataStoring = "Crust Issues Pizzeria\n"
                + now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n"
                + order.getOrders();
        //Makes the file
        Files.writeString(path, recieptDataStoring);
        return path.toString();
    }
}