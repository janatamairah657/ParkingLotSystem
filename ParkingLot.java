
public class ParkingLot {

    private ParkingSpot[] spots;

    // Constructor
    public ParkingLot(int size) {

        spots = new ParkingSpot[size];

        for (int i = 0; i < size; i++) {
            spots[i] = new ParkingSpot(i + 1);
        }
    }

    // Display parking spots
    public void displayAvailableSpots() {

        System.out.println("===== PARKING SPOTS =====");

        for (ParkingSpot spot : spots) {

            String status = spot.isOccupied()
                    ? "Occupied" : "Available";

            System.out.println(
                    "Spot " + spot.getSpotNumber() + ": " + status
            );
        }
    }

    // Park vehicle
    public void parkVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            System.out.println("Invalid vehicle!");
            return;
        }

        // Check duplicate vehicle number
        for (ParkingSpot spot : spots) {

            if (spot.isOccupied()
                    && spot.getParkedVehicle().getVehicleNumber()
                    .equals(vehicle.getVehicleNumber())) {

                System.out.println("This vehicle is already parked!");
                return;
            }
        }

        // Find available spot
        for (ParkingSpot spot : spots) {

            if (!spot.isOccupied()) {

                spot.parkVehicle(vehicle);

                System.out.println(
                        "Assigned Spot: " + spot.getSpotNumber()
                );

                return;
            }
        }

        System.out.println("Sorry! Parking Lot is Full.");
    }

    // Exit vehicle by spot number
    public void exitVehicle(int spotNumber) {

        if (spotNumber >= 1 && spotNumber <= spots.length) {

            spots[spotNumber - 1].exitVehicle();

        } else {

            System.out.println("Invalid parking spot number!");
        }
    }

    // Exit vehicle by plate number
    public void exitVehicleByPlate(String plateNumber) {

        for (ParkingSpot spot : spots) {

            if (spot.isOccupied()
                    && spot.getParkedVehicle()
                    .getVehicleNumber().equals(plateNumber)) {

                spot.exitVehicle();
                return;
            }
        }

        System.out.println("Vehicle not found!");
    }

    // Display parked vehicles
    public void displayParkedVehicles() {

        boolean found = false;

        for (ParkingSpot spot : spots) {

            if (spot.isOccupied()) {

                System.out.println(
                        "Spot " + spot.getSpotNumber()
                        + " - "
                        + spot.getParkedVehicle()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No vehicles parked.");
        }
    }

    // Count available spots
    public int getAvailableSpotsCount() {

        int count = 0;

        for (ParkingSpot spot : spots) {

            if (!spot.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    // Search vehicle by plate number
    public void searchVehicleByPlate(String plateNumber) {

        for (ParkingSpot spot : spots) {

            if (spot.isOccupied()
                    && spot.getParkedVehicle()
                    .getVehicleNumber().equals(plateNumber)) {

                System.out.println("\nVehicle found!");

                System.out.println(
                        "Parking Spot: " + spot.getSpotNumber()
                );

                spot.getParkedVehicle().displayInfo();

                return;
            }
        }

        System.out.println("Vehicle not found!");
    }
}
