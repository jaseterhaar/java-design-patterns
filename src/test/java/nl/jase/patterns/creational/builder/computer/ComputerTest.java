
package nl.jase.patterns.creational.builder.computer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ComputerTest {

    private final String cpu = "Intel i7";
    private final String graphicsCard = "RTX 4070";

    @Test
    void shouldBuildComputerWithRequiredProperties() {
        Computer computer = new Computer.Builder(
            cpu, 16, 512)
            .build();

        assertAll(
            () -> assertEquals(cpu, computer.getCpu()),
            () -> assertEquals(16, computer.getRam()),
            () -> assertEquals(512, computer.getStorage())
        );
    }

    @Test
    void shouldBuildComputerWithOptionalProperties() {
        Computer computer = new Computer.Builder(
            cpu, 32, 1000)
            .graphicsCard(graphicsCard)
            .wifi(true)
            .build();

        assertAll(
            () -> assertEquals(
                graphicsCard, computer.getGraphicsCard()),
            () -> assertTrue(computer.isWifi())
        );
    }

    @Test
    void shouldUseDefaultsForOptionalProperties() {
        Computer computer = new Computer.Builder(
            cpu, 16, 512)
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

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidCpu(String cpu) {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Computer.Builder(cpu, 16, 512)
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {-16, 0, 1, 3})
    void shouldRejectInvalidRam(int ram) {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Computer.Builder(cpu, ram, 512)
        );
    }

    @Test
    void shouldRejectGraphicsCardWithInsufficientRam() {
        Computer.Builder builder =
            new Computer.Builder(cpu, 8, 512)
                .graphicsCard(graphicsCard);

        assertThrows(
            IllegalStateException.class,
            builder::build
        );
    }

    @Test
    void shouldAllowMinimumRequiredProperties() {
        Computer computer = new Computer.Builder(cpu, 4, 128).build();

        assertEquals(cpu, computer.getCpu());
        assertEquals(4, computer.getRam());
        assertEquals(128, computer.getStorage());
    }

    @Test
    void shouldAllowGraphicsCardWithMinimumRequiredRam() {
        Computer computer =
            new Computer.Builder(cpu, 16, 128)
                .graphicsCard(graphicsCard)
                .build();

        assertEquals(graphicsCard, computer.getGraphicsCard());
    }
}
