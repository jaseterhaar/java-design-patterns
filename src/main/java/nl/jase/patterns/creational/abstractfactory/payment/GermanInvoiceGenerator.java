package nl.jase.patterns.creational.abstractfactory.payment;

public class GermanInvoiceGenerator implements InvoiceGenerator {
    @Override
    public void generate(String orderId) {
        System.out.println("DE: Generating invoice for " + orderId);
    }
}
