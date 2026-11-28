
package nl.jase.patterns.creational.abstractfactory.shipping;

import java.math.BigDecimal;

public interface DeliveryService {

    void deliver(String orderId, BigDecimal shippingCost);
}
