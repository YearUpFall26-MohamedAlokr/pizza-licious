package com.pluralsight.models;

import com.pluralsight.enums.CrustType;
import com.pluralsight.enums.PizzaSize;
import com.pluralsight.enums.SauceType;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements Pricable{
    private PizzaSize size;
    private CrustType crustType;
    private boolean stuffedCrust;
    private List<Topping> toppings;
    private List<SauceType> sauces;

    public Pizza(PizzaSize size, CrustType crustType, int quantity) {
        this.size = size;
        this.crustType = crustType;
        this.stuffedCrust = false;
        this.toppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    public void addSauce(SauceType sauce){
        sauces.add(sauce);
    }
    public void setStuffedCrust(boolean stuffedCrust){
        this.stuffedCrust = stuffedCrust;
    }
    @Override
    public double calculatePrice() {
        return 0;
    }
}
