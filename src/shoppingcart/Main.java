package shoppingcart;

import java.util.Locale;

import shoppingcart.composite.*;
import shoppingcart.iterator.*;
import shoppingcart.decorator.*;
import shoppingcart.strategy.*;

public class Main {
    public static void main(String[] args) {
        Product book = new Product("Sách Design Patterns", 300_000);
        Product pen = new Product("Bút ký", 50_000);
        Combo studentCombo = new Combo("Combo Sinh Viên");
        studentCombo.add(new Product("Tai nghe", 400_000));
        studentCombo.add(new Product("Chuột", 200_000));
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(book);
        cart.addItem(pen);
        cart.addItem(studentCombo);
        System.out.println("========== GIỎ HÀNG ==========");
        CartIterator iterator = cart.createIterator();
        while (iterator.hasNext()) {
            iterator.next().display("");
        }
        System.out.printf(Locale.US, "%nTổng tiền gốc: %,d VND%n", cart.getTotalPrice());
        Order order = new CartOrder(cart);
        order = new GiftWrapDecorator(order);
        order = new ExpressDeliveryDecorator(order);
        System.out.println("\nGói quà: +20,000 VND");
        System.out.println("Giao hỏa tốc: +30,000 VND");
        System.out.printf(Locale.US, "Tổng sau dịch vụ: %,d VND%n", order.getTotal());
        Checkout checkout = new Checkout(new PercentageDiscount(10));
        System.out.printf(Locale.US, "Giảm 10%%: %,d VND%n", checkout.calculateFinalPrice(order));
        checkout.setDiscountStrategy(new FixedAmountDiscount(150_000, 500_000));
        System.out.printf(Locale.US, "Giảm 150,000 VND: %,d VND%n", checkout.calculateFinalPrice(order));
    }
}
