package com.pluralsight;

import com.pluralsight.enums.*;

import java.util.Scanner;

public class Display {
    public static void homeScreen() {
        System.out.println("""
                ================================
                          PIZZA PARLOR
                ================================
                1) New Order
                0) Exit
                """);

    }

    // home screen loop
    public static void homeScreenLoop(Scanner myScanner) {
        boolean run = true;

        while(run){
            homeScreen();

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            switch (input){
                case "1" -> orderScreenLoop(myScanner);
                case "0" -> {
                    System.out.println("Thank you for visiting! Waddle On!");
                    run = false;
                }
                default -> System.out.println("Invalid option, try again!");
            }
        }

    }

    // display order screen option
    public static void orderScreen(TotalOrder order) {
        System.out.println("""
                ================================
                         ORDER SCREEN
                ================================
                """);

        // display current order
        if(order.hasProducts()){
            System.out.println(order.getDescription());
        } else {
            System.out.println("Your order is empty!");
        }

        System.out.println("""
                ================================
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) Checkout
                0) Cancel Order
                """);
    }

    // order screen loop
    public static void orderScreenLoop(Scanner myScanner) {
        TotalOrder order = new TotalOrder();
        boolean run = true;

        while (run) {

            // order screen options
            orderScreen(order);

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            switch (input) {
                case "1" -> addPizza(myScanner, order);
                case "2" -> addDrink(myScanner, order);
                case "3" -> addGarlicKnots(myScanner, order);
                case "4" -> System.out.println("Checkout");
                case "0" -> {
                    order.cancelOrder();
                    System.out.println("Order canceled!");
                    run = false;
                }
                default -> System.out.println("Invalid option, try again!");
            }
        }
    }

    // display pizza size screen
    public static void pizzaSizeScreen() {
        System.out.println("""
            ================================
                       PIZZA SIZE
            ================================
            1) Personal 8" - $8.50
            2) Medium 12"  - $12.00
            3) Large 16"   - $16.50
            0) Cancel
            """);
    }

    // select pizza size
    public static PizzaSize selectPizzaSize(Scanner myScanner) {

        while (true) {
            pizzaSizeScreen();

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            PizzaSize size = switch (input) {
                case "1" -> PizzaSize.PERSONAL;
                case "2" -> PizzaSize.MEDIUM;
                case "3" -> PizzaSize.LARGE;
                default -> null;
            };

            // cancel
            if (input.equals("0")) return null;

            // check size
            if (size != null) return size;

            System.out.println("Invalid size, try again!");
        }
    }

    // display pizza crust screen
    public static void pizzaCrustScreen() {
        System.out.println("""
            ================================
                       PIZZA CRUST
            ================================
            1) Thin
            2) Regular
            3) Thick
            4) Cauliflower
            0) Cancel
            """);
    }

    // select pizza crust
    public static CrustType selectPizzaCrust(Scanner myScanner) {

        while (true) {
            pizzaCrustScreen();

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            CrustType crust = switch (input) {
                case "1" -> CrustType.THIN;
                case "2" -> CrustType.REGULAR;
                case "3" -> CrustType.THICK;
                case "4" -> CrustType.CAULIFLOWER;
                default -> null;
            };

            // cancel
            if (input.equals("0")) return null;

            // check crust
            if (crust != null) return crust;

            System.out.println("Invalid crust, try again!");
        }
    }

    // display stuffed crust screen
    public static void stuffedCrustScreen() {
        System.out.println("""
            ================================
                      STUFFED CRUST
            ================================
            1) Yes
            0) No
            """);
    }

    // select stuffed crust
    public static boolean selectStuffedCrust(Scanner myScanner) {

        while (true) {
            stuffedCrustScreen();

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            // check selection
            if (input.equals("1")) return true;
            if (input.equals("0")) return false;

            System.out.println("Invalid option, try again!");
        }
    }

