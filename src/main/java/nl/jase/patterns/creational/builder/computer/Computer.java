package nl.jase.patterns.creational.builder.computer;

public final class Computer {

    private final String cpu;
    private final int ram;
    private final int storage;
    private final String graphicsCard;
    private final boolean wifi;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.wifi = builder.wifi;
        this.graphicsCard = builder.graphicsCard;
    }

    public static class Builder {

        private static final int MIN_RAM = 4;
        private static final int MIN_STORAGE = 128;
        private static final int MIN_RAM_WITH_GRAPHICS_CARD = 16;

        private final String cpu;
        private final int ram;
        private final int storage;

        private String graphicsCard;
        private boolean wifi;

        public Builder(String cpu, int ram, int storage) {
            if(cpu == null || cpu.isBlank()) {
                throw new IllegalArgumentException("CPU must not be null or blank");
            }

            if(ram < MIN_RAM) {
                throw new IllegalArgumentException("RAM must be at least 4 GB");
            }

            if(storage < MIN_STORAGE) {
                throw new IllegalArgumentException("Storage must be at least 128 GB");
            }

            this.cpu = cpu;
            this.ram = ram;
            this.storage = storage;

        }

        public Builder graphicsCard(String graphicsCard) {
            if (graphicsCard == null || graphicsCard.isBlank()) {
                throw new IllegalArgumentException("Graphics card must not be null or blank");
            }

            this.graphicsCard = graphicsCard;
            return this;
        }

        public Builder wifi(boolean wifi) {
            this.wifi = wifi;
            return this;
        }

        public Computer build() {
            if(this.graphicsCard != null && this.ram < MIN_RAM_WITH_GRAPHICS_CARD) {
                throw new IllegalStateException("A graphics card requires at least 16 GB of RAM");
            }

            return new Computer(this);
        }
    }

    public String getCpu() {
        return cpu;
    }

    public int getRam() {
        return ram;
    }

    public int getStorage() {
        return storage;
    }

    public boolean isWifi() {
        return wifi;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }
}
