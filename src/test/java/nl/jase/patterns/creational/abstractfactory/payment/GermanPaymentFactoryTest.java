package nl.jase.patterns.creational.abstractfactory.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class GermanPaymentFactoryTest {

    private final PaymentFactory paymentFactory =  new GermanPaymentFactory();

    @Test
    void shouldCreateGermanProducts() {

        PaymentProcessor paymentProcessor = paymentFactory.createPaymentProcessor();
        InvoiceGenerator invoiceGenerator = paymentFactory.createInvoiceGenerator();

        assertInstanceOf(GermanPaymentProcessor.class, paymentProcessor);
        assertInstanceOf(GermanInvoiceGenerator.class, invoiceGenerator);
    }
}