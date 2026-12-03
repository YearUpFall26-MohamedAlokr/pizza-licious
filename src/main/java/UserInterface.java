import com.pluralsight.Console;
import com.pluralsight.enums.*;
import com.pluralsight.models.*;

import java.util.List;

public class UserInterface {

    private OrderService orderService=new OrderService();

    public void displayHomeScreen() {
        boolean running = true;
        while (running) {
            System.out.println("=== Pizza-Licious ===");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            int choice=Console.promptForInt("Select Option: ");
            switch (choice) {
                case 1:
                    processNewOrder();
                    break;
                case 0:
                    running = false;
                    break;
            }

        }
    }

    public void processNewOrder() {
        orderService.newOrder();
        displayOrderScreen();
    }

    public void displayOrderScreen() {
        boolean ordering = true;
        while (ordering) {
            System.out.println("=== Order Menu ===");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Signature Pizza");
            System.out.println("3) Add Drink");
            System.out.println("4) Add Garlic Knots");
            System.out.println("5) Checkout");
            System.out.println("0) Cancel Order");
            int choice=Console.promptForInt("Select Option: ");
            switch (choice) {
                case 1:
                    processAddPizza();
                    break;
                case 2:
                    processAddSignaurePizza();
                    break;
                case 3:
                    processAddDrink();
                    break;
                case 4:
                    processAddGarlicKnots();
                    break;
                case 5:
                    processCheckout();
                    ordering = false;
                    break;
                case 0:
                    processCancelOrder();
                    ordering = false;
                    break;
            }
        }
    }

    public void processAddPizza() {

        PizzaSize size = addSize();

        CrustType crustType = addCrust();

        SauceType sauceType=addSaucesToPizza();

        SideType sideType=addSide();

        Pizza pizza = new Pizza(size, crustType,sauceType,sideType);

        addTopping(pizza);

        pizza.setStuffedCrust(Console.promptForBoolean("Stuffed crust?"));

        orderService.addPizza(pizza);

        Console.printGreen("Pizza added successfully.");
    }

