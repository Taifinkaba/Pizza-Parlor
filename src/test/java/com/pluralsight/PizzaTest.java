package com.pluralsight;

import com.pluralsight.components.Pizza;
import com.pluralsight.components.Topping;
import com.pluralsight.enums.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void testGetSize() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        PizzaSize size = pizza.getSize();

        // assert
        assertEquals(PizzaSize.MEDIUM, size);
    }

    @Test
    void testSetSize() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        pizza.setSize(PizzaSize.LARGE);

        // assert
        assertEquals(PizzaSize.LARGE, pizza.getSize());
    }

    @Test
    void testGetCrust() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        CrustType crust = pizza.getCrust();

        // assert
        assertEquals(CrustType.REGULAR, crust);
    }

    @Test
    void testSetCrust() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        pizza.setCrust(CrustType.THIN);

        // assert
        assertEquals(CrustType.THIN, pizza.getCrust());
    }

    @Test
    void testIsStuffedCrust() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        boolean stuffedCrust = pizza.isStuffedCrust();

        // assert
        assertTrue(stuffedCrust);
    }

    @Test
    void testSetStuffedCrust() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, false);

        // act
        pizza.setStuffedCrust(true);

        // assert
        assertTrue(pizza.isStuffedCrust());
    }

    @Test
    void testAddTopping() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        Topping pepperoni = new Topping(ToppingType.PEPPERONI, true);
        Topping mozzarella = new Topping(ToppingType.MOZZARELLA, false);
        Topping onions = new Topping(ToppingType.ONIONS, false);

        // act
        pizza.addTopping(pepperoni);
        pizza.addTopping(mozzarella);
        pizza.addTopping(onions);

        // assert
        assertEquals(3, pizza.getToppings().size());
        assertTrue(pizza.getToppings().contains(pepperoni));
        assertTrue(pizza.getToppings().contains(mozzarella));
        assertTrue(pizza.getToppings().contains(onions));
    }

    @Test
    void testAddSauce() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        pizza.addSauce(SauceType.MARINARA);

        // assert
        assertEquals(1, pizza.getSauces().size());
        assertTrue(pizza.getSauces().contains(SauceType.MARINARA));
    }

    @Test
    void testAddSide() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        pizza.addSide(SideType.RED_PEPPER);

        // assert
        assertEquals(1, pizza.getSides().size());
        assertTrue(pizza.getSides().contains(SideType.RED_PEPPER));
    }

    @Test
    void testGetBasePrice() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        // act
        BigDecimal price = pizza.getPrice();

        // assert
        assertEquals(0, price.compareTo(new BigDecimal("12.00")));
    }

    @Test
    void testGetPrice() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        pizza.addTopping(new Topping(ToppingType.PEPPERONI, true));
        pizza.addTopping(new Topping(ToppingType.MOZZARELLA, false));
        pizza.addTopping(new Topping(ToppingType.ONIONS, false));

        pizza.addSauce(SauceType.MARINARA);
        pizza.addSide(SideType.RED_PEPPER);

        // act
        BigDecimal price = pizza.getPrice();

        // assert
        assertEquals(0, price.compareTo(new BigDecimal("16.50")));
    }

    @Test
    void testGetDescription() {
        // arrange
        Pizza pizza = new Pizza(PizzaSize.MEDIUM, CrustType.REGULAR, true);

        pizza.addTopping(new Topping(ToppingType.PEPPERONI, true));
        pizza.addTopping(new Topping(ToppingType.MOZZARELLA, false));
        pizza.addTopping(new Topping(ToppingType.ONIONS, false));

        pizza.addSauce(SauceType.MARINARA);
        pizza.addSide(SideType.RED_PEPPER);

        // act
        String description = pizza.getDescription();

        // assert
        assertTrue(description.contains("Pizza MEDIUM | REGULAR"));
        assertTrue(description.contains("Stuffed Crust: true"));
        assertTrue(description.contains("PEPPERONI (Add-On)"));
        assertTrue(description.contains("MOZZARELLA"));
        assertTrue(description.contains("ONIONS"));
        assertTrue(description.contains("MARINARA"));
        assertTrue(description.contains("RED_PEPPER"));
        assertTrue(description.contains("Price: $16.50"));
    }
}