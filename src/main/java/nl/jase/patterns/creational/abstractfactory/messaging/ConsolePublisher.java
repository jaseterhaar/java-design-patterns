package nl.jase.patterns.creational.abstractfactory.messaging;

import nl.jase.patterns.creational.abstractfactory.shipping.ShippingFactory;

public class ConsolePublisher implements MessagePublisher {

    @Override
    public boolean publish(String message) {
        System.out.println("LOCAL: Publishing " + message);
        return true;
    }
}
