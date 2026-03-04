public class ParkingSpot {
    private final int row;
    private final int spotNumber;
    private final SpotType type;
    private Vehicle vehicle;   // null = available

    public ParkingSpot(int row, int spotNumber, SpotType type) {
        this.row = row;
        this.spotNumber = spotNumber;
        this.type = type;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public boolean canFitVehicle(Vehicle v) {
        return isAvailable() && v.canFitIn(type);
    }

    public boolean park(Vehicle v) {
        if (canFitVehicle(v)) {
            this.vehicle = v;
            return true;
        }
        return false;
    }

    public Vehicle removeVehicle() {
        Vehicle v = this.vehicle;
        this.vehicle = null;
        return v;
    }

    public int getRow() { return row; }
    public int getSpotNumber() { return spotNumber; }
    public SpotType getType() { return type; }
}