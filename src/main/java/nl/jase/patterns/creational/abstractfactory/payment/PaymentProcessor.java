package nl.jase.patterns.creational.abstractfactory.payment;

import java.math.BigDecimal;

public interface PaymentProcessor {

    boolean process(BigDecimal amount);

}
