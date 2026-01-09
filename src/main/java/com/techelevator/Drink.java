package com.techelevator;

import java.math.BigDecimal;

public class Drink extends Provision {

    private String drinkMessage = "*** Glug Glug, Zero-G Sip! ***";

    public Drink(String name, BigDecimal price, String category) {
        super(name, price, category);
    }

    @Override
    public String getMessage() {
        return drinkMessage;
    }

}
