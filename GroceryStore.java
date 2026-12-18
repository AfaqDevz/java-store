public class GroceryStore {
    private final Product[] products = {
        new Product("Milk 1 L", 250, 10),
        new Product("Bread", 150, 8),
        new Product("Eggs (dozen)", 360, 5),
        new DiscountedProduct("Rice 1 kg", 350, 12, 50),
        new Product("Sugar 1 kg", 160, 15)
    };

    private final int[] cart = new int[products.length];

    public void showProducts() {
        System.out.println("\n --- Products ---");
        for (int i = 0; i < products.length; i++) {
            Product item = products[i];
            int available = item.getStock() - cart[i];
            System.out.println((i + 1) + ". " + item.getName()
                    + " | Rs. " + item.getPrice() + " | Available: " + available);
        }
    }

    public void addItem(int number, int quantity) {
        if (number < 1 || number > products.length) {
            System.out.println("Invalid product number.");
            return;
        }
        int index = number - 1;
        int available = products[index].getStock() - cart[index];
        if (quantity < 1 || quantity > available) {
            System.out.println("Please check the quantity. Available: " + available);
            return;
        }
        cart[index] += quantity;
        System.out.println("Added to cart.");
    }

    public void removeItem(int number) {
        if (number < 1 || number > products.length || cart[number - 1] == 0) {
            System.out.println("Item is not in your cart.");
            return;
        }
        cart[number - 1] = 0;
        System.out.println("Removed all units of this item.");
    }

    public int showBill() {
        int total = 0;
        System.out.println("\n --- Grocery Bill ---");
        for (int i = 0; i < products.length; i++) {
            if (cart[i] > 0) {
                Product item = products[i];
                int subtotal = item.getPrice() * cart[i];
                System.out.println((i + 1) + ". " + item.getName() + " | "
                        + cart[i] + " x Rs. " + item.getPrice() + " = Rs. " + subtotal);
                total += subtotal;
            }
        }
        if (total == 0) {
            System.out.println("Your cart is empty.");
        }
        System.out.println("Total: Rs. " + total);
        return total;

    }
}
