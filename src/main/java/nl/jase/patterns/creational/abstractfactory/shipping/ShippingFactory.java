package nl.jase.patterns.creational.abstractfactory.shipping;

public interface ShippingFactory {

    ShippingCostCalculator createShippingCostCalculator();
    DeliveryService createDeliveryService();
}
