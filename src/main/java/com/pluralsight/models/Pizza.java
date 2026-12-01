package com.pluralsight.models;
import com.pluralsight.enums.CrustType;
import com.pluralsight.enums.PizzaSize;
import com.pluralsight.enums.SauceType;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements Pricable{

    private PizzaSize size;
    private CrustType crustType;
    private SauceType sauce;
    private boolean stuffedCrust;
    private List<Topping> toppings;


    public Pizza(PizzaSize size, CrustType crustType, SauceType sauce) {
        this.size = size;
        this.crustType = crustType;
        this.sauce = sauce;
        this.stuffedCrust = false;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping){
        for (Topping existing : toppings) {
            if (existing.getName().equalsIgnoreCase(topping.getName())) {
                existing.setQuantity(existing.getQuantity() + topping.getQuantity());
                return;
            }
        }
        toppings.add(topping);
    }

    public void setStuffedCrust(boolean stuffedCrust){
        this.stuffedCrust = stuffedCrust;
    }

    public String getReceiptDescription() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("Pizza\n");
        receipt.append("-----------------\n");
        receipt.append("Size: ").append(size).append("       $")
                .append(String.format("%.2f",calculateBasePrice())).append("\n");
        receipt.append("- Crust: ").append(crustType).append("\n");
        receipt.append("- Stuffed Crust: ")
                .append(stuffedCrust ? "Yes" : "No");
        receipt.append("\n- Sauce: ");
        if (sauce==null) {
            receipt.append("None\n");
        } else {
                receipt.append(sauce.getDisplayName()).append("\n");
        }
        receipt.append("Toppings:\n");
        if (toppings.isEmpty()) {
            receipt.append("None\n");
        } else {
            for (Topping topping : toppings) {

                receipt.append(String.format(
                        "%-20s $%.2f%n",
                        "- "+topping.getName() + " x" + topping.getQuantity(),
                        topping.calculatePrice(size)
                ));
            }
        }

        receipt.append("Price ==> $")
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


    public double calculateBasePrice() {
        double total = switch(size){
            case PERSONAL -> 8.50;
            case MEDIUM -> 12.00;
            case LARGE -> 16.50;
        };

        return total;
    }
}
