package nl.jase.patterns.creational.builder.pizza;

import java.util.List;

public record Pizza(
    String dough,
    String sauce,
    List<String> toppings
) {

    public Pizza {
        toppings = List.copyOf(toppings);
    }
}