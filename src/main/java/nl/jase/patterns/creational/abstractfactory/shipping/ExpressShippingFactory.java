package nl.jase.patterns.creational.abstractfactory.shipping;

public class ExpressShippingFactory implements ShippingFactory {

    @Override
    public ShippingCostCalculator createShippingCostCalculator() {
        return new ExpressShippingCostCalculator();
    }

    @Override
    public DeliveryService createDeliveryService() {
        return new ExpressDeliveryService();
    }

}
