package shoppingcart.strategy;

public class NoDiscount implements DiscountStrategy {
    @Override
    public long calculatePrice(long total) {
        return total;
    }
}
