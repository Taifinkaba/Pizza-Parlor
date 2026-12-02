package com.pluralsight;

import com.pluralsight.enums.CrustType;
import com.pluralsight.enums.PizzaSize;
import com.pluralsight.enums.SauceType;
import com.pluralsight.enums.SideType;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Pizza extends Product{
    // prices
    private static final BigDecimal PIZZA_PERSONAL_PRICE = new BigDecimal("8.50");
    private static final BigDecimal PIZZA_MEDIUM_PRICE = new BigDecimal("12.00");
    private static final BigDecimal PIZZA_LARGE_PRICE = new BigDecimal("16.50");

    // variables
    private PizzaSize size;
    private CrustType crust;
    private boolean stuffedCrust;

    // array list
    private ArrayList<Topping> toppings;
    private ArrayList<SauceType> sauces;
    private ArrayList<SideType> sides;

    // constructor
    public Pizza(PizzaSize size, CrustType crust, boolean stuffedCrust){
        super("Pizza");

        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;

        toppings = new ArrayList<>();
        sauces = new ArrayList<>();
        sides = new ArrayList<>();
    }

    // getters and setters

    // pizza size
    public PizzaSize getSize() {
        return size;
    }

    public void setSize(PizzaSize size) {
        this.size = size;
    }

    // crust
    public CrustType getCrust() {
        return crust;
    }

    public void setCrust(CrustType crust) {
        this.crust = crust;
    }

    // stuffed crust
    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    // toppings
    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    // sauces
    public ArrayList<SauceType> getSauces() {
        return sauces;
    }

    public void setSauces(ArrayList<SauceType> sauces) {
        this.sauces = sauces;
    }

    // sides
    public ArrayList<SideType> getSides() {
        return sides;
    }

    public void setSides(ArrayList<SideType> sides) {
        this.sides = sides;
    }

    // add toppings
    // add sauces
    // add sides
    // override getPrice
    // override getDescription
}
