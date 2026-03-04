public class ParkingLotDemo {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(3, 30); // 3 floors, 30 spots each

        Vehicle car1 = new Car("KA-01-1234");
        Vehicle moto = new Motorcycle("MH-05-9999");
        Vehicle bus = new Bus("DL-07-BUS001");

        lot.parkVehicle(car1).ifPresent(t -> System.out.println("Parked Car, Ticket: " + t.getTicketId()));
        lot.parkVehicle(moto).ifPresent(t -> System.out.println("Parked Motorcycle, Ticket: " + t.getTicketId()));
        lot.parkVehicle(bus).ifPresentOrElse(
            t -> System.out.println("Parked Bus, Ticket: " + t.getTicketId()),
            () -> System.out.println("Bus could not be parked")
        );

        lot.printStatus();

        // Unpark example
        // lot.unparkVehicle("TKT-1234567890"); // use actual ticketId from above
    }
}