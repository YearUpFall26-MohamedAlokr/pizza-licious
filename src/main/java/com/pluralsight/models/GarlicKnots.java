package com.pluralsight.models;

public class GarlicKnots implements Pricable{
    private int quantity;
    public GarlicKnots(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public double calculatePrice() {
        return 0;
    }
}
