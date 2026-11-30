package shoppingcart.decorator;

public class ExpressDeliveryDecorator extends OrderDecorator {
    private static final long FEE = 30000;

    public ExpressDeliveryDecorator(Order order) {
        super(order);
    }

    @Override
    public long getTotal() {
        return super.getTotal() + FEE;
    }
}
