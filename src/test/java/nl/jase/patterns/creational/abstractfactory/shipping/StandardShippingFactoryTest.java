package nl.jase.patterns.creational.abstractfactory.shipping;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class StandardShippingFactoryTest {

    @Test
    void shouldCreateStandardShippingProducts() {
        ShippingFactory factory = new StandardShippingFactory();

        ShippingCostCalculator shippingCostCalculator = factory.createShippingCostCalculator();
        DeliveryService deliveryService = factory.createDeliveryService();

        assertInstanceOf(StandardShippingCostCalculator.class, shippingCostCalculator);
        assertInstanceOf(StandardDeliveryService.class, deliveryService);
    }
}