package nl.jase.patterns.creational.builder.pizza;

public interface PizzaBuilder {

    void reset();

    void buildDough(String dough);

    void buildSauce(String sauce);

    void addTopping(String topping);
}