package nl.jase.patterns.creational.builder.pizza;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PizzaDirectorTest {

    private final PizzaDirector director =
        new PizzaDirector();

    private final ItalianPizzaBuilder builder =
        new ItalianPizzaBuilder();

    @Test
    void shouldConstructMargherita() {
        director.constructMargherita(builder);

        Pizza pizza = builder.getResult();

        Pizza expected = new Pizza(
            "Thin",
            "Tomato",
            List.of("Mozzarella", "Basil")
        );

        assertEquals(expected, pizza);
    }

    @Test
    void shouldConstructPepperoni() {
        director.constructPepperoni(builder);

        Pizza pizza = builder.getResult();

        Pizza expected = new Pizza(
            "Thin",
            "Tomato",
            List.of("Mozzarella", "Pepperoni")
        );

        assertEquals(expected, pizza);
    }

    @Test
    void shouldConstructVegetarian() {
        director.constructVegetarian(builder);

        Pizza pizza = builder.getResult();

        Pizza expected = new Pizza(
            "Thick",
            "Tomato",
            List.of("Mozzarella", "Mushrooms", "Bell pepper", "Olives")
        );

        assertEquals(expected, pizza);
    }

    @Test
    void shouldBuildIndependentPizzas() {
        director.constructMargherita(builder);
        Pizza first = builder.getResult();

        director.constructPepperoni(builder);
        Pizza second = builder.getResult();

        assertAll(
            () -> assertNotSame(first, second),

            () -> assertEquals(
                List.of("Mozzarella", "Basil"),
                first.toppings()
            ),

            () -> assertEquals(
                List.of("Mozzarella", "Pepperoni"),
                second.toppings()
            )
        );
    }
}