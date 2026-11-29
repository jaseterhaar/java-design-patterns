package nl.jase.patterns.creational.abstractfactory.messaging;

public interface MessageFactory {

    MessagePublisher createMessagePublisher();

    MessageLogger createMessageLogger();
}
