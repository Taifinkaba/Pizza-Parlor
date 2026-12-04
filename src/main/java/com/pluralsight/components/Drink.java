package com.pluralsight.components;

import com.pluralsight.enums.DrinkFlavor;
import com.pluralsight.enums.DrinkSize;

import java.math.BigDecimal;

public class Drink extends Product {
    private static final BigDecimal SMALL_PRICE = new BigDecimal("2.00");
    private static final BigDecimal MEDIUM_PRICE = new BigDecimal("2.50");
    private static final BigDecimal LARGE_PRICE = new BigDecimal("3.00");
    private DrinkSize size;
    private DrinkFlavor flavor;

    public Drink(DrinkSize size, DrinkFlavor flavor){
        super("Drink");
        this.size = size;
        this.flavor = flavor;
    }

    public DrinkSize getSize() {
        return size;
    }

    public void setSize(DrinkSize size) {
        this.size = size;
    }

    public DrinkFlavor getFlavor() {
        return flavor;
    }

    public void setFlavor(DrinkFlavor flavor) {
        this.flavor = flavor;
    }

    @Override
    public String getDescription() {
        return getName() + " " + size + "| " + flavor + "| $" +getPrice();
    }

    @Override
    public BigDecimal getPrice() {
        return switch (size){
            case SMALL -> SMALL_PRICE;
            case MEDIUM -> MEDIUM_PRICE;
            case LARGE ->  LARGE_PRICE;
        };
    }
}
