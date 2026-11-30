package shoppingcart.decorator;

import shoppingcart.iterator.ShoppingCart;

public class CartOrder implements Order {
    private final ShoppingCart cart;

    public CartOrder(ShoppingCart cart) {
        this.cart = cart;
    }

    @Override
    public long getTotal() {
        return cart.getTotalPrice();
    }
}
