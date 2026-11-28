package nl.jase.patterns.creational.abstractfactory.shipping;

public class Main {
    static void main() {
        ShippingApplication shippingApplication;

        ShippingFactory standardFactory = new StandardShippingFactory();

        shippingApplication = new ShippingApplication(standardFactory);
        shippingApplication.ship("ORD-1001");

        ShippingFactory expressFactory = new ExpressShippingFactory();
        shippingApplication = new ShippingApplication(expressFactory);
        shippingApplication.ship("ORD-1001");
    }
}
