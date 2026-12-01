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

    public Pizza(PizzaSize size, CrustType crustType) {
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

    public String getReceiptDescription() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("Pizza\n");
        receipt.append("-----------------\n");
        receipt.append("Size: ").append(size).append("\n");
        receipt.append("Crust: ").append(crustType).append("\n");
        receipt.append("Stuffed Crust: ")
                .append(stuffedCrust ? "Yes" : "No")
                .append("\n\n");

        receipt.append("Toppings:\n");
        if (toppings.isEmpty()) {
            receipt.append("None\n");
        } else {
            for (Topping topping : toppings) {

                receipt.append(String.format(
                        "%-20s $%.2f%n",
                        topping.getName() + " x" + topping.getQuantity(),
                        topping.calculatePrice(size)
                ));
            }
        }

        receipt.append("\nSauces:\n");
        if (sauces.isEmpty()) {
            receipt.append("None\n");
        } else {
            for (SauceType sauce : sauces) {
                receipt.append("- ")
                        .append(sauce)
                        .append("\n");
            }
        }

        receipt.append("\nPrice: $")
                .append(String.format("%.2f", calculatePrice()))
                .append("\n");

        return receipt.toString();
    }

    @Override
    public double calculatePrice() {
        double total = switch(size){
            case PERSONAL -> 8.50;
            case MEDIUM -> 12.00;
            case LARGE -> 16.50;
        };
        for(Topping topping : toppings){
            total += topping.calculatePrice(size);
        }
        return total;
    }
}
