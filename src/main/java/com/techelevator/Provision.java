package com.techelevator;

import java.math.BigDecimal;

public class Provision {

    private String name;
    private BigDecimal price;
    private String category;

    public String getName() {
        return name;
    }
    public BigDecimal getPrice() {
        return price;
    }

    public String getMessage() {
        return "Provision";
    }

    public Provision(String name, BigDecimal price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " | " + price + " CR | " + category;
    }

}
