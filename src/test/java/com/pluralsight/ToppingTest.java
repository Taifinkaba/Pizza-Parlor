package com.pluralsight;

import com.pluralsight.components.Topping;
import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ToppingTest {

    @Test
    void testGetType() {
        // arrange
        Topping topping = new Topping(ToppingType.PEPPERONI, false);

        // act
        ToppingType type = topping.getType();

        // assert
        assertEquals(ToppingType.PEPPERONI, type);
    }

    @Test
    void testGetCategory() {
        // arrange
        Topping topping = new Topping(ToppingType.PEPPERONI, false);

        // act
        ToppingCategory category = topping.getCategory();

        // assert
        assertEquals(ToppingCategory.MEAT, category);
    }

    @Test
    void testIsExtra() {
        // arrange
        Topping topping = new Topping(ToppingType.PEPPERONI, true);

        // act
        boolean extra = topping.isExtra();

        // assert
        assertTrue(extra);
    }

    @Test
    void testSetExtra() {
        // arrange
        Topping topping = new Topping(ToppingType.PEPPERONI, false);

        // act
        topping.setExtra(true);

        // assert
        assertTrue(topping.isExtra());
    }

    @Test
    void testGetDescription() {
        // arrange
        Topping topping = new Topping(ToppingType.PEPPERONI, false);

        // act
        String description = topping.getDescription();

        // assert
        assertEquals("PEPPERONI", description);
    }

    @Test
    void testGetPrice() {
        // arrange
        Topping pepperoni = new Topping(ToppingType.PEPPERONI, false);
        Topping mozzarella = new Topping(ToppingType.MOZZARELLA, false);
        Topping onions = new Topping(ToppingType.ONIONS, false);

        // act
        BigDecimal pepperoniPrice = pepperoni.getPrice(PizzaSize.MEDIUM);
        BigDecimal mozzarellaPrice = mozzarella.getPrice(PizzaSize.MEDIUM);
        BigDecimal onionsPrice = onions.getPrice(PizzaSize.MEDIUM);

        // assert
        assertEquals(0, pepperoniPrice.compareTo(new BigDecimal("2.00")));
        assertEquals(0, mozzarellaPrice.compareTo(new BigDecimal("1.50")));
        assertEquals(0, onionsPrice.compareTo(BigDecimal.ZERO));
    }
}