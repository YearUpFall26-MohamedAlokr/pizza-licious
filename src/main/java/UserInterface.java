import com.pluralsight.Console;
import com.pluralsight.enums.*;
import com.pluralsight.models.Drink;
import com.pluralsight.models.GarlicKnots;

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

    }

    public void processAddDrink() {
        System.out.println("Choose Your Drink");
        System.out.println("1) Coke");
        System.out.println("2) Pepsi");
        System.out.println("3) Sprite");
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
        System.out.println("1) Small");
        System.out.println("2) Medium");
        System.out.println("3) large");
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
        }
        orderService.addDrink(new Drink(name,size));

    }

    public void processAddGarlicKnots() {
        orderService.addGarlicKnots(
                new GarlicKnots(
                        Console.promptForInt("How many Garlic Knots: ")
                ));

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
