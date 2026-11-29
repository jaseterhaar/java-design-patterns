package nl.jase.patterns.creational.abstractfactory.messaging;

public class LocalMessageFactory implements MessageFactory {
    @Override
    public MessagePublisher createMessagePublisher() {
        return new ConsolePublisher();
    }

    @Override
    public MessageLogger createMessageLogger() {
        return new ConsoleMessageLogger();
    }
}
