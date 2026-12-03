package com.pluralsight;

import com.pluralsight.enums.*;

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

        // test pizza class
        // pizza
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // base price
        System.out.println("Base Price: $" + pizza.getPrice());

        // add toppings
        pizza.addTopping(new Topping(ToppingType.PEPPERONI, true));
        pizza.addTopping(new Topping(ToppingType.MOZZARELLA, false));
        pizza.addTopping(new Topping(ToppingType.ONIONS, false));

        // add sauces
        pizza.addSauce(SauceType.MARINARA);

        // add sides
        pizza.addSide(SideType.RED_PEPPER);

        // test description and price
        System.out.println(pizza.getDescription());
        System.out.println("-------------------------------");

        // test empty order
        TotalOrder order = new TotalOrder();

        System.out.println("Has Products: " + order.hasProducts());
        System.out.println("Order Total: $" + order.getTotal());
        System.out.println("-------------------------------");

        // test add drinks
        Drink drink1 = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);
        Drink drink2 = new Drink(DrinkSize.LARGE, DrinkFlavor.COCA_COLA);

        order.addDrink(drink1);
        System.out.println("Order Total: $" + order.getTotal());

        order.addDrink(drink2);
        System.out.println("Order Total: $" + order.getTotal());
        System.out.println("-------------------------------");

        // test add garlic knot
        GarlicKnots garlicKnots = new GarlicKnots(2);

        order.addGarlicKnots(garlicKnots);

        System.out.println("Order Total: $" + order.getTotal());
        System.out.println("-------------------------------");

        // test add pizza
        order.addPizza(pizza);

        System.out.println("Order Total: $" + order.getTotal());
        System.out.println("-------------------------------");

        // test order description
        System.out.println(order.getDescription());
        System.out.println("-------------------------------");

        // test receipt
        Receipt.saveReceipt(order);

        System.out.println("-------------------------------");

        // test cancel order
        System.out.println("Has Products: " + order.hasProducts());

        order.cancelOrder();

        System.out.println("Has Products: " + order.hasProducts());
        System.out.println("Order Total: $" + order.getTotal());
        System.out.println("-------------------------------");

    }
}
