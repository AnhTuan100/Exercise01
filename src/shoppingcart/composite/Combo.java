package shoppingcart.composite;

import java.util.ArrayList;
import java.util.List;

public class Combo implements ProductComponent {
    private final String name;
    private final List<ProductComponent> items = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public void add(ProductComponent item) {
        items.add(item);
    }

    public void remove(ProductComponent item) {
        items.remove(item);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getPrice() {
        long total = 0;
        for (ProductComponent item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.printf(java.util.Locale.US, "%s+ %s: %,d VND%n", indent, name, getPrice());
        for (ProductComponent item : items) {
            item.display(indent + "    ");
        }
    }
}
