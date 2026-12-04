package com.pluralsight.components;

import com.pluralsight.enums.PizzaSize;
import com.pluralsight.enums.ToppingCategory;
import com.pluralsight.enums.ToppingType;

import java.math.BigDecimal;

public class Topping {
    // prices
    // meat
    private static final BigDecimal MEAT_PERSONAL_PRICE = new BigDecimal("1.00");
    private static final BigDecimal MEAT_MEDIUM_PRICE = new BigDecimal("2.00");
    private static final BigDecimal MEAT_LARGE_PRICE = new BigDecimal("3.00");

    // extra meat
    private static final BigDecimal EXTRA_MEAT_PERSONAL_PRICE = new BigDecimal("0.50");
    private static final BigDecimal EXTRA_MEAT_MEDIUM_PRICE = new BigDecimal("1.00");
    private static final BigDecimal EXTRA_MEAT_LARGE_PRICE = new BigDecimal("1.50");

    // cheese
    private static final BigDecimal CHEESE_PERSONAL_PRICE = new BigDecimal("0.75");
    private static final BigDecimal CHEESE_MEDIUM_PRICE = new BigDecimal("1.50");
    private static final BigDecimal CHEESE_LARGE_PRICE = new BigDecimal("2.25");

    // extra cheese
    private static final BigDecimal EXTRA_CHEESE_PERSONAL_PRICE = new BigDecimal("0.30");
    private static final BigDecimal EXTRA_CHEESE_MEDIUM_PRICE = new BigDecimal("0.60");
    private static final BigDecimal EXTRA_CHEESE_LARGE_PRICE = new BigDecimal("0.90");

    // variables
    private ToppingType type;
    private boolean extra;

    public Topping(ToppingType type, boolean extra){
        this.type = type;
        this.extra = extra;
    }

    public ToppingType getType() {
        return type;
    }

    public ToppingCategory getCategory(){
        return type.getCategory();
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    public String getDescription(){
        if (extra) return type + " (Add-On)";
        return type.toString();
    }

    public BigDecimal getPrice(PizzaSize size){
        // variables
        BigDecimal price = BigDecimal.ZERO;
        BigDecimal extraPrice = BigDecimal.ZERO;

        // switch case for each option
        switch (getCategory()){
            // regular price
            case REGULAR -> {
                price = BigDecimal.ZERO;
                extraPrice = BigDecimal.ZERO;
            }

            // meat price
            case MEAT -> {
                switch (size){
                    case PERSONAL ->{
                        price = MEAT_PERSONAL_PRICE;
                        extraPrice = EXTRA_MEAT_PERSONAL_PRICE;
                    }
                    case MEDIUM ->{
                        price = MEAT_MEDIUM_PRICE;
                        extraPrice = EXTRA_MEAT_MEDIUM_PRICE;
                    }
                    case LARGE ->{
                        price = MEAT_LARGE_PRICE;
                        extraPrice = EXTRA_MEAT_LARGE_PRICE;
                    }
                    default -> System.out.println("Invalid Size, try again!");
                }
            }

            // cheese price
            case CHEESE -> {
                switch (size){
                    case PERSONAL ->{
                        price = CHEESE_PERSONAL_PRICE;
                        extraPrice = EXTRA_CHEESE_PERSONAL_PRICE;
                    }
                    case MEDIUM ->{
                        price = CHEESE_MEDIUM_PRICE;
                        extraPrice = EXTRA_CHEESE_MEDIUM_PRICE;
                    }
                    case LARGE ->{
                        price = CHEESE_LARGE_PRICE;
                        extraPrice = EXTRA_CHEESE_LARGE_PRICE;
                    }
                    default -> System.out.println("Invalid Size, try again!");

                }
            }

            default -> System.out.println("Invalid Category, try again!");

        }

        // add extra price
        if(extra) price = price.add(extraPrice);

        return price;
    }
}
