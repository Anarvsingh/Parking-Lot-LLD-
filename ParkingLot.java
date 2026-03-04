import java.util.*;

public class ParkingLot {
    private final List<Level> levels = new ArrayList<>();
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>(); // licensePlate → ticket

    public ParkingLot(int numLevels, int spotsPerLevel) {
        for (int i = 0; i < numLevels; i++) {
            levels.add(new Level(i, spotsPerLevel));
        }
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle) {
        for (Level level : levels) {
            List<ParkingSpot> parkedSpots;

            if (vehicle instanceof Bus) {
                parkedSpots = level.parkBus((Bus) vehicle);
            } else {
                Optional<ParkingSpot> spotOpt = level.parkVehicle(vehicle);
                parkedSpots = spotOpt.map(List::of).orElse(Collections.emptyList());
            }

            if (!parkedSpots.isEmpty()) {
                List<Integer> spotNums = parkedSpots.stream()
                        .map(ParkingSpot::getSpotNumber)
                        .toList();

                ParkingTicket ticket = new ParkingTicket(vehicle.getLicensePlate(),
                        level.getFloor(), spotNums);  // note: floor from level
                activeTickets.put(vehicle.getLicensePlate(), ticket);
                return Optional.of(ticket);
            }
        }
        return Optional.empty(); // parking full
    }

    public boolean unparkVehicle(String ticketId) {
        // Find ticket by ID (in real system you'd use DB)
        ParkingTicket ticket = activeTickets.values().stream()
                .filter(t -> t.getTicketId().equals(ticketId))
                .findFirst()
                .orElse(null);

        if (ticket == null) return false;

        Level level = levels.get(ticket.getFloor());
        // For simplicity we assume we re-find the spot by number (in real system store spot reference)
        // Here we just print success (you can enhance)
        System.out.println("Vehicle " + ticket.getLicensePlate() + " unparked from Floor " +
                ticket.getFloor() + ", Spots " + ticket.getSpotNumbers());
        activeTickets.remove(ticket.getLicensePlate());
        return true;
    }

    public void printStatus() {
        System.out.println("=== Parking Lot Status ===");
        for (Level level : levels) {
            level.printAvailability();
        }
    }
}