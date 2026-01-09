package com.techelevator;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SpaceLogger {

    private static final String SPACE_LOG_FILE = "SpaceLog.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");

    // creates a SpaceLog.txt file and appends new timestamps and transactions to it whenever called
    public static void log(String transaction) {
        try (FileWriter writer = new FileWriter(SPACE_LOG_FILE, true)) {
            String timeStamp = LocalDateTime.now().format(formatter);
            writer.write(timeStamp + " Z " + transaction + "\n");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the Space Log: " + e.getMessage());
        }
    }

}
