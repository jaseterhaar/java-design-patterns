package nl.jase.patterns.creational.abstractfactory.shipping;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class ExpressShippingFactoryTest {

    @Test
    void shouldCreateExpressShippingProducts() {
        ShippingFactory factory = new ExpressShippingFactory();

        ShippingCostCalculator shippingCostCalculator = factory.createShippingCostCalculator();
        DeliveryService deliveryService = factory.createDeliveryService();

        assertInstanceOf(ExpressShippingCostCalculator.class, shippingCostCalculator);
        assertInstanceOf(ExpressDeliveryService.class, deliveryService);
    }
}