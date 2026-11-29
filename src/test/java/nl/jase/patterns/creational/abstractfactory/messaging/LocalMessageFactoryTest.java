package nl.jase.patterns.creational.abstractfactory.messaging;

import nl.jase.patterns.creational.abstractfactory.shipping.StandardShippingFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LocalMessageFactoryTest {

    @Test
    void shouldCreateLocalProducts() {
        MessageFactory factory = new LocalMessageFactory();
        
        MessagePublisher publisher = factory.createMessagePublisher();
        MessageLogger logger = factory.createMessageLogger();
        
        assertInstanceOf(ConsolePublisher.class, publisher);
        assertInstanceOf(ConsoleMessageLogger.class, logger);
    }

}