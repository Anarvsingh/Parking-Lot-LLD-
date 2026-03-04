import java.util.*;

public class Level {
    private final int floor;
    private final List<ParkingSpot> spots = new ArrayList<>();

    public Level(int floor, int numSpots) {
        this.floor = floor;
        // Example distribution: 20% small, 40% compact, 40% large
        int small = (int)(numSpots * 0.2);
        int compact = (int)(numSpots * 0.4);
        int large = numSpots - small - compact;

        int spotNum = 1;
        for (int i = 0; i < small; i++)   spots.add(new ParkingSpot(floor, spotNum++, SpotType.SMALL));
        for (int i = 0; i < compact; i++) spots.add(new ParkingSpot(floor, spotNum++, SpotType.COMPACT));
        for (int i = 0; i < large; i++)   spots.add(new ParkingSpot(floor, spotNum++, SpotType.LARGE));
    }

    // Try to park normal vehicle (Motorcycle/Car)
    public Optional<ParkingSpot> parkVehicle(Vehicle vehicle) {
        for (ParkingSpot spot : spots) {
            if (spot.park(vehicle)) {
                return Optional.of(spot);
            }
        }
        return Optional.empty();
    }

    // Special logic for Bus (5 consecutive large spots)
    public List<ParkingSpot> parkBus(Bus bus) {
        for (int i = 0; i <= spots.size() - bus.getSpotsNeeded(); i++) {
            boolean canPark = true;
            List<ParkingSpot> candidateSpots = new ArrayList<>();

            for (int j = 0; j < bus.getSpotsNeeded(); j++) {
                ParkingSpot spot = spots.get(i + j);
                if (!spot.canFitVehicle(bus) || spot.getType() != SpotType.LARGE) {
                    canPark = false;
                    break;
                }
                candidateSpots.add(spot);
            }

            if (canPark) {
                for (ParkingSpot spot : candidateSpots) {
                    spot.park(bus);
                }
                return candidateSpots;
            }
        }
        return Collections.emptyList();
    }

    public void unparkVehicle(ParkingSpot spot) {
        spot.removeVehicle();
    }

    public void printAvailability() {
        System.out.println("Floor " + floor + " availability:");
        long available = spots.stream().filter(ParkingSpot::isAvailable).count();
        System.out.println("  Available spots: " + available + "/" + spots.size());
    }
}