    // add pizza
    public static void addPizza(Scanner myScanner, TotalOrder order) {

        // select pizza size
        PizzaSize size = selectPizzaSize(myScanner);

        // cancel
        if (size == null) return;

        // select pizza crust
        CrustType crust = selectPizzaCrust(myScanner);

        // cancel
        if (crust == null) return;

        // select stuffed crust
        boolean stuffedCrust = selectStuffedCrust(myScanner);

        // create pizza
        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        // add toppings
        // add sauces
        // add sides

        // add pizza to order
        order.addPizza(pizza);

        System.out.println("Pizza Added!");
    }

    // display garlic knots screen
    public static void garlicKnotsScreen() {
        System.out.println("""
                ================================
                         GARLIC KNOTS
                ================================
                Garlic Knots: $1.50 each
                
                Enter quantity:
                0) Cancel
                """);

    }

    // add garlic knots
    public static void addGarlicKnots(Scanner myScanner, TotalOrder order) {
        boolean run = true;

        while (run) {
            garlicKnotsScreen();

            // validate user input
            if (!myScanner.hasNextInt()) {
                System.out.println("Invalid quantity, try again!");
                myScanner.nextLine();
                continue;
            }

            // user input
            int quantity = myScanner.nextInt();
            myScanner.nextLine();

            // cancel
            if (quantity == 0) return;

            // validate quantity
            if (quantity < 0) {
                System.out.println("Invalid quantity, try again!");
                continue;
            }

            // create garlic knots
            GarlicKnots garlicKnots = new GarlicKnots(quantity);

            // add garlic knots to order
            order.addGarlicKnots(garlicKnots);

            System.out.println("Garlic Knots Added!");

            run = false;
        }
    }

    // display drink size screen
    public static void drinkSizeScreen() {
        System.out.println("""
            ================================
                       DRINK SIZE
            ================================
            1) Small  - $2.00
            2) Medium - $2.50
            3) Large  - $3.00
            0) Cancel
            """);
    }

    // select drink size
    public static DrinkSize selectDrinkSize(Scanner myScanner) {

        while (true) {
            drinkSizeScreen();

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            DrinkSize size = switch (input) {
                case "1" -> DrinkSize.SMALL;
                case "2" -> DrinkSize.MEDIUM;
                case "3" -> DrinkSize.LARGE;
                default -> null;
            };

            // cancel
            if (input.equals("0")) return null;

            // check size
            if (size != null) return size;

            System.out.println("Invalid size, try again!");
        }
    }

    // display drink flavor screen
    public static void drinkFlavorScreen() {
        System.out.println("""
            ================================
                      DRINK FLAVOR
            ================================
            1) Coca-Cola
            2) Pepsi
            3) Sprite
            4) Fanta
            5) Water
            6) Lemonade
            0) Cancel
            """);
    }

    // select drink flavor
    public static DrinkFlavor selectDrinkFlavor(Scanner myScanner) {

        while (true) {
            drinkFlavorScreen();

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            DrinkFlavor flavor = switch (input) {
                case "1" -> DrinkFlavor.COCA_COLA;
                case "2" -> DrinkFlavor.PEPSI;
                case "3" -> DrinkFlavor.SPRITE;
                case "4" -> DrinkFlavor.FANTA;
                case "5" -> DrinkFlavor.WATER;
                case "6" -> DrinkFlavor.LEMONADE;
                default -> null;
            };

            // cancel
            if (input.equals("0")) return null;

            // check flavor
            if (flavor != null) return flavor;

            System.out.println("Invalid flavor, try again!");
        }
    }

    // add drink
    public static void addDrink(Scanner myScanner, TotalOrder order) {

        // select drink size
        DrinkSize size = selectDrinkSize(myScanner);

        // cancel
        if (size == null) return;

        // select drink flavor
        DrinkFlavor flavor = selectDrinkFlavor(myScanner);

        // cancel
        if (flavor == null) return;

        // create drink
        Drink drink = new Drink(size, flavor);

        // add drink to order
        order.addDrink(drink);

        System.out.println("Drink Added!");
    }





}
