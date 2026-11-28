package nl.jase.patterns.creational.abstractfactory.payment;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PaymentApplicationTest {

    @Test
    void shouldGenerateInvoiceAfterSuccessfulPayment() {
        List <String> events = new ArrayList<>();

        PaymentFactory factory = new TestPaymentFactory(events, true);
        PaymentApplication application = new PaymentApplication(factory);

        application.checkout("ORD-1001", new BigDecimal("49.95"));

        assertEquals(
            List.of("payment: 49.95", "invoice: ORD-1001"),
            events
        );
    }


    @Test
    void shouldNotGenerateInvoiceWhenPaymentFails() {
        List<String> events = new ArrayList<>();

        PaymentFactory factory = new TestPaymentFactory(events, false);
        PaymentApplication application = new PaymentApplication(factory);

        application.checkout(
            "ORD-1002",
            new BigDecimal("0.00")
        );

        assertEquals(List.of("payment: 0.00"), events);
    }


    static class TestPaymentFactory implements PaymentFactory {
        private final List<String> events;
        private final boolean paymentSuccessful;

        TestPaymentFactory(List<String> events, boolean paymentSuccessful) {
            this.events = events;
            this.paymentSuccessful = paymentSuccessful;
        }

        @Override
        public PaymentProcessor createPaymentProcessor() {
            return amount -> {
                events.add("payment: " + amount);
                return paymentSuccessful;
            };
        }

        @Override
        public InvoiceGenerator createInvoiceGenerator() {
            return orderId ->  {
                events.add("invoice: " + orderId);
            };
        }
    }

}