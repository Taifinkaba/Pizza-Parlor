package com.pluralsight;

import com.pluralsight.components.*;
import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TotalOrderTest {

    @Test
    void testGetProducts() {
        // arrange
        TotalOrder order = new TotalOrder();
        Drink drink = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);

        // act
        order.addDrink(drink);

        // assert
        assertEquals(1, order.getProducts().size());
        assertTrue(order.getProducts().contains(drink));
    }

    @Test
    void testAddDrink() {
        // arrange
        TotalOrder order = new TotalOrder();

        Drink drink1 = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);
        Drink drink2 = new Drink(DrinkSize.LARGE, DrinkFlavor.COCA_COLA);

        // act
        order.addDrink(drink1);
        order.addDrink(drink2);

        // assert
        assertEquals(2, order.getProducts().size());
        assertTrue(order.getProducts().contains(drink1));
        assertTrue(order.getProducts().contains(drink2));
        assertEquals(0, order.getTotal().compareTo(new BigDecimal("5.50")));
    }

    @Test
    void testAddGarlicKnots() {
        // arrange
        TotalOrder order = new TotalOrder();
        GarlicKnots garlicKnots = new GarlicKnots(2);

        // act
        order.addGarlicKnots(garlicKnots);

        // assert
        assertEquals(1, order.getProducts().size());
        assertTrue(order.getProducts().contains(garlicKnots));
        assertEquals(0, order.getTotal().compareTo(new BigDecimal("3.00")));
    }

    @Test
    void testAddPizza() {
        // arrange
        TotalOrder order = new TotalOrder();

        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        pizza.addTopping(new Topping(ToppingType.PEPPERONI, true));
        pizza.addTopping(new Topping(ToppingType.MOZZARELLA, false));
        pizza.addTopping(new Topping(ToppingType.ONIONS, false));

        pizza.addSauce(SauceType.MARINARA);
        pizza.addSide(SideType.RED_PEPPER);

        // act
        order.addPizza(pizza);

        // assert
        assertEquals(1, order.getProducts().size());
        assertTrue(order.getProducts().contains(pizza));
        assertEquals(0, order.getTotal().compareTo(new BigDecimal("16.50")));
    }

    @Test
    void testHasProducts() {
        // arrange
        TotalOrder order = new TotalOrder();
        Drink drink = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);

        // act
        order.addDrink(drink);

        // assert
        assertTrue(order.hasProducts());
    }

    @Test
    void testEmptyOrder() {
        // arrange
        TotalOrder order = new TotalOrder();

        // act
        boolean hasProducts = order.hasProducts();
        BigDecimal total = order.getTotal();

        // assert
        assertFalse(hasProducts);
        assertEquals(0, total.compareTo(BigDecimal.ZERO));
    }

    @Test
    void testCancelOrder() {
        // arrange
        TotalOrder order = new TotalOrder();

        order.addDrink(new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE));
        order.addGarlicKnots(new GarlicKnots(2));

        // act
        order.cancelOrder();

        // assert
        assertFalse(order.hasProducts());
        assertEquals(0, order.getProducts().size());
        assertEquals(0, order.getTotal().compareTo(BigDecimal.ZERO));
    }

    @Test
    void testGetTotal() {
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

        // act
        order.addDrink(drink1);
        BigDecimal total1 = order.getTotal();

        order.addDrink(drink2);
        BigDecimal total2 = order.getTotal();

        order.addGarlicKnots(garlicKnots);
        BigDecimal total3 = order.getTotal();

        order.addPizza(pizza);
        BigDecimal total4 = order.getTotal();

        // assert
        assertEquals(0, total1.compareTo(new BigDecimal("2.50")));
        assertEquals(0, total2.compareTo(new BigDecimal("5.50")));
        assertEquals(0, total3.compareTo(new BigDecimal("8.50")));
        assertEquals(0, total4.compareTo(new BigDecimal("25.00")));
        assertEquals(4, order.getProducts().size());
    }

    @Test
    void testGetDescription() {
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
        String description = order.getDescription();

        // assert
        assertTrue(description.contains("Order Details:"));
        assertTrue(description.contains("Drink MEDIUM| SPRITE| $2.50"));
        assertTrue(description.contains("Drink LARGE| COCA_COLA| $3.00"));
        assertTrue(description.contains("Garlic Knots 2| $3.00"));
        assertTrue(description.contains("Pizza MEDIUM | REGULAR"));
        assertTrue(description.contains("Order Total: $25.00"));
    }
}