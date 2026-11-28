package nl.jase.patterns.creational.abstractfactory.shipping;

import java.math.BigDecimal;

public class StandardShippingCostCalculator implements ShippingCostCalculator {

    @Override
    public BigDecimal calculate() {
        return new BigDecimal("4.95");
    }
}
