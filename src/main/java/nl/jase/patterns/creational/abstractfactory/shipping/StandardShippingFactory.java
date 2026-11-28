package nl.jase.patterns.creational.abstractfactory.shipping;

public class StandardShippingFactory implements ShippingFactory {

    @Override
    public ShippingCostCalculator createShippingCostCalculator() {
        return new StandardShippingCostCalculator();
    }

    @Override
    public DeliveryService createDeliveryService() {
        return new StandardDeliveryService();
    }

}
