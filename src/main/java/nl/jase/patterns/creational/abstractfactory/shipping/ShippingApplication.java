package nl.jase.patterns.creational.abstractfactory.shipping;

import java.math.BigDecimal;

public class ShippingApplication {

    private final ShippingCostCalculator shippingCostCalculator;
    private final DeliveryService deliveryService;

    public ShippingApplication(ShippingFactory shippingFactory) {
        this.shippingCostCalculator = shippingFactory.createShippingCostCalculator();
        this.deliveryService = shippingFactory.createDeliveryService();
    }

    public void ship(String orderId) {
        BigDecimal shippingCost = shippingCostCalculator.calculate();
        deliveryService.deliver(orderId, shippingCost);
    }
}
