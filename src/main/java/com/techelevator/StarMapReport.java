package com.techelevator;

import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class StarMapReport {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM.dd.yyyy_HH.mm.ss");
    private final Map<String, Integer> purchaseMap;
    private BigDecimal purchasesTotal;

    public StarMapReport() {
        purchaseMap = new HashMap<>();
        purchasesTotal = BigDecimal.valueOf(0.00);
    }

    // adds a new Provision to a StarMapReport's purchaseMap if it does not already exists, or increments
    // its running tally of purchases if it does
        // adds that Provision's price to the StarMapReport's purchasesTotal (value of all goods sold)
    public void newPurchase(Provision provision) {
        Integer runningTally = purchaseMap.putIfAbsent(provision.getName(), 1);
        if (runningTally != null) {
            purchaseMap.put(provision.getName(), runningTally + 1);
        }
        purchasesTotal = purchasesTotal.add(provision.getPrice());
    }

    // creates a new StarMapReport file with the current timestamp in its title from the moment it is called
        // writes the purchaseMap and purchasesTotal to the file to show all sales and the total number of
        // credits the machine has made with those sales
            // credits total is formatted to 2 decimal places like USD
    public void createStarMapReport() {
        String timestamp = LocalDateTime.now().format(formatter);
        try (FileWriter writer = new FileWriter("StarMap_Report_" + timestamp + ".txt", true)) {
            for (Map.Entry entry : purchaseMap.entrySet()) {
                writer.write(entry.getKey() + "|" + entry.getValue() + "\n");
            }
            writer.write("\n");
            String formattedCreditTotal = String.format("**TOTAL CREDITS** %.2f CR", purchasesTotal);
            writer.write(formattedCreditTotal);
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the StarMap Report: " + e.getMessage());
        }
    }



}
