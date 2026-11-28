package nl.jase.patterns.creational.abstractfactory.shipping;

import java.math.BigDecimal;

public class StandardDeliveryService implements DeliveryService {

    @Override
    public void deliver(String orderId, BigDecimal shippingCost) {
        System.out.println("Standard: Shipping " + orderId + " for EUR " + shippingCost);
    }
}
