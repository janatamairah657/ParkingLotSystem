
public class Car extends Vehicle {

    private int numberOfDoors;

    // Constructor
    public Car(String vehicleNumber, String color, int numberOfDoors) {

        super(vehicleNumber, "Car", color);

        this.numberOfDoors = numberOfDoors;
    }

    // Getter
    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    // Setter
    public void setNumberOfDoors(int numberOfDoors) {

        if (numberOfDoors > 0) {
            this.numberOfDoors = numberOfDoors;
        } else {
            System.out.println("Invalid number of doors!");
        }
    }

    // Display car information
    public void displayCarInfo() {

        displayInfo();

        System.out.println("Number of Doors: " + numberOfDoors);
    }

    // Override toString
    @Override
    public String toString() {

        return super.toString()
                + ", Number of Doors: " + numberOfDoors;
    }
}
