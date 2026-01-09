package com.techelevator;

import java.math.BigDecimal;

public class Chip extends Provision {

    private String chipMessage = "*** Crunch Crunch, Out of this Galaxy! ***";

    public Chip(String name, BigDecimal price, String category) {
        super(name, price, category);
    }

    @Override
    public String getMessage() {
        return chipMessage;
    }

}
