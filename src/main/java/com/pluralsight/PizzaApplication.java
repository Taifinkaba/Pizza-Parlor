package com.pluralsight;

import com.pluralsight.enums.*;

import java.util.Scanner;

public class PizzaApplication {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Welcome to Pizza Parlor");
        Display.homeScreenLoop(myScanner);
        myScanner.close();

    }
}
