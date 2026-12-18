public class DiscountedProduct extends Product {
    private final int discount;

    public DiscountedProduct(String name, int price, int stock, int discount) {
        super(name, price, stock);
        this.discount = discount;
    }

    public int getPrice() {
        return super.getPrice() - discount;
    }

    public String getName() {
        return super.getName() + " (Rs. " + discount + " off)";
    }
}
