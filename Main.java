import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);

    private static int readNumber(String prompt) {
        System.out.print(prompt);
        while (!input.hasNextInt()) {
            input.nextLine();
            System.out.print("Enter a whole number: ");
        }
        int value = input.nextInt();
        input.nextLine();
        return value;
    }

    public static void main(String[] args) {
        GroceryStore store = new GroceryStore();
        while (true) {
            System.out.println("\n=== Grocery Store ===");
            System.out.println("\n");
            System.out.println("1. Display products");
            System.out.println("2. Add to cart");
            System.out.println("3. Remove from cart");
            System.out.println("4. View bill");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.println("\n===========");
            System.out.println("made by afaq.dev");
            System.out.println("===========");
            System.out.println("\n");

            int choice = readNumber("Enter your choice: ");
            switch (choice) {
                case 1:
                    store.showProducts();
                    break;
                case 2:
                    store.showProducts();
                    int product = readNumber("Product number: ");
                    int quantity = readNumber("Quantity: ");
                    store.addItem(product, quantity);
                    break;
                case 3:
                    if (store.showBill() > 0) {
                        store.removeItem(readNumber("Product number to remove: "));
                    }
                    break;
                case 4:
                    store.showBill();
                    break;
                case 5:
                    if (store.showBill() > 0) {
                        System.out.println("Thank you for shopping!");
                        return;
                    }
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Choose an option from 1 to 6.");
            }
        }
    }
}
