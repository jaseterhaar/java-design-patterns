package nl.jase.patterns.creational.builder.pizza;

public class PizzaDirector {

    public void constructMargherita(PizzaBuilder builder) {
        builder.reset();
        builder.buildDough("Thin");
        builder.buildSauce("Tomato");
        builder.addTopping("Mozzarella");
        builder.addTopping("Basil");
    }

    public void constructPepperoni(PizzaBuilder builder) {
        builder.reset();
        builder.buildDough("Thin");
        builder.buildSauce("Tomato");
        builder.addTopping("Mozzarella");
        builder.addTopping("Pepperoni");
    }

    public void constructVegetarian(PizzaBuilder builder) {
        builder.reset();
        builder.buildDough("Thick");
        builder.buildSauce("Tomato");
        builder.addTopping("Mozzarella");
        builder.addTopping("Mushrooms");
        builder.addTopping("Bell pepper");
        builder.addTopping("Olives");
    }
}