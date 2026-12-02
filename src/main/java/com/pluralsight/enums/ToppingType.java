package com.pluralsight.enums;

public enum ToppingType {
    // meat
    PEPPERONI(ToppingCategory.MEAT),
    SAUSAGE(ToppingCategory.MEAT),
    HAM(ToppingCategory.MEAT),
    BACON(ToppingCategory.MEAT),
    CHICKEN(ToppingCategory.MEAT),
    MEATBALL(ToppingCategory.MEAT),

    // cheese
    MOZZARELLA(ToppingCategory.CHEESE),
    PARMESAN(ToppingCategory.CHEESE),
    RICOTTA(ToppingCategory.CHEESE),
    GOAT_CHEESE(ToppingCategory.CHEESE),
    FETA(ToppingCategory.CHEESE),

    // regular
    ONIONS(ToppingCategory.REGULAR),
    MUSHROOMS(ToppingCategory.REGULAR),
    BELL_PEPPERS(ToppingCategory.REGULAR),
    OLIVES(ToppingCategory.REGULAR),
    TOMATOES(ToppingCategory.REGULAR),
    SPINACH(ToppingCategory.REGULAR),
    BASIL(ToppingCategory.REGULAR),
    PINEAPPLE(ToppingCategory.REGULAR),
    ANCHOVIES(ToppingCategory.REGULAR);

    // field - store category
    private final ToppingCategory category;

    // define constructor - enum is implicitly private
    ToppingType(ToppingCategory category){
        this.category = category;
    }

    // getter - other classes can use it
    public ToppingCategory getCategory(){
        return category;
    }
}
