package com.pluralsight.enums;

public enum PizzaSize {
    PERSONAL("Personal",8.50),
    MEDIUM("Medium",12.00),
    LARGE("Large",16.50);
    private final String name;
    private final double price;
    PizzaSize(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }

}
