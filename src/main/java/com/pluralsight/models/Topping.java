package com.pluralsight.models;

import com.pluralsight.enums.ToppingCategory;

public class Topping {
    private String name;
    private ToppingCategory category;
    private int quantity;

    public Topping(String name, ToppingCategory category, int quantity) {
        this.name = name;
        this.category = category;
    }
    public String getName() {
        return name;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }
}
