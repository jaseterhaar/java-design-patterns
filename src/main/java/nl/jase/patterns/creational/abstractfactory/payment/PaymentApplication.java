package nl.jase.patterns.creational.abstractfactory.payment;

import java.math.BigDecimal;

public class PaymentApplication {

    private final PaymentProcessor paymentProcessor;
    private final InvoiceGenerator invoiceGenerator;

    public PaymentApplication(PaymentFactory factory) {
        this.paymentProcessor = factory.createPaymentProcessor();
        this.invoiceGenerator = factory.createInvoiceGenerator();
    }

    public void checkout(String orderId, BigDecimal amount) {
        if(paymentProcessor.process(amount)) {
            invoiceGenerator.generate(orderId);
        }
    }
}
