package com.techelevator;

import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.Map;

import static com.techelevator.VendingMachineApp.userInput;

public class Display {

    public Display() {}

    // startup message and main menu display and prompt
    public void displayStartupMessage() {
        System.out.println("******************************");
        System.out.println("****** ASTRO-MATIC 8000 ******");
        System.out.println("************ by **************");
        System.out.println("******* Umbrella Corp. *******");
        System.out.println("******************************");
        System.out.println();
    }
    public void displayMainMenu() {
        System.out.println();
        System.out.println("******************************");
        System.out.println("********* MAIN  MENU *********");
        System.out.println("******************************");
        System.out.println("(1) View Supply Manifest");
        System.out.println("(2) Initiate Purchase");
        System.out.println("(3) Exit");
        System.out.println();
    }
    public Integer promptForMenuSelection(String prompt) {
        Integer menuSelection = null;
        while (menuSelection == null) {
            System.out.print(prompt);
            try {
                menuSelection = Integer.parseInt(userInput.nextLine());
            } catch (NumberFormatException ignored) {
                System.out.println();
                displayMessage("Invalid input. Only enter numbers to proceed.");
                System.out.println();
            }
        }
        return menuSelection;
    }

    // (1) view supply manifest
        // takes in a map of slot IDs and the ProvisionSlots they represent, then displays
        // the slot ID and stock number of each Provision to show total current inventory
        // displays SOLD OUT if stock is 0
    public void displaySupplyManifestAsInventory(Map<String, ProvisionSlot> slotMap) throws FileNotFoundException {
        System.out.println();
        System.out.println("******************************");
        System.out.println("****** SUPPLY  MANIFEST ******");
        System.out.println("******** Slot | Stock ********");
        System.out.println("******************************");
        for (Map.Entry<String, ProvisionSlot> entry : slotMap.entrySet()) {
            String slotID = entry.getKey();
            int stock = entry.getValue().getStockNumber();
            String stockDisplay;
            if (stock == 0) {
                stockDisplay = "SOLD OUT";
            } else {
                stockDisplay = String.valueOf(stock);
            }
            System.out.println(slotID + " | " + stockDisplay);
        }
        System.out.println();
    }

    // (2) initiate purchase
        // purchase menu display with available credits
        // credits are formatted to 2 decimal points like USD
    public void displayAvailableCredits(BigDecimal availableCredits) {
        System.out.println();
        System.out.println("******************************");
        System.out.println("******* PURCHASE  MENU *******");
        System.out.printf("  Available Credits: %.2f CR%n", availableCredits);
        System.out.println("******************************");

    }
    public void displayPurchaseMenu() {
        System.out.println("(1) Upload Credits");
        System.out.println("(2) Select Provision");
        System.out.println("(3) Complete Purchase");
        System.out.println();
    }

    // (3) complete transaction
        // takes in a map of types of coins and their amounts to represent the remaining credits
        // after completing the transaction and displays/dispenses it as change
    public void displayChangeInCoins(Map<String, Integer> coinMap) {
        System.out.println();
        int quarters = coinMap.get("quarters");
        int dimes = coinMap.get("dimes");
        int nickels = coinMap.get("nickels");
        System.out.println("Dispensing all remaining Credits.");
        System.out.println("Please take your change: ");
        System.out.println( quarters + " quarter(s), " + dimes + " dime(s), and " + nickels + " nickel(s).");
    }

    // (1) upload credits
        // asks user how many credits to upload and returns the number if it is a valid amount
        // repeats the prompt until a valid amount is entered
    public Integer promptForCreditAmount(String prompt) {
        Integer menuSelection = null;
        while (menuSelection == null) {
            System.out.print(prompt);
            try {
                int input =  Integer.parseInt(userInput.nextLine());
                if (input > 0) {
                    menuSelection = input;
                } else {
                    System.out.println();
                    System.out.println("Invalid Credit amount.");
                    System.out.println("Please enter a positive number of Credits to upload.");
                    System.out.println();
                }
            } catch (NumberFormatException ignored) {
                System.out.println();
                System.out.println("Invalid Credit amount.");
                System.out.println("Please upload whole Credits (no decimals).");
                System.out.println();
            }
        }
        return menuSelection;
    }

    // (2) select provision
        // provisions display and slot code prompt
        // returns the user's selection if they enter a valid slot code, otherwise returns null
    public void displayProvisionsBanner() {
        System.out.println("******************************");
        System.out.println("********* PROVISIONS *********");
        System.out.println("******************************");
    }
    public String promptForSlotCode(String prompt) throws FileNotFoundException {
        System.out.print(prompt);
        String menuSelection = userInput.nextLine().toUpperCase();
        if (menuSelection.matches("[A-D][1-4]")) {
            return menuSelection;
        } else {
            System.out.println();
            displayMessage("Invalid Slot Code. Please enter A-D/1-4.");
            displayMessage("Returning to Purchase Menu.");
            return null;
        }
    }




    //Various Messages
    public void displayInvalidMainMenuSelection() {
        System.out.println();
        System.out.println("Invalid Selection. Please enter 1, 2, or 3.");
        System.out.println("Returning to Main Menu.");
    }
    public void displayInvalidPurchaseSelection() {
        System.out.println();
        System.out.println("Invalid Selection. Please enter 1, 2, or 3.");
        System.out.println("Returning to Purchase Menu.");
    }
    public void displayGoodbyeMessage() {
        System.out.println();
        System.out.println("Thank you for your space business!");
        System.out.println("* Stay safe out there, explorer! *");
    }
    public void displayMessage(String message) {
        System.out.println(message);
    }

}
