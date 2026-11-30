package com.pluralsight;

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
    public static void orderScreen() {
        System.out.println("""
                ================================
                         ORDER SCREEN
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

        boolean run = true;

        while (run) {

            // order screen options
            orderScreen();

            // user input
            System.out.println("Enter your choice: ");
            String input = myScanner.nextLine().trim();

            switch (input) {

                case "1" -> System.out.println("Add Pizza");
                case "2" -> System.out.println("Add Drink");
                case "3" -> System.out.println("Add Garlic Knots");
                case "4" -> System.out.println("Checkout");
                case "0" -> {
                    System.out.println("Order canceled!");
                    run = false;
                }
                default -> System.out.println("Invalid option, try again!");
            }
        }
    }






}
