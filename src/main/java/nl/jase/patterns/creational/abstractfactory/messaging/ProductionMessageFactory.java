package nl.jase.patterns.creational.abstractfactory.messaging;

public class ProductionMessageFactory implements MessageFactory {
    @Override
    public MessagePublisher createMessagePublisher() {
        return new KafkaPublisher();
    }

    @Override
    public MessageLogger createMessageLogger() {
        return new DatabaseMessageLogger();
    }
}
