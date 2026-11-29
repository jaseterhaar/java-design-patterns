package nl.jase.patterns.creational.abstractfactory.messaging;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MessagingApplicationTest {

    private final String message = "Hello World";

    @Test
    void shouldLogAfterSuccessfulPublish() {
        List<String> events = new ArrayList<>();

        MessageFactory messageFactory = new TestMessageFactory(events, true);
        MessagingApplication app = new MessagingApplication(messageFactory);

        app.process(message);

        assertEquals(
            List.of(
                "publish:Hello World",
                "logging:Hello World"
            ),
            events
        );
    }

    @Test
    void shouldNotLogWhenPublishFails() {
        List<String> events = new ArrayList<>();

        MessageFactory messageFactory = new TestMessageFactory(events, false);
        MessagingApplication app = new MessagingApplication(messageFactory);

        app.process(message);

        assertEquals(
            List.of("publish:Hello World"),
            events
        );
    }

    static class TestMessageFactory implements MessageFactory {
        private final List<String> events;
        private final boolean successfulPublish;

        public TestMessageFactory(List<String> events, boolean successfulPublish) {
            this.events = events;
            this.successfulPublish = successfulPublish;
        }

        @Override
        public MessagePublisher createMessagePublisher() {
            return message -> {
                events.add("publish:" + message);
                return successfulPublish;
            };
        }

        @Override
        public MessageLogger createMessageLogger() {
            return message -> {
                events.add("logging:" + message);
            };
        }
    }

}