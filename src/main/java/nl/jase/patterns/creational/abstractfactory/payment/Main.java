package nl.jase.patterns.creational.abstractfactory.payment;

import java.math.BigDecimal;

public class Main {
    static void main() {
        PaymentApplication dutchPaymentApp = new PaymentApplication(new DutchPaymentFactory());
        dutchPaymentApp.checkout("ORD-1001", new BigDecimal("49.95"));
        PaymentApplication germanPaymentApp = new PaymentApplication(new GermanPaymentFactory());
        germanPaymentApp.checkout("ORD-1002", new BigDecimal("49.95"));
    }
}
