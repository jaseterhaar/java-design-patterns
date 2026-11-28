package nl.jase.patterns.creational.abstractfactory.payment;

public class DutchPaymentFactory implements PaymentFactory {
    @Override
    public PaymentProcessor createPaymentProcessor() {
        return new DutchPaymentProcessor();
    }

    @Override
    public InvoiceGenerator createInvoiceGenerator() {
        return new DutchInvoiceGenerator();
    }
}
