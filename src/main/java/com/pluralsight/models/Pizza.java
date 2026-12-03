package com.pluralsight.models;
import com.pluralsight.enums.*;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements Pricable{

    private PizzaSize size;
    private CrustType crustType;
    private SauceType sauce;
    private SideType side;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    public Pizza(PizzaSize size, CrustType crustType, SauceType sauce, SideType side) {
        this.size = size;
        this.crustType = crustType;
        this.sauce = sauce;
        this.side = side;
        this.stuffedCrust = false;
        this.toppings = new ArrayList<>();
    }

    public List<Topping> getToppings() {
        return toppings;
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

    public void removeTopping(String toppingName) {
        toppings.removeIf(topping -> topping.getName().equalsIgnoreCase(toppingName));
    }

    public void setStuffedCrust(boolean stuffedCrust){
        this.stuffedCrust = stuffedCrust;
    }

    public static Pizza buildSignaturePizza(SignaturePizza signature) {

        Pizza pizza = new Pizza(
                signature.getSize(),
                signature.getCrust(),
                signature.getSauce(),
                null
        );

        for (ToppingType topping : signature.getToppings()) {

            pizza.addTopping(
                    new Topping(
                            topping.getName(),
                            topping.getCategory(),
                            1
                    )
            );
        }

        return pizza;
    }

    public String getReceiptDescription() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("Pizza\n");
        receipt.append("-----------------\n");
        receipt.append("Size: ").append(size.getName()).append("       $")
                .append(String.format("%.2f",size.getPrice())).append("\n");

        receipt.append("- Crust: ").append(crustType.getName()).append("\n");

        receipt.append("- Stuffed Crust: ")
                .append(stuffedCrust ? "Yes" : "No");

        receipt.append("\n- Sauce: ")
                .append(sauce==null ? "None" : sauce.getDisplayName())
                .append("\n");

        receipt.append("- Side: ")
                .append(side == null ? "None" : side.getName())
                .append("\n");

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
        double total = size.getPrice();
        for(Topping topping : toppings){
            total += topping.calculatePrice(size);
        }
        return total;
    }

}
