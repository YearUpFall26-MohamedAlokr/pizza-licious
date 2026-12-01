package com.pluralsight.models;
import com.pluralsight.enums.DrinkSize;

public class Drink implements Pricable {

    private DrinkSize size;
    private String name;

    public Drink(String name, DrinkSize size) {
        this.size = size;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public DrinkSize getSize() {
        return size;
    }

    public String getReceiptDescription() {
        return String.format("""
            Drink
            -----------------
            Name: %s
            Size: %s
            Price ==> $%.2f
            """,
                name,
                size,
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
