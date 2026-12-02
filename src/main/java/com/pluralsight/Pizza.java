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

    // add toppings - not using .contain because 2 parameters exist
    public void addTopping(Topping topping) {
        for (Topping t : toppings){
            if (t.getType() == topping.getType()){
                System.out.println("Topping Already Added!");
                return;
            }
        }
        toppings.add(topping);
    }

    // add sauces - could also use .contain
    public void addSauce(SauceType sauce) {
        for (SauceType s : sauces){
            if (s == sauce){
                System.out.println("Sauce Already Added!");
                return;
            }
        }
        sauces.add(sauce);
    }

    // add sides - could also use .contain
    public void addSide(SideType side) {
        for (SideType s : sides){
            if (s == side){
                System.out.println("Side Already Added!");
                return;
            }
        }
        sides.add(side);
    }

    // override getPrice

    @Override
    public BigDecimal getPrice() {
        // variable
        BigDecimal price = BigDecimal.ZERO;

        // base price
        switch (size){
            case PERSONAL -> price = PIZZA_PERSONAL_PRICE;
            case MEDIUM -> price = PIZZA_MEDIUM_PRICE;
            case LARGE -> price = PIZZA_LARGE_PRICE;
            default -> System.out.println("That's Not A Size, Try Again!");
        }

        // add topping price
        for(Topping t : toppings){
            price = price.add(t.getPrice(size));
        }

        return price;
    }

    // override getDescription

    @Override
    public String getDescription() {
        String description = getName() + " " + size + " | " + crust;
        description += "\nStuffed Crust: " + stuffedCrust;

        // toppings
        description += "\nToppings: ";
        for(Topping t : toppings){
            description += "\n " + t.getDescription();
        }

        // sauces
        description += "\nSauces: ";
        for(SauceType s : sauces){
            description += "\n " + s;
        }

        // sides
        description += "\nSides: ";
        for(SideType s : sides){
            description += "\n " + s;
        }

        // pizza price
        description += "\nPrices: $" + getPrice();

        // return it combined
        return description;
    }
}
