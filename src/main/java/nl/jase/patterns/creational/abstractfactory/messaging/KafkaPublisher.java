package nl.jase.patterns.creational.abstractfactory.messaging;

public class KafkaPublisher implements MessagePublisher {
    @Override
    public boolean publish(String message) {
        System.out.println("KAFKA: Publishing " + message);
        return true;
    }
}
