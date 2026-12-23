package nl.jase.patterns.creational.builder.pizza;

import java.util.ArrayList;
import java.util.List;

public class ItalianPizzaBuilder implements PizzaBuilder {

    private String dough;
    private String sauce;

    private final List<String> toppings = new ArrayList<>();

    @Override
    public void reset() {
       this.dough = null;
       this.sauce = null;
       this.toppings.clear();
    }

    @Override
    public void buildDough(String dough) {
        this.dough = dough;
    }

    @Override
    public void buildSauce(String sauce) {
        this.sauce = sauce;
    }

    @Override
    public void addTopping(String topping) {
        this.toppings.add(topping);
    }

    public Pizza getResult() {
        if (this.dough == null || this.dough.isBlank()) {
            throw new IllegalStateException("Dough cannot be empty");
        }

        if (this.sauce == null || this.sauce.isBlank()) {
            throw new IllegalStateException("Sauce cannot be empty");
        }

        return new Pizza(dough, sauce, toppings);
    }
}