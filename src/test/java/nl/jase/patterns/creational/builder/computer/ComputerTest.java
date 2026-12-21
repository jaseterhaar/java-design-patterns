
package nl.jase.patterns.creational.builder.computer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ComputerTest {

    private static final String CPU = "Intel i7";
    private static final String GRAPHICS_CARD = "RTX 4070";

    private static final int MIN_RAM = 4;
    private static final int MIN_STORAGE = 128;
    private static final int MIN_RAM_WITH_GRAPHICS_CARD = 16;

    @Test
    void shouldBuildComputerWithRequiredProperties() {
        Computer computer = new Computer.Builder(
            CPU, 16, 512)
            .build();

        assertAll(
            () -> assertEquals(CPU, computer.getCpu()),
            () -> assertEquals(16, computer.getRam()),
            () -> assertEquals(512, computer.getStorage())
        );
    }

    @Test
    void shouldBuildComputerWithOptionalProperties() {
        Computer computer = new Computer.Builder(
            CPU, 32, 1000)
            .graphicsCard(GRAPHICS_CARD)
            .wifi(true)
            .build();

        assertAll(
            () -> assertEquals(
                GRAPHICS_CARD, computer.getGraphicsCard()),
            () -> assertTrue(computer.isWifi())
        );
    }

    @Test
    void shouldUseDefaultsForOptionalProperties() {
        Computer computer = new Computer.Builder(
            CPU, 16, 512)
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
            () -> new Computer.Builder(CPU, ram, 512)
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {-128, 0, 64, 127})
    void shouldRejectInvalidStorage(int storage) {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Computer.Builder(CPU, 16, storage)
        );
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidGraphicsCard(String graphicsCard) {
        Computer.Builder builder =
            new Computer.Builder(CPU, 16, 512);

        assertThrows(
            IllegalArgumentException.class,
            () -> builder.graphicsCard(graphicsCard)
        );
    }

    @Test
    void shouldRejectGraphicsCardWithInsufficientRam() {
        Computer.Builder builder =
            new Computer.Builder(CPU, 8, 512)
                .graphicsCard(GRAPHICS_CARD);

        assertThrows(
            IllegalStateException.class,
            builder::build
        );
    }

    @Test
    void shouldAllowMinimumRequiredProperties() {
        Computer computer = new Computer.Builder(CPU, MIN_RAM, MIN_STORAGE).build();

        assertEquals(CPU, computer.getCpu());
        assertEquals(MIN_RAM, computer.getRam());
        assertEquals(MIN_STORAGE, computer.getStorage());
    }

    @Test
    void shouldAllowGraphicsCardWithMinimumRequiredRam() {
        Computer computer =
            new Computer.Builder(CPU, MIN_RAM_WITH_GRAPHICS_CARD, MIN_STORAGE)
                .graphicsCard(GRAPHICS_CARD)
                .build();

        assertAll(
            () -> assertEquals(MIN_RAM_WITH_GRAPHICS_CARD, computer.getRam()),
            () -> assertEquals(
                GRAPHICS_CARD, computer.getGraphicsCard())
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 8, 15})
    void shouldRejectGraphicsCardWithInsufficientRam(int ram) {
        Computer.Builder builder =
            new Computer.Builder(CPU, ram, 512)
                .graphicsCard(GRAPHICS_CARD);

        assertThrows(
            IllegalStateException.class,
            builder::build
        );
    }
}
