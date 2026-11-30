package shoppingcart.strategy;

public class PercentageDiscount implements DiscountStrategy {
    private final double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public long calculatePrice(long total) {
        return Math.round(total * (1 - percent / 100.0));
    }
}
