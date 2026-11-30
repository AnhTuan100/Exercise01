package shoppingcart.composite;

public class Product implements ProductComponent {
    private final String name;
    private final long price;

    public Product(String name, long price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getPrice() {
        return price;
    }

    @Override
    public void display(String indent) {
        System.out.printf(java.util.Locale.US, "%s- %s: %,d VND%n", indent, name, price);
    }
}
