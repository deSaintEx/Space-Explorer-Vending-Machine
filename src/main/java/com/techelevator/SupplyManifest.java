package com.techelevator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.file.FileSystemNotFoundException;
import java.util.*;

public class SupplyManifest {

    // reads the supply manifest .csv file and splits each line into the components (here called slotParts) for
    // a ProvisionSlot, which is comprised of a slot ID, Provision, and stock number (with the Provision object
    // being comprised of the name, price, and category)
        // stock numbers are set to 5 to begin with
            // returns a map of slot IDs and the ProvisionSlots they represent
    public static Map<String, ProvisionSlot> loadSupplyManifestToSlotMap(File supplyManifestFile) throws FileNotFoundException {
        Map<String, ProvisionSlot> slotMap = new LinkedHashMap<>();
        Scanner scanner = new Scanner(supplyManifestFile);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isEmpty()) continue;

            String[] slotParts = line.split("\\|");

            String slotID = slotParts[0];
            String name = slotParts[1];
            BigDecimal price = new BigDecimal(slotParts[2]);
            String category = slotParts[3];

            Provision provision = createNewProvision(name, price, category);
            ProvisionSlot slot = new ProvisionSlot(slotID, provision, 5);

            slotMap.put(slotID, slot);

        }
        scanner.close();
        return slotMap;
    }

    // constructs new Provision objects already in the form of their category class
    public static Provision createNewProvision(String name, BigDecimal price, String category) {
        if (category.equals("Drink")) {
            return new Drink(name, price, category);
        } else if (category.equals("Chip")) {
            return new Chip(name, price, category);
        } else if (category.equals("Candy")) {
            return new Candy(name, price, category);
        } else if (category.equals("Gum")) {
            return new Gum(name, price, category);
        } else {
            throw new IllegalArgumentException(category);
        }
    }

}
