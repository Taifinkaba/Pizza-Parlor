package com.pluralsight;

import com.pluralsight.components.*;
import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    @Test
    void testSaveReceipt() {
        // arrange
        TotalOrder order = new TotalOrder();

        Drink drink1 = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);
        Drink drink2 = new Drink(DrinkSize.LARGE, DrinkFlavor.COCA_COLA);
        GarlicKnots garlicKnots = new GarlicKnots(2);

        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        pizza.addTopping(new Topping(ToppingType.PEPPERONI, true));
        pizza.addTopping(new Topping(ToppingType.MOZZARELLA, false));
        pizza.addTopping(new Topping(ToppingType.ONIONS, false));

        pizza.addSauce(SauceType.MARINARA);
        pizza.addSide(SideType.RED_PEPPER);

        order.addDrink(drink1);
        order.addDrink(drink2);
        order.addGarlicKnots(garlicKnots);
        order.addPizza(pizza);

        // act
        boolean receiptSaved = Receipt.saveReceipt(order);

        // assert
        assertTrue(receiptSaved);
    }

    @Test
    void testSaveEmptyReceipt() {
        // arrange
        TotalOrder order = new TotalOrder();

        // act
        boolean receiptSaved = Receipt.saveReceipt(order);

        // assert
        assertFalse(receiptSaved);
    }
}