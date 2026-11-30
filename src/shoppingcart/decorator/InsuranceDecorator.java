package shoppingcart.decorator;

public class InsuranceDecorator extends OrderDecorator {
    private static final long FEE = 50000;

    public InsuranceDecorator(Order order) {
        super(order);
    }

    @Override
    public long getTotal() {
        return super.getTotal() + FEE;
    }
}
