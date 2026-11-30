package shoppingcart.iterator;

import shoppingcart.composite.ProductComponent;

public interface CartIterator {
    boolean hasNext();

    ProductComponent next();
}
