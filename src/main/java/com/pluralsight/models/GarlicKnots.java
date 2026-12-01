package com.pluralsight.models;

public class GarlicKnots implements Pricable{

    private int quantity;

    public GarlicKnots(int quantity) {
        this.quantity = quantity;
    }

    public String getReceiptDescription() {
        return String.format("""
            Garlic Knots
            -----------------
            Quantity: %d
            Price ==> $%.2f
            """,
                quantity,
                calculatePrice());
    }

    @Override
    public double calculatePrice() {
        return quantity * 1.50;
    }
}
