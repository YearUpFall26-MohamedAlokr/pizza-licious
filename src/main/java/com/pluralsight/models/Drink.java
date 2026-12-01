package com.pluralsight.models;

import com.pluralsight.enums.DrinkSize;

public class Drink implements Pricable {
    private DrinkSize size;
    private String flavor;

    public Drink(String name, DrinkSize size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }
    public String getReceiptDescription() {
        return String.format("""
            Drink
            Size: %s
            Flavor: %s
            Price ==> $%.2f
            """,
                size,
                flavor,
                calculatePrice());
    }
    @Override
    public double calculatePrice() {
        return switch(size){
            case SMALL -> 2.00;
            case MEDIUM -> 2.50;
            case LARGE -> 3.00;
        };
    }
}
