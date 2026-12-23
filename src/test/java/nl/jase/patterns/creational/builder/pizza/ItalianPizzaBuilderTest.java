package nl.jase.patterns.creational.builder.pizza;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ItalianPizzaBuilderTest {

    @Test
    void shouldBuildPizza() {
        ItalianPizzaBuilder builder = buildFullPizza();

        Pizza pizza = builder.getResult();

        assertAll(
            () -> assertEquals("Thin", pizza.dough()),
            () -> assertEquals("Tomato", pizza.sauce()),
            () -> assertEquals(List.of("Mozzarella"), pizza.toppings())
        );
    }

    @Test
    void shouldRejectPizzaWithoutDough() {
        ItalianPizzaBuilder builder = new ItalianPizzaBuilder();

        builder.buildSauce("Tomato");

        assertThrows(IllegalStateException.class, builder::getResult);
    }

    @Test
    void shouldRejectPizzaWithoutSauce() {
        ItalianPizzaBuilder builder = new ItalianPizzaBuilder();

        builder.buildDough("Thin");

        assertThrows(IllegalStateException.class, builder::getResult);
    }

    @Test
    void shouldResetBuilder() {
        ItalianPizzaBuilder builder = buildFullPizza();
        builder.reset();
        assertThrows(IllegalStateException.class, builder::getResult);
        builder.buildDough("Thick");
        builder.buildSauce("Tomato");

        assertEquals(List.of(), builder.getResult().toppings());
    }

    private ItalianPizzaBuilder buildFullPizza() {
        ItalianPizzaBuilder builder = new ItalianPizzaBuilder();
        builder.buildSauce("Tomato");
        builder.buildDough("Thin");
        builder.addTopping("Mozzarella");

        return builder;
    }
}