package com.pluralsight;

import com.pluralsight.components.Drink;
import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DrinkTest {

    @Test
    void testGetSize() {
        // arrange
        Drink drink = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);

        // act
        DrinkSize size = drink.getSize();

        // assert
        assertEquals(DrinkSize.MEDIUM, size);
    }

    @Test
    void testSetSize() {
        // arrange
        Drink drink = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);

        // act
        drink.setSize(DrinkSize.LARGE);

        // assert
        assertEquals(DrinkSize.LARGE, drink.getSize());
    }

    @Test
    void testGetFlavor() {
        // arrange
        Drink drink = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);

        // act
        DrinkFlavor flavor = drink.getFlavor();

        // assert
        assertEquals(DrinkFlavor.SPRITE, flavor);
    }

    @Test
    void testSetFlavor() {
        // arrange
        Drink drink = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);

        // act
        drink.setFlavor(DrinkFlavor.COCA_COLA);

        // assert
        assertEquals(DrinkFlavor.COCA_COLA, drink.getFlavor());
    }

    @Test
    void testGetDescription() {
        // arrange
        Drink drink = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);

        // act
        String description = drink.getDescription();

        // assert
        assertEquals("Drink MEDIUM| SPRITE| $2.50", description);
    }

    @Test
    void testGetPrice() {
        // arrange
        Drink drink1 = new Drink(DrinkSize.MEDIUM, DrinkFlavor.SPRITE);
        Drink drink2 = new Drink(DrinkSize.LARGE, DrinkFlavor.COCA_COLA);

        // act
        BigDecimal drink1Price = drink1.getPrice();
        BigDecimal drink2Price = drink2.getPrice();

        // assert
        assertEquals(0, drink1Price.compareTo(new BigDecimal("2.50")));
        assertEquals(0, drink2Price.compareTo(new BigDecimal("3.00")));
    }
}