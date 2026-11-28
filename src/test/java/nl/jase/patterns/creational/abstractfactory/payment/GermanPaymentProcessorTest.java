package nl.jase.patterns.creational.abstractfactory.payment;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class GermanPaymentProcessorTest {


    @Test
    void shouldRejectZeroAndNegativeAmounts() {
        PaymentProcessor processor = new GermanPaymentProcessor();

        assertFalse(processor.process(BigDecimal.ZERO));
        assertFalse(processor.process(new BigDecimal("-10.00")));
        assertTrue(processor.process(new BigDecimal("0.01")));
        assertFalse(processor.process(null));
    }

}