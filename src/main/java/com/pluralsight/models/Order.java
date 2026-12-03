package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Pricable> items;

    public Order() {
        items=new ArrayList<>();
    }

    public void addItem(Pricable item){
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (Pricable item : items) {
            total += item.calculatePrice();
        }
        return total;
    }

    public boolean isEmpty(){
        return items.isEmpty();
    }

    public List<Pricable> getItems() {
        return items;
    }

    public boolean hasPizza() {
        for (Pricable item : items) {
            if (item instanceof Pizza) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDrinkOrGarlicKnots() {
        for (Pricable item : items) {
            if (item instanceof Drink || item instanceof GarlicKnots) {
                return true;
            }
        }
        return false;
    }

    public boolean isValid() {
        return hasPizza()||hasDrinkOrGarlicKnots();
    }

}
