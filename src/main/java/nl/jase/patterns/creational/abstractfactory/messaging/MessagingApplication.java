
package nl.jase.patterns.creational.abstractfactory.messaging;

public class MessagingApplication {

    private final MessagePublisher messagePublisher;
    private final MessageLogger messageLogger;

    public MessagingApplication(MessageFactory messageFactory) {
        this.messagePublisher = messageFactory.createMessagePublisher();
        this.messageLogger = messageFactory.createMessageLogger();
    }

    public void process(String message) {
        if(message != null && messagePublisher.publish(message)) {
            messageLogger.log(message);
        }
    }
}
