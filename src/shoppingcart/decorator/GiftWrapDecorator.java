package shoppingcart.decorator;

public class GiftWrapDecorator extends OrderDecorator {
    private static final long FEE = 20000;

    public GiftWrapDecorator(Order order) {
        super(order);
    }

    @Override
    public long getTotal() {
        return super.getTotal() + FEE;
    }
}
