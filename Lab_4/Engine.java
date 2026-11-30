package Lab_4;

public class Engine {
    private final String serialNumber;
    private int power;
    private final double volume;
    private final String fuelType;
    private final int cylinders;

    public Engine(String serialNumber, int power, double volume, String fuelType, int cylinders) {
        this.serialNumber = serialNumber;
        this.power = power;
        this.volume = volume;
        this.fuelType = fuelType;
        this.cylinders = cylinders;
    }

    public String getSerialNumber() { return serialNumber; }
    public int getPower() { return power; }
    public void setPower(int power) { if (power > 0) this.power = power; }
    public double getVolume() { return volume; }
    public String getFuelType() { return fuelType; }
    public int getCylinders() { return cylinders; }

    @Override
    public String toString() {
        return String.format("Двигатель №%s (%d л.с., %.1f л, %s, %d цил.)",
                serialNumber, power, volume, fuelType, cylinders);
    }
}
