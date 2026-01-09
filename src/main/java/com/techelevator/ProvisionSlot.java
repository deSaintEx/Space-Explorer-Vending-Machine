package com.techelevator;

import java.math.BigDecimal;

public class ProvisionSlot {

    String slotID;
    Provision provision;
    int stockNumber;

    public String getSlotID() {
        return slotID;
    }
    public Provision getProvision() {
        return provision;
    }
    public int getStockNumber() {
        return stockNumber;
    }
    public void setStockNumber(int newStockNumber) {
        this.stockNumber = newStockNumber;
    }

    public ProvisionSlot(String slotID, Provision provision, int stockNumber) {
        this.slotID = slotID;
        this.provision = provision;
        this.stockNumber = stockNumber;
    }

    public void decreaseStock() {
        if (stockNumber > 0) {
            stockNumber--;
        }
    }

    @Override
    public String toString() {
        String stockDisplay;
        if (stockNumber == 0) {
            stockDisplay = "SOLD OUT";
            return slotID + " | " + provision.toString() + " | " + stockDisplay;
        } else {
            stockDisplay = String.valueOf(stockNumber);
            return slotID + " | " + provision.toString() + " | " + stockDisplay + " left in stock";
        }

    }
}
