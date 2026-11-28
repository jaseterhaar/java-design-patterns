package nl.jase.patterns.creational.abstractfactory.payment;

public interface PaymentFactory {

    PaymentProcessor createPaymentProcessor();

    InvoiceGenerator createInvoiceGenerator();
}
