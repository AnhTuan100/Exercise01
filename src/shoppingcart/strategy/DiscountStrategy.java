package shoppingcart.strategy;

public interface DiscountStrategy {
    long calculatePrice(long total);
}
