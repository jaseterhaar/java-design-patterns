package nl.jase.patterns.creational.abstractfactory.messaging;

public class Main {
    static void main() {
        String message = "Hello World";

        MessageFactory localFactory = new LocalMessageFactory();
        MessagingApplication localApp = new MessagingApplication(localFactory);

        localApp.process(message);

        MessageFactory productionFactory = new ProductionMessageFactory();
        MessagingApplication productionApp = new MessagingApplication(productionFactory);

        productionApp.process(message);
    }
}
