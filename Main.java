import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ParkingLot parkingLot = new ParkingLot(5);

        int choice = 0;

        do {

            System.out.println("\n===== PARKING LOT SYSTEM =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. Display Parking Spots");
            System.out.println("4. Display Parked Vehicles");
            System.out.println("5. Available Spots Count");
            System.out.println("6. Search Vehicle");
            System.out.println("7. Exit Program");

            System.out.print("\nChoose an option: ");

            if (!input.hasNextLine()) {
                System.out.println("\nInput closed. Program terminated.");
                break;
            }

            try {
                choice = Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Enter a number.");
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.println("\n===== VEHICLE ENTRY =====");

                    System.out.println("1. Car");
                    System.out.println("2. Motorcycle");
                    System.out.println("3. Truck");

                    System.out.print("Choose vehicle type: ");

                    try {

                        int type = Integer.parseInt(input.nextLine().trim());

                        if (type < 1 || type > 3) {
                            System.out.println("Invalid vehicle type!");
                            break;
                        }

                        System.out.print("Enter vehicle number: ");
                        String number = input.nextLine().trim();

                        if (number.isEmpty()) {
                            System.out.println("Vehicle number cannot be empty!");
                            break;
                        }

                        System.out.print("Enter vehicle color: ");
                        String color = input.nextLine().trim();

                        if (color.isEmpty()) {
                            System.out.println("Vehicle color cannot be empty!");
                            break;
                        }

                        Vehicle vehicle = null;

                        switch (type) {

                            case 1:

                                System.out.print("Enter number of doors: ");

                                int doors = Integer.parseInt(input.nextLine().trim());

                                if (doors <= 0) {
                                    System.out.println("Invalid number of doors!");
                                    break;
                                }

                                vehicle = new Car(number, color, doors);
                                break;

                            case 2:

                                System.out.print("Does it have a sidecar? (true/false): ");

                                String answer = input.nextLine().trim();

                                if (!answer.equalsIgnoreCase("true")
                                        && !answer.equalsIgnoreCase("false")) {

                                    System.out.println("Please enter true or false!");
                                    break;
                                }

                                boolean sidecar = Boolean.parseBoolean(answer);

                                vehicle = new Motorcycle(number, color, sidecar);
                                break;

                            case 3:

                                System.out.print("Enter load capacity: ");

                                double capacity = Double.parseDouble(input.nextLine().trim());

                                if (!Double.isFinite(capacity) || capacity <= 0) {
                                    System.out.println("Invalid load capacity!");
                                    break;
                                }

                                vehicle = new Truck(number, color, capacity);
                                break;
                        }

                        if (vehicle != null) {
                            parkingLot.parkVehicle(vehicle);
                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid input! Please enter valid numbers.");

                    } catch (java.util.NoSuchElementException e) {

                        System.out.println("Input ended unexpectedly.");
                        choice = 7;
                    }

                    break;

                case 2:

                    System.out.println("\n===== VEHICLE EXIT =====");

                    System.out.print("Enter vehicle number: ");

                    String exitNumber = input.nextLine().trim();

                    if (exitNumber.isEmpty()) {
                        System.out.println("Vehicle number cannot be empty!");
                    } else {
                        parkingLot.exitVehicleByPlate(exitNumber);
                    }

                    break;

                case 3:

                    System.out.println("\n===== PARKING STATUS =====");

                    parkingLot.displayAvailableSpots();

                    break;

                case 4:

                    System.out.println("\n===== PARKED VEHICLES =====");

                    parkingLot.displayParkedVehicles();

                    break;

                case 5:

                    System.out.println("\n===== AVAILABLE SPOTS =====");

                    System.out.println(
                            "Available Spots: "
                            + parkingLot.getAvailableSpotsCount()
                    );

                    break;

                case 6:

                    System.out.println("\n===== SEARCH VEHICLE =====");

                    System.out.print("Enter vehicle number: ");

                    String searchNumber = input.nextLine().trim();

                    if (searchNumber.isEmpty()) {
                        System.out.println("Vehicle number cannot be empty!");
                    } else {
                        parkingLot.searchVehicleByPlate(searchNumber);
                    }

                    break;

                case 7:

                    System.out.println("\nThank you for using Parking Lot System!");
                    break;

                default:

                    System.out.println("Invalid option! Please try again.");
            }

        } while (choice != 7);

        // Do not close Scanner because it uses System.in
    }
}