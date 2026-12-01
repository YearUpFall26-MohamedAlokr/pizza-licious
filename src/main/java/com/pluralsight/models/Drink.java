package com.pluralsight.models;

import com.pluralsight.enums.DrinkSize;

public class Drink implements Pricable {
    private DrinkSize size;
    private String flavor;

    public void Drink(String name, DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public double calculatePrice() {
        return 0;
    }
}
