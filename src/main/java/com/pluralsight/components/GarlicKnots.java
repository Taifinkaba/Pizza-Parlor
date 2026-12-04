package com.pluralsight.components;

import java.math.BigDecimal;

public class GarlicKnots extends Product {
    private int quantity;
    private static final BigDecimal UNIT_PRICE = new BigDecimal("1.50");

    public GarlicKnots(int quantity) {
        super("Garlic Knots");
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String getDescription() {
        return getName() + " " + quantity + "| $" +getPrice();
    }

    @Override
    public BigDecimal getPrice() {
        return UNIT_PRICE.multiply(BigDecimal.valueOf(quantity));
    }
}
