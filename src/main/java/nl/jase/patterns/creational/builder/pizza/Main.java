package nl.jase.patterns.creational.builder.pizza;

public class Main {

    static void main() {
        PizzaDirector director = new PizzaDirector();

        ItalianPizzaBuilder builder = new ItalianPizzaBuilder();

        director.constructMargherita(builder);
        Pizza margherita = builder.getResult();

        director.constructPepperoni(builder);
        Pizza pepperoni = builder.getResult();

        director.constructVegetarian(builder);
        Pizza vegetarian = builder.getResult();

        System.out.println("Margherita:");
        System.out.println(margherita);

        System.out.println("Pepperoni:");
        System.out.println(pepperoni);

        System.out.println("Vegetarian:");
        System.out.println(vegetarian);
    }
}