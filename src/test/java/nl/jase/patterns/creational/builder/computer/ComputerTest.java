
package nl.jase.patterns.creational.builder.computer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComputerTest {

    @Test
    void shouldBuildComputerWithRequiredProperties() {
        Computer computer = new Computer.Builder(
            "Intel i5", 16, 512)
            .build();

        assertAll(
            () -> assertEquals("Intel i5", computer.getCpu()),
            () -> assertEquals(16, computer.getRam()),
            () -> assertEquals(512, computer.getStorage())
        );
    }

    @Test
    void shouldBuildComputerWithOptionalProperties() {
        Computer computer = new Computer.Builder(
            "Intel i7", 32, 1000)
            .graphicsCard("RTX 4070")
            .wifi(true)
            .build();

        assertAll(
            () -> assertEquals(
                "RTX 4070", computer.getGraphicsCard()),
            () -> assertTrue(computer.isWifi())
        );
    }

    @Test
    void shouldUseDefaultsForOptionalProperties() {
        Computer computer = new Computer.Builder(
            "AMD Ryzen 5", 16, 512)
            .build();

        assertAll(
            () -> assertNull(computer.getGraphicsCard()),
            () -> assertFalse(computer.isWifi())
        );
    }

    @Test
    void shouldBuildIndependentComputers() {
        Computer.Builder builder = new Computer.Builder("Intel i7", 32, 1000);

        Computer computer1 = builder
            .graphicsCard("RTX 4070")
            .wifi(true)
            .build();

        Computer computer2 = builder
            .graphicsCard("RTX 4090")
            .wifi(false)
            .build();

        assertAll(
            () -> assertNotSame(computer1, computer2),
            () -> assertEquals(
                "RTX 4070", computer1.getGraphicsCard()),
            () -> assertEquals(
                "RTX 4090", computer2.getGraphicsCard()),
            () -> assertTrue(computer1.isWifi()),
            () -> assertFalse(computer2.isWifi())
        );


    }
}
