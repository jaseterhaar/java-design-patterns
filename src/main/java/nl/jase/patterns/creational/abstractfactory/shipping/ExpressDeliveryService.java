package nl.jase.patterns.creational.abstractfactory.shipping;

import java.math.BigDecimal;

public class ExpressDeliveryService implements DeliveryService {

    @Override
    public void deliver(String orderId, BigDecimal shippingCost) {
        System.out.println("Express: Shipping " + orderId + " for EUR " + shippingCost);
    }
}
