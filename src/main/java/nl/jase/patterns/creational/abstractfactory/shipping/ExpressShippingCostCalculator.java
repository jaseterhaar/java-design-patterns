package nl.jase.patterns.creational.abstractfactory.shipping;

import java.math.BigDecimal;

public class ExpressShippingCostCalculator implements ShippingCostCalculator {

    @Override
    public BigDecimal calculate() {
        return new BigDecimal("12.95");
    }
}
