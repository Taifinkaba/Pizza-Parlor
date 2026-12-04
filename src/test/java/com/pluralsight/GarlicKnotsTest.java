package com.pluralsight;

import com.pluralsight.components.GarlicKnots;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class GarlicKnotsTest {

    @Test
    void testGetQuantity() {
        // arrange
        GarlicKnots garlicKnots = new GarlicKnots(2);

        // act
        int quantity = garlicKnots.getQuantity();

        // assert
        assertEquals(2, quantity);
    }

    @Test
    void testSetQuantity() {
        // arrange
        GarlicKnots garlicKnots = new GarlicKnots(2);

        // act
        garlicKnots.setQuantity(4);

        // assert
        assertEquals(4, garlicKnots.getQuantity());
    }

    @Test
    void testGetDescription() {
        // arrange
        GarlicKnots garlicKnots = new GarlicKnots(2);

        // act
        String description = garlicKnots.getDescription();

        // assert
        assertEquals("Garlic Knots 2| $3.00", description);
    }

    @Test
    void testGetPrice() {
        // arrange
        GarlicKnots garlicKnots = new GarlicKnots(2);

        // act
        BigDecimal price = garlicKnots.getPrice();

        // assert
        assertEquals(0, price.compareTo(new BigDecimal("3.00")));
    }
}