    private PizzaSize addSize() {
        PizzaSize[] sizes = PizzaSize.values();
        System.out.println("\nSelect Size: ");
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("%d) %s%n",
                    i + 1,
                    sizes[i].getName());
        }
        while (true) {
            int choice = Console.promptForInt("Size: ");
            if(choice >= 1 && choice <= sizes.length)
                return sizes[choice - 1];
            Console.printRed("Invalid choice.");
        }
    }

    private CrustType addCrust() {
        CrustType[] crusts = CrustType.values();
        System.out.println("\nSelect Crust: ");
        for (int i = 0; i < crusts.length; i++) {
            System.out.printf("%d) %s%n",
                    i + 1,
                    crusts[i].getName());
        }
        while (true) {
            int choice = Console.promptForInt("Crust: ");
            if(choice >= 1 && choice <= crusts.length)
                return crusts[choice - 1];
            Console.printRed("Invalid choice.");
        }
    }

    private SauceType addSaucesToPizza() {
        SauceType[] sauces = SauceType.values();
        while (true) {
            System.out.println("\nAvailable Sauces:");
            for (int i = 0; i < sauces.length; i++) {
                System.out.printf("%d) %s%n", i + 1, sauces[i].getDisplayName());
            }

            int choice = Console.promptForInt("Select sauce: ");
            if (choice < 1 || choice > sauces.length) {
                Console.printRed("Invalid choice. Please try again.");
                continue;
            }
            SauceType selected = sauces[choice - 1];;
            Console.printGreen( selected.getDisplayName()+ " added.");
            return selected;
        }
    }

    private SideType addSide() {
        SideType[] sides = SideType.values();
        System.out.println("\nSelect Side: ");
        for (int i = 0; i < sides.length; i++) {
            System.out.printf("%d) %s%n",
                    i + 1,
                    sides[i].getName());
        }
        while (true) {
            int choice = Console.promptForInt("Side: ");
            if(choice >= 1 && choice <= sides.length){
                Console.printGreen(sides[choice - 1].getName() + " added.");
                return sides[choice - 1];}

            Console.printRed("Invalid choice.");
        }
    }

    private void addTopping(Pizza pizza) {
        ToppingType[] toppings = ToppingType.values();

        while (true) {
            System.out.println("\nAvailable Toppings:");
            for (int i = 0; i < toppings.length; i++) {
                System.out.printf("%d) %s (%s)%n",
                        i + 1,
                        toppings[i].getName(),
                        toppings[i].getCategory());
            }
            System.out.println("0) Done");

            int choice = Console.promptForInt("Select topping: ");

            if (choice == 0) {
                break;
            }
            if (choice < 1 || choice > toppings.length) {
                Console.printRed("Invalid choice. Please try again.");
                continue;
            }

            ToppingType selected = toppings[choice - 1];

            int quantity = Console.promptForPositiveInt("Quantity:  ");
            if (quantity < 1) {
                Console.printRed("Quantity must be at least 1.");
                continue;
            }

            pizza.addTopping(new Topping(selected.getName(), selected.getCategory(), quantity));
            Console.printGreen("x"+quantity+" "+selected.getName() + " added.");
        }
    }

    private void processAddSignaurePizza(){
        SignaturePizza[] pizzas = SignaturePizza.values();

        System.out.println("\nAvailable Signature Pizzas:");

        for (int i = 0; i < pizzas.length; i++) {
            System.out.printf("%d) %s%n",
                    i + 1,
                    pizzas[i].getName());
        }

        int choice = Console.promptForInt("Select Pizza: ");

        if (choice < 1 || choice > pizzas.length) {
            Console.printRed("Invalid Choice");
            return;
        }

        SignaturePizza selected = pizzas[choice - 1];

        Pizza pizza = Pizza.buildSignaturePizza(selected);
        System.out.println("\n");
        System.out.println(pizza.getReceiptDescription());
        customizeSignaturePizza(pizza);
        orderService.addPizza(pizza);
        Console.printGreen("Pizza added successfully.");
    }

    private void customizeSignaturePizza(Pizza pizza) {

        boolean customizing = true;

        while(customizing) {

            System.out.println("""
            \n
            1) Add Topping
            2) Remove Topping
            0) Done
            """);

            int choice = Console.promptForInt("Choice: ");

            switch(choice) {

                case 1:
                    addTopping(pizza);
                    break;

                case 2:
                    processRemoveTopping(pizza);
                    break;

                case 0:
                    customizing = false;
                    break;
            }
        }
    }

    private void processRemoveTopping(Pizza pizza){
        List<Topping> toppings = pizza.getToppings();

        while (true) {
            System.out.println("\nAvailable Toppings To Remove:");
            for (int i = 0; i < toppings.size(); i++) {
                System.out.printf("%d) %s (%s)%n",
                        i + 1,
                        toppings.get(i).getName(),
                        toppings.get(i).getCategory());
            }
            System.out.println("0) Done");

            int choice = Console.promptForInt("Select topping To Remove: ");

            if (choice == 0) {
                break;
            }
            if (choice < 1 || choice > toppings.size()) {
                Console.printRed("Invalid choice. Please try again.");
                continue;
            }
            pizza.removeTopping(toppings.get(choice-1).getName());
        }
    }

    public void processAddDrink() {
        System.out.println("Choose Your Drink");
        System.out.println("""
            1) Coke
            2) Pepsi
            3) Sprite""");
        int choice=Console.promptForPositiveInt("Enter Your Choice: ");
        String name="";
        switch (choice) {
            case 1:
                name="Coke";
                break;
            case 2:
                name="Pepsi";
                break;
            case 3:
                name="Sprite";
                break;
            default:
                Console.printRed("Invalid Selection");
                return;
        }

        System.out.println("Choose Your Size");
        System.out.println("""
            1) Small
            2) Medium
            3) Large
            """);
        choice=Console.promptForInt("Enter Your Choice: ");
        DrinkSize size = null;
        switch (choice) {
            case 1:
                size=DrinkSize.SMALL;
                break;
            case 2:
                size=DrinkSize.MEDIUM;
                break;
            case 3:
                size=DrinkSize.LARGE;
                break;
            default:
                throw new IllegalArgumentException("Invalid size");
        }
        orderService.addDrink(new Drink(name,size));
        Console.printGreen("Drink Added Successfully");
    }

    public void processAddGarlicKnots() {
        orderService.addGarlicKnots(
                new GarlicKnots(
                        Console.promptForPositiveInt("How many Garlic Knots: ")
                ));
        Console.printGreen("Garlic Knots Added Successfully");
    }

    public void processCheckout() {
        System.out.println(orderService.buildReceipt());

        boolean confirm=Console.promptForBoolean("Confirm order?");
        if(confirm){
            orderService.checkout();
        }
    }

    public void processCancelOrder() {
        orderService.cancelOrder();
        Console.printRed("Order has been cancelled.");
    }

}
