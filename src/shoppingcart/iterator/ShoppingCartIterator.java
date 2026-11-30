package shoppingcart.iterator;

import java.util.List;
import java.util.NoSuchElementException;

import shoppingcart.composite.ProductComponent;

public class ShoppingCartIterator implements CartIterator {
    private final List<ProductComponent> items;
    private int position;

    public ShoppingCartIterator(List<ProductComponent> items) {
        this.items = items;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public ProductComponent next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return items.get(position++);
    }
}
