package nl.jase.patterns.creational.abstractfactory.payment;

public class GermanPaymentFactory implements PaymentFactory {
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new GermanPaymentProcessor();
    }

    @Override
    public InvoiceGenerator createInvoiceGenerator() {
        return new GermanInvoiceGenerator();
    }
}
