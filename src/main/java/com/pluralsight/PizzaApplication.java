package com.pluralsight;

import com.pluralsight.enums.PizzaSize;
import com.pluralsight.enums.ToppingType;

import java.util.Scanner;

public class PizzaApplication {
    public static void main(String[] args) {
//        Scanner myScanner = new Scanner(System.in);
//        System.out.println("Welcome to Pizza Parlor");
//        Display.homeScreenLoop(myScanner);
//        myScanner.close();

        // testing topping type
        ToppingType topping = ToppingType.PEPPERONI;

        System.out.println(topping);
        System.out.println(topping.getCategory());
        System.out.println("-------------------------------");

        // testing topping class
        Topping pepperoni = new Topping(ToppingType.PEPPERONI, false);
        Topping mozzarella = new Topping(ToppingType.MOZZARELLA, false);
        Topping onions = new Topping(ToppingType.ONIONS, false);

        System.out.println(pepperoni.getDescription());
        System.out.println(pepperoni.getPrice(PizzaSize.MEDIUM));

        System.out.println(mozzarella.getDescription());
        System.out.println(mozzarella.getPrice(PizzaSize.MEDIUM));

        System.out.println(onions.getDescription());
        System.out.println(onions.getPrice(PizzaSize.MEDIUM));
        System.out.println("-------------------------------");

    }
}
