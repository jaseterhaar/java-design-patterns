package nl.jase.patterns.creational.builder.pizza;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void shouldProtectToppingsFromExternalChanges() {
        List<String> toppings = new ArrayList<>();
        toppings.add("Mozzarella");

        Pizza pizza = new Pizza(
            "Thin", "Tomato", toppings
        );

        toppings.add("Pepperoni");

        assertEquals(
            List.of("Mozzarella"),
            pizza.toppings()
        );
    }

    @Test
    void shouldNotAllowModificationOfToppings() {
        Pizza pizza = new Pizza(
            "Thin",
            "Tomato",
            new ArrayList<>(List.of("Mozzarella"))
        );

        assertThrows(
            UnsupportedOperationException.class,
            () -> pizza.toppings().add("Pepperoni")
        );
    }
}