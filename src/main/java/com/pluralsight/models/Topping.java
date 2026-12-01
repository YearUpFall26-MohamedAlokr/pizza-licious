package com.pluralsight.models;

import com.pluralsight.enums.PizzaSize;
import com.pluralsight.enums.ToppingCategory;

public class Topping {
    private String name;
    private ToppingCategory category;
    private int quantity;

    public Topping(String name, ToppingCategory category, int quantity) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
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

    public double calculatePrice(PizzaSize size) {

        double firstPortionPrice=0;
        double extraPortionPrice=0;
        if (category == ToppingCategory.MEAT) {
            switch (size) {
                case PERSONAL:
                    firstPortionPrice = 1.00;
                    extraPortionPrice = 0.50;
                    break;

                case MEDIUM:
                    firstPortionPrice = 2.00;
                    extraPortionPrice = 1.00;
                    break;

                case LARGE:
                    firstPortionPrice = 3.00;
                    extraPortionPrice = 1.50;
                    break;
            }
        }
        double total = firstPortionPrice;
        if (quantity > 1) {
            total += (quantity - 1) * extraPortionPrice;
        }
        return total;
    }

}
