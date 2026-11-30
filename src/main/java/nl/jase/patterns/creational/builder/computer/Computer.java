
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

        private final String cpu;
        private final int ram;
        private final int storage;

        private String graphicsCard;
        private boolean wifi;

        public Builder(String cpu, int ram, int storage) {
            this.cpu = cpu;
            this.ram = ram;
            this. storage = storage;

        }

        public Builder graphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public Builder wifi(boolean wifi) {
            this.wifi = wifi;
            return this;
        }

        public Computer build() {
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
