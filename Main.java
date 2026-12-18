public class Main {
    public static void main(String[] args) {
        GroceryStore store = new GroceryStore();
        store.showProducts();

        store.addItem(1, 2);
        store.addItem(4, 3);
        store.addItem(2, 1);
        store.showBill();

        System.out.println("Removing bread from the cart.");
        store.removeItem(2);
        System.out.println("Final bill");
        store.showBill();
    }
}
