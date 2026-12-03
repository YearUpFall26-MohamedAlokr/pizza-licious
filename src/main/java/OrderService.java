import com.pluralsight.Console;
import com.pluralsight.models.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrderService {

    private Order currentOrder;

    public void newOrder() {
        currentOrder = new Order();
    }

    public void addPizza(Pizza pizza) {
        currentOrder.addItem(pizza);
    }

    public void addDrink(Drink drink) {
        currentOrder.addItem(drink);
    }

    public void addGarlicKnots(GarlicKnots garlicKnots) {
        currentOrder.addItem(garlicKnots);
    }

    public void checkout(){
        if (currentOrder == null || currentOrder.isEmpty()) {
            System.out.println("Order is empty.");
            return;
        }
        if (!currentOrder.hasPizza() && !currentOrder.hasDrinkOrGarlicKnots()) {

            Console.printRed(
                    "Orders without pizza must include a drink or garlic knots."
            );
            return;
        }
        System.out.println(buildReceipt());
        saveReceipt();
    }

    public void cancelOrder() {
        currentOrder = null;
    }

    public String buildReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("\n===== Pizza Licious RECEIPT =====\n");
        for (Pricable item : currentOrder.getItems()) {
            receipt.append(item.getReceiptDescription());
            receipt.append("\n");
        }
        receipt.append("\nTotal ==> $")
                .append(String.format("%.2f",
                        currentOrder.calculateTotal()));

        return receipt.toString();
    }

    public void saveReceipt() {
        try {
            File receiptFolder = new File("receipts");
            if (!receiptFolder.exists()) {
                receiptFolder.mkdir();
            }
            String fileName = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
            FileWriter writer = new FileWriter("receipts/" + fileName);
            writer.write(buildReceipt());
            writer.close();
            Console.printGreen("Receipt saved: " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving receipt.");
        }
    }

}
