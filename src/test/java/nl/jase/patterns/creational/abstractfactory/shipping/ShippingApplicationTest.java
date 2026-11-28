package nl.jase.patterns.creational.abstractfactory.shipping;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShippingApplicationTest {


    @Test
    void shouldCalculateCostBeforeDelivery() {
        List<String> events = new ArrayList<>();

        ShippingFactory factory = new TestShippingFactory(events);
        ShippingApplication app = new ShippingApplication(factory);
        app.ship("ORD-1001");

        assertEquals(
            List.of("calculate", "deliver"),
            events
        );
    }

    @Test
    void shouldPassCalculatedCostToDelivery() {
        List<String> events = new ArrayList<>();

        ShippingFactory factory = new TestShippingFactory(events);
        ShippingApplication app = new ShippingApplication(factory);
    }


    static class TestShippingFactory implements ShippingFactory {
        private final List<String> events;

        public TestShippingFactory(List<String> events) {
            this.events = events;
        }

        @Override
        public ShippingCostCalculator createShippingCostCalculator() {
            return () -> {
                events.add("calculate");
                return new BigDecimal("7.50");
            };
        }

        @Override
        public DeliveryService createDeliveryService() {
            return (orderId, shippingCosts) -> {
                events.add("deliver");
            };
        }
    }
}
