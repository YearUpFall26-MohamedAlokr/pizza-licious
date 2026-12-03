package com.pluralsight.enums;

public enum SignaturePizza {

    MARGHERITA(
            "Margherita",
            PizzaSize.MEDIUM,
            CrustType.REGULAR,
            SauceType.MARINARA,
            new ToppingType[]{
                    ToppingType.MOZZARELLA,
                    ToppingType.TOMATOES,
                    ToppingType.BASIL
            }
    ),

    VEGGIE(
            "Veggie",
            PizzaSize.PERSONAL,
            CrustType.REGULAR,
            SauceType.MARINARA,
            new ToppingType[]{
                    ToppingType.MOZZARELLA,
                    ToppingType.BELL_PEPPERS,
                    ToppingType.SPINACH,
                    ToppingType.OLIVES,
                    ToppingType.ONIONS
            }
    );

    private final String name;
    private final PizzaSize size;
    private final CrustType crust;
    private final SauceType sauce;
    private final ToppingType[] toppings;

    SignaturePizza(
            String name,
            PizzaSize size,
            CrustType crust,
            SauceType sauce,
            ToppingType[] toppings) {

        this.name = name;
        this.size = size;
        this.crust = crust;
        this.sauce = sauce;
        this.toppings = toppings;
    }

    public String getName() {
        return name;
    }

    public PizzaSize getSize() {
        return size;
    }

    public CrustType getCrust() {
        return crust;
    }

    public SauceType getSauce() {
        return sauce;
    }

    public ToppingType[] getToppings() {
        return toppings;
    }
}
