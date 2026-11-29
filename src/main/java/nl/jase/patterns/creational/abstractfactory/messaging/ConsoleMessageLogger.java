package nl.jase.patterns.creational.abstractfactory.messaging;

public class ConsoleMessageLogger implements MessageLogger {

    @Override
    public void log(String message) {
        System.out.println("LOCAL: Logging " + message);
    }
}
