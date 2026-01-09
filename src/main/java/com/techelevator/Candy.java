package com.techelevator;

import java.math.BigDecimal;

public class Candy extends Provision {

    private String candyMessage = "*** Munch Munch, Stellar! ***";

    public Candy(String name, BigDecimal price, String category) {
        super(name, price, category);
    }

    @Override
    public String getMessage() {
        return candyMessage;
    }

}
