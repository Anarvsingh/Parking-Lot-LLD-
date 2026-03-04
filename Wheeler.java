public abstract class Vehicle {
    private final String licensePlate;
    private final VehicleType type;
    private final int spotsNeeded;

    protected Vehicle(String licensePlate, VehicleType type, int spotsNeeded) {
        this.licensePlate = licensePlate;
        this.type = type;
        this.spotsNeeded = spotsNeeded;
    }

    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
    public int getSpotsNeeded() { return spotsNeeded; }

    // Can this vehicle fit in a spot of given type?
    public abstract boolean canFitIn(SpotType spotType);
}

public class Motorcycle extends Vehicle {
    public Motorcycle(String licensePlate) {
        super(licensePlate, VehicleType.MOTORCYCLE, 1);
    }
    @Override public boolean canFitIn(SpotType spotType) {
        return true; // fits anywhere
    }
}

public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, VehicleType.CAR, 1);
    }
    @Override public boolean canFitIn(SpotType spotType) {
        return spotType == SpotType.COMPACT || spotType == SpotType.LARGE;
    }
}

public class Bus extends Vehicle {
    public Bus(String licensePlate) {
        super(licensePlate, VehicleType.BUS, 5);
    }
    @Override public boolean canFitIn(SpotType spotType) {
        return spotType == SpotType.LARGE;
    }
}