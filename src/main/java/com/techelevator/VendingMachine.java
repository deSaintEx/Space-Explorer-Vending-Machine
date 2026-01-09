package com.techelevator;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.*;

class VendingMachine {

    // vending machine components (properties and constructor)
    private final Display commandConsole = new Display();
    File supplyManifestFile = new File("supply_manifest.csv");
    protected Map<String, ProvisionSlot> supplyManifestSlotMap = SupplyManifest.loadSupplyManifestToSlotMap(supplyManifestFile);
    protected MoneyChanger coinSlot = new MoneyChanger();
    protected SpaceLogger spaceLogger = new SpaceLogger();
    protected StarMapReport starMapReport = new StarMapReport();
    protected BigDecimal availableCredits = BigDecimal.valueOf(2.00);

    VendingMachine() throws FileNotFoundException {
    }


    // vending machine methods and calls to its Display screen (called commandConsole)


    // startup message, main menu, and menu selection prompts
    public void startup() {
        commandConsole.displayStartupMessage();
    }
    public void mainMenu() {
        commandConsole.displayMainMenu();
    }
    public int promptMenuSelection() {
        return commandConsole.promptForMenuSelection("Please select an option: ");
    }
    public String promptSlotCode() throws FileNotFoundException {
        return commandConsole.promptForSlotCode("Please enter a Slot Code to select a Provision: ");
    }
    public void anythingElse() {
        commandConsole.displayMessage("What else would you like to do?");
        System.out.println();
    }
    public void invalidMainMenuSelection() {
        commandConsole.displayInvalidMainMenuSelection();
    }
    public void invalidPurchaseSelection() {
        commandConsole.displayInvalidPurchaseSelection();
    }


    // main menu options:

    // (1) view supply manifest
    public void viewSupplyManifest() throws FileNotFoundException {
        commandConsole.displaySupplyManifestAsInventory(supplyManifestSlotMap);
    }
    // (2) initiate purchase
    public void purchaseMenu() {
        commandConsole.displayAvailableCredits(availableCredits);
        commandConsole.displayPurchaseMenu();
    }
    // (3) exit
    public void goodbyeMessage() {
        commandConsole.displayGoodbyeMessage();
    }
    // (4 - hidden) generate starmap report
    public void generateStarMapReport() {
        starMapReport.createStarMapReport();
    }
    public void starMapReportMessage() {
        System.out.println();
        commandConsole.displayMessage("(StarMap Report now available in the 'target' folder.)");
    }


    // purchase menu options:

    // (1) upload credits
        // adds credits entered by the user to the current available credits
        // logs the transaction to the spacelog
        // redirects the user back to the purchase menu
    public void uploadCredits() {
        System.out.println();
        int creditsToAdd = commandConsole.promptForCreditAmount("How many Credits would you like to add? ");
        BigDecimal creditsComvertedToBigDecimal = BigDecimal.valueOf(creditsToAdd);
        availableCredits = availableCredits.add(creditsComvertedToBigDecimal);
        String transaction = "FEED CREDITS: " + creditsToAdd + " CR " + availableCredits + " CR";
        SpaceLogger.log(transaction);
        System.out.println();
        commandConsole.displayMessage("Credits successfully uploaded.");
        commandConsole.displayMessage("Returning to Purchase Menu.");
    }
    // (2) select provision
        // prints out each full provision slot from the supply manifest including the added stock numbers
    public void provisionsMenu() throws FileNotFoundException {
        System.out.println();
        commandConsole.displayProvisionsBanner();
        for (Map.Entry<String, ProvisionSlot> slot : supplyManifestSlotMap.entrySet()) {
            String slotID = slot.getKey();
            int stock = slot.getValue().getStockNumber();
            String stockDisplay;
            if (stock == 0) {
                stockDisplay = "SOLD OUT";
            } else {
                stockDisplay = String.valueOf(stock);
            }
            System.out.println(slot.getValue());
        }
        System.out.println();
    }
    // takes in the slot ID selected by the user
        // if the provision is not sold out and there are enough available credits, the price of the provision
        // is subtracted from the available credits, its stock is decreased by 1, the item is dispensed, and
        // the transaction is logged to the spacelog.txt file and added to the purchases to be listed on the
        // starmap report file
            // displays the category-specific message to the user for whichever provision they purchased
    public boolean purchaseProvision(String slotID) throws FileNotFoundException {
        slotID = slotID.toUpperCase();
        if (!supplyManifestSlotMap.containsKey(slotID)) {
            commandConsole.displayMessage("Invalid Slot Code. Please try again");
            return false;
        }
        ProvisionSlot slot = supplyManifestSlotMap.get(slotID);
        if (slot.getStockNumber() == 0) {
            System.out.println();
            commandConsole.displayMessage("SOLD OUT");
            return false;
        }
        Provision provision = slot.getProvision();
        BigDecimal price = provision.getPrice();
        if (availableCredits.compareTo(price) < 0) {
            System.out.println();
            commandConsole.displayMessage("Sorry, you have insufficient Credits.");
            commandConsole.displayMessage("Please upload more Credits or select another Provision.");
            return false;
        }
        availableCredits = availableCredits.subtract(price);
        slot.decreaseStock();
        System.out.println();
        commandConsole.displayMessage("Dispensing your ~" + provision.getName() + "~");
        commandConsole.displayMessage("Remaining Credits: " + availableCredits + " CR");
        String transaction = "DISPENSE " + slot.getSlotID() + " " + provision.getName() + " " + provision.getPrice() + " CR " + availableCredits + " CR";
        SpaceLogger.log(transaction);
        starMapReport.newPurchase(provision);
        commandConsole.displayMessage(provision.getMessage());

        return true;
    }
    // (3) complete transaction
        // dispenses available credits to the user in the form of change and logs the transaction to the
        // space log
            // redirects the user back to the main menu
    public void dispenseChange() {
        String transaction = "RETURN CHANGE: " + availableCredits + " CR 0.00 CR";
        SpaceLogger.log(transaction);
        commandConsole.displayChangeInCoins(coinSlot.makeChange(availableCredits));
        availableCredits = BigDecimal.valueOf(0.00);
        commandConsole.displayMessage("Returning to Main Menu.");
        System.out.println();
    }

}
