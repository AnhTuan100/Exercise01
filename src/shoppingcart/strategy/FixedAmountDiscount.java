package shoppingcart.strategy;

public class FixedAmountDiscount implements DiscountStrategy {
    private final long amount;
    private final long minOrderTotal;

    public FixedAmountDiscount(long amount, long minOrderTotal) {
        this.amount = amount;
        this.minOrderTotal = minOrderTotal;
    }

    @Override
    public long calculatePrice(long total) {
        return total >= minOrderTotal ? Math.max(0, total - amount) : total;
    }
}
