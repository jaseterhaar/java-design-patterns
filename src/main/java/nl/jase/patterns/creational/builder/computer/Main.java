
package nl.jase.patterns.creational.builder.computer;

public class Main {

    static void main() {

        Computer gamingComputer = new Computer.Builder(
            "Intel i7", 32, 1000)
            .graphicsCard("RTX 4070")
            .wifi(true)
            .build();

        Computer officeComputer = new Computer.Builder(
            "Intel i5", 16, 512)
            .wifi(true)
            .build();

        System.out.println("Gaming PC:");
        System.out.println(gamingComputer.getCpu());
        System.out.println(gamingComputer.getGraphicsCard());
        System.out.println(gamingComputer.isWifi());

        System.out.println("Office PC:");
        System.out.println(officeComputer.getCpu());
        System.out.println(officeComputer.getGraphicsCard());
        System.out.println(officeComputer.isWifi());
    }
}
