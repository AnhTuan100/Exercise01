package shoppingcart.composite;

public interface ProductComponent {
    String getName();

    long getPrice();

    void display(String indent);
}
