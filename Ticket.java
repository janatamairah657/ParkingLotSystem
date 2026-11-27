
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class Ticket {

    private static int nextTicketId = 1;

    private int ticketId;
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    private static final double HOURLY_RATE = 5.0;

    // Constructor
    public Ticket(Vehicle vehicle) {

        this.ticketId = nextTicketId++;
        this.vehicle = vehicle;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
        this.fee = 0.0;
    }

    // Close ticket and calculate fee
    public void closeTicket() {

        if (exitTime != null) {
            System.out.println("Ticket is already closed!");
            return;
        }

        exitTime = LocalDateTime.now();

        long minutes = Duration.between(
                entryTime, exitTime
        ).toMinutes();

        long hours = Math.max(1, (minutes + 59) / 60);

        fee = hours * HOURLY_RATE;
    }

    // Getters
    public int getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getFee() {
        return fee;
    }

    // Display ticket
    public void displayTicket() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        System.out.println("\n===== PARKING TICKET =====");

        System.out.println("Ticket ID: " + ticketId);

        System.out.println("Vehicle Number: "
                + vehicle.getVehicleNumber());

        System.out.println("Entry Time: "
                + entryTime.format(formatter));

        System.out.println("Exit Time: "
                + exitTime.format(formatter));

        System.out.println("Parking Fee: " + fee);
    }
}
