import com.pluralsight.Console;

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

    }

    public void processAddGarlicKnots() {

    }

    public void processCheckout() {
        orderService.checkout();
    }

    public void processCancelOrder() {
        orderService.cancelOrder();
        Console.printRed("Order has been cancelled.");
    }



}
