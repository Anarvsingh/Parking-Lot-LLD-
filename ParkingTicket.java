import java.time.LocalDateTime;

public class ParkingTicket {
    private final String ticketId;
    private final String licensePlate;
    private final int floor;
    private final List<Integer> spotNumbers;  // multiple for Bus
    private final LocalDateTime entryTime;

    public ParkingTicket(String licensePlate, int floor, List<Integer> spotNumbers) {
        this.ticketId = "TKT-" + System.currentTimeMillis();
        this.licensePlate = licensePlate;
        this.floor = floor;
        this.spotNumbers = spotNumbers;
        this.entryTime = LocalDateTime.now();
    }

    public String getTicketId() { return ticketId; }
    public String getLicensePlate() { return licensePlate; }
    public int getFloor() { return floor; }
    public List<Integer> getSpotNumbers() { return spotNumbers; }
}