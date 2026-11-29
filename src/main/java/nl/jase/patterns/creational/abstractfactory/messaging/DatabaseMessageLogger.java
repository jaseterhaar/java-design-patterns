package nl.jase.patterns.creational.abstractfactory.messaging;

public class DatabaseMessageLogger implements MessageLogger {
    @Override
    public void log(String message) {
        System.out.println("DATABASE: Logging " + message);
    }
}
