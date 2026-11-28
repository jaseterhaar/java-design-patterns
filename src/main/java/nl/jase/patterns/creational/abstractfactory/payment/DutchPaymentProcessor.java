package nl.jase.patterns.creational.abstractfactory.payment;

import java.math.BigDecimal;

public class DutchPaymentProcessor implements PaymentProcessor {

    @Override
    public boolean process(BigDecimal amount) {
        System.out.println("NL: Processing payment of " + amount);
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }
}
