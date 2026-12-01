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

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double calculatePrice(PizzaSize size) {
        if (quantity <= 0 || category == ToppingCategory.REGULAR) {
            return 0;
        }

        double firstPortionPrice = 0;
        double extraPortionPrice = 0;

        if (category == ToppingCategory.MEAT) {
            switch (size) {
                case PERSONAL -> {
                    firstPortionPrice = 1.00;
                    extraPortionPrice = 0.50;
                }
                case MEDIUM -> {
                    firstPortionPrice = 2.00;
                    extraPortionPrice = 1.00;
                }
                case LARGE -> {
                    firstPortionPrice = 3.00;
                    extraPortionPrice = 1.50;
                }
            }
        } else if (category == ToppingCategory.CHEESE) {
            switch (size) {
                case PERSONAL -> {
                    firstPortionPrice = 0.75;
                    extraPortionPrice = 0.30;
                }
                case MEDIUM -> {
                    firstPortionPrice = 1.50;
                    extraPortionPrice = 0.60;
                }
                case LARGE -> {
                    firstPortionPrice = 2.25;
                    extraPortionPrice = 0.90;
                }
            }
        }

        return firstPortionPrice + (quantity - 1) * extraPortionPrice;
    }

}
