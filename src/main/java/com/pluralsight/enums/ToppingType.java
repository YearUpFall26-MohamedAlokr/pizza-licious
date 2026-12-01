package com.pluralsight.enums;

public enum ToppingType {
    PEPPERONI("Pepperoni", ToppingCategory.MEAT),
    SAUSAGE("Sausage", ToppingCategory.MEAT),
    HAM("Ham", ToppingCategory.MEAT),
    BACON("Bacon", ToppingCategory.MEAT),
    CHICKEN("Chicken", ToppingCategory.MEAT),
    MEATBALL("Meatball", ToppingCategory.MEAT),

    MOZZARELLA("Mozzarella", ToppingCategory.CHEESE),
    PARMESAN("Parmesan", ToppingCategory.CHEESE),
    RICOTTA("Ricotta", ToppingCategory.CHEESE),
    GOAT_CHEESE("Goat Cheese", ToppingCategory.CHEESE),
    FETA("Feta", ToppingCategory.CHEESE),

    ONIONS("Onions", ToppingCategory.REGULAR),
    MUSHROOMS("Mushrooms", ToppingCategory.REGULAR),
    BELL_PEPPERS("Bell Peppers", ToppingCategory.REGULAR),
    OLIVES("Olives", ToppingCategory.REGULAR),
    TOMATOES("Tomatoes", ToppingCategory.REGULAR),
    SPINACH("Spinach", ToppingCategory.REGULAR),
    BASIL("Basil", ToppingCategory.REGULAR),
    PINEAPPLE("Pineapple", ToppingCategory.REGULAR),
    ANCHOVIES("Anchovies", ToppingCategory.REGULAR);

    private final String name;
    private final ToppingCategory category;

    ToppingType(String name, ToppingCategory category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public ToppingCategory getCategory() {
        return category;
    }



}
