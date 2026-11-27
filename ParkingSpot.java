
public class ParkingSpot {

    private int spotNumber;
    private boolean isOccupied;
    private Vehicle parkedVehicle;
    private Ticket currentTicket;

    // Constructor
    public ParkingSpot(int spotNumber) {

        if (spotNumber <= 0) {
            throw new IllegalArgumentException(
                    "Invalid parking spot number!"
            );
        }

        this.spotNumber = spotNumber;
        this.isOccupied = false;
        this.parkedVehicle = null;
        this.currentTicket = null;
    }

    // Getters
    public int getSpotNumber() {
        return spotNumber;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public Ticket getCurrentTicket() {
        return currentTicket;
    }

    // Park a vehicle
    public void parkVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            System.out.println("Invalid vehicle!");
            return;
        }

        if (isOccupied) {
            System.out.println("This parking spot is occupied!");
            return;
        }

        parkedVehicle = vehicle;
        isOccupied = true;

        currentTicket = new Ticket(vehicle);

        System.out.println("Vehicle parked successfully!");
        System.out.println("Ticket created successfully!");
    }

    // Exit vehicle and calculate parking fee
    public void exitVehicle() {

        if (!isOccupied) {
            System.out.println("This parking spot is empty!");
            return;
        }

        if (currentTicket != null) {

            currentTicket.closeTicket();
            currentTicket.displayTicket();
        }

        parkedVehicle = null;
        currentTicket = null;
        isOccupied = false;

        System.out.println("Vehicle exited successfully!");
    }

    // Remove vehicle without ticket processing
    public void removeVehicle() {

        if (!isOccupied) {
            System.out.println("This parking spot is already empty!");
            return;
        }

        parkedVehicle = null;
        currentTicket = null;
        isOccupied = false;

        System.out.println("Vehicle removed successfully!");
    }

    // Display parking spot information
    @Override
    public String toString() {

        return "Spot Number: " + spotNumber
                + ", Status: "
                + (isOccupied ? "Occupied" : "Available");
    }
}
