package nl.jase.patterns.creational.abstractfactory.payment;

public class DutchInvoiceGenerator implements InvoiceGenerator {
    @Override
    public void generate(String orderId) {
        System.out.println("NL: Generating invoice for " + orderId);
    }
}
