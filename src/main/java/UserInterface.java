import com.pluralsight.Console;
import com.pluralsight.enums.*;
import com.pluralsight.models.*;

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
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            int choice=Console.promptForInt("Select Option: ");
            switch (choice) {
                case 1:
                    processAddPizza();
                    break;
                case 2:
                    processAddDrink();
                    break;
                case 3:
                    processAddGarlicKnots();
                    break;
                case 4:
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
        System.out.println("""
            \nSelect Pizza Size:
            1) Personal (8")
            2) Medium (12")
            3) Large (16")
            """);

        int sizeChoice = Console.promptForInt("Choice: ");

        PizzaSize size = switch (sizeChoice) {
            case 1 -> PizzaSize.PERSONAL;
            case 2 -> PizzaSize.MEDIUM;
            case 3 -> PizzaSize.LARGE;
            default -> throw new IllegalArgumentException("Invalid size");
        };

        System.out.println("""
            Select Crust:
            1) Thin
            2) Regular
            3) Thick
            4) Cauliflower
            """);
        int crustChoice = Console.promptForInt("Choice: ");
        CrustType crustType = switch (crustChoice) {
            case 1 -> CrustType.THIN;
            case 2 -> CrustType.REGULAR;
            case 3 -> CrustType.THICK;
            case 4 -> CrustType.CAULIFLOWER;
            default -> throw new IllegalArgumentException("Invalid crust");
        };
        SauceType sauceType=addSaucesToPizza();
        Pizza pizza = new Pizza(size, crustType,sauceType);

        addTopping(pizza);



        pizza.setStuffedCrust(
                Console.promptForBoolean("Stuffed crust?")
        );

        orderService.addPizza(pizza);

        Console.printGreen("Pizza added successfully.");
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

            int quantity = Console.promptForInt("Quantity:  ");
            if (quantity < 1) {
                Console.printRed("Quantity must be at least 1.");
                continue;
            }

            pizza.addTopping(new Topping(selected.getName(), selected.getCategory(), quantity));
            Console.printGreen("x"+quantity+" "+selected.getName() + " added.");
        }
    }

    private SauceType addSaucesToPizza() {
        SauceType[] sauces = SauceType.values();
        while (true) {
            System.out.println("\nAvailable Sauces:");
            for (int i = 0; i < sauces.length; i++) {
                System.out.printf("%d) %s%n", i + 1, sauces[i].getDisplayName());
            }
            System.out.println("0) Done");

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

    public void processAddDrink() {
        System.out.println("Choose Your Drink");
        System.out.println("""
            1) Coke
            2) Pepsi
            3) Sprite""");
        int choice=Console.promptForInt("Enter Your Choice: ");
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
                        Console.promptForInt("How many Garlic Knots: ")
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
