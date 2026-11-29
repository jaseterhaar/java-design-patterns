package nl.jase.patterns.creational.abstractfactory.messaging;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class ProductionMessageFactoryTest {

    @Test
    void shouldCreateProductionProducts() {
        MessageFactory factory = new ProductionMessageFactory();
        
        MessagePublisher publisher = factory.createMessagePublisher();
        MessageLogger logger = factory.createMessageLogger();
        
        assertInstanceOf(KafkaPublisher.class, publisher);
        assertInstanceOf(DatabaseMessageLogger.class, logger);
    }

}