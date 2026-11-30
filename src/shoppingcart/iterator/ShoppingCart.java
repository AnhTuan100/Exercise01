package shoppingcart.iterator;

import java.util.ArrayList;
import java.util.List;

import shoppingcart.composite.ProductComponent;

public class ShoppingCart implements CartAggregate {
    private final List<ProductComponent> items = new ArrayList<>();

    public void addItem(ProductComponent item) {
        items.add(item);
    }

    public void removeItem(ProductComponent item) {
        items.remove(item);
    }

    @Override
    public CartIterator createIterator() {
        return new ShoppingCartIterator(items);
    }

    public long getTotalPrice() {
        long total = 0;
        CartIterator iterator = createIterator();
        while (iterator.hasNext()) {
            total += iterator.next().getPrice();
        }
        return total;
    }
}
