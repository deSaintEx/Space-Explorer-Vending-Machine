package com.techelevator;

import java.math.BigDecimal;

public class Gum extends Provision {

    private String gumMessage = "*** Chew Chew, Cosmic! ***";

    public Gum(String name, BigDecimal price, String category) {
        super(name, price, category);
    }

    @Override
    public String getMessage() {
        return gumMessage;
    }

}
