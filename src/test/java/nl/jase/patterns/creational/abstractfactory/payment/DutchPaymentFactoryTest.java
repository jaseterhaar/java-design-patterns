package nl.jase.patterns.creational.abstractfactory.payment;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DutchPaymentFactoryTest {

    private final PaymentFactory paymentFactory =  new DutchPaymentFactory();

    @Test
    void shouldCreateDutchProducts() {

        PaymentProcessor paymentProcessor = paymentFactory.createPaymentProcessor();
        InvoiceGenerator invoiceGenerator = paymentFactory.createInvoiceGenerator();

        assertInstanceOf(DutchPaymentProcessor.class, paymentProcessor);
        assertInstanceOf(DutchInvoiceGenerator.class, invoiceGenerator);
    }


    @Test
    void shouldRejectZeroAndNegativeAmounts() {
        PaymentProcessor processor = new DutchPaymentProcessor();

        assertFalse(processor.process(BigDecimal.ZERO));
        assertFalse(processor.process(new BigDecimal("-10.00")));
        assertTrue(processor.process(new BigDecimal("0.01")));
    }

}