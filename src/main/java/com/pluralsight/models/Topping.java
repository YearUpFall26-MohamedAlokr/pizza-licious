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
        double total = 0;
        if (category == ToppingCategory.MEAT) {
            switch (size) {
                case PERSONAL:
                    firstPortionPrice = 1.0;
                    extraPortionPrice = 0.5;
                    break;

                case MEDIUM:
                    firstPortionPrice = 2.0;
                    extraPortionPrice = 1.0;
                    break;

                case LARGE:
                    firstPortionPrice = 3.0;
                    extraPortionPrice = 1.5;
                    break;
            }
        }else if(category == ToppingCategory.CHEESE){
            switch (size) {
                case PERSONAL:
                    firstPortionPrice = .75;
                    extraPortionPrice = .30;
                    break;

                case MEDIUM:
                    firstPortionPrice = 1.5;
                    extraPortionPrice = .60;
                    break;

                case LARGE:
                    firstPortionPrice = 2.25;
                    extraPortionPrice = .90;
                    break;
            }
        }else{
            return 0;
        }

        if (quantity > 1) {
            total += (quantity - 1) * extraPortionPrice;
        }
        return total;
    }

}
