package shoppingcart.strategy;

import shoppingcart.decorator.Order;

public class Checkout {
    private DiscountStrategy discountStrategy;

    public Checkout(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public long calculateFinalPrice(Order order) {
        return discountStrategy.calculatePrice(order.getTotal());
    }
}
