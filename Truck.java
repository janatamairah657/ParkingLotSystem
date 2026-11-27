
public class Truck extends Vehicle {

    private double loadCapacity;

    // Constructor
    public Truck(String vehicleNumber, String color,
                 double loadCapacity) {

        super(vehicleNumber, "Truck", color);

        if (loadCapacity > 0) {
            this.loadCapacity = loadCapacity;
        } else {
            this.loadCapacity = 1.0;
        }
    }

    // Getter
    public double getLoadCapacity() {
        return loadCapacity;
    }

    // Setter
    public void setLoadCapacity(double loadCapacity) {

        if (loadCapacity > 0) {
            this.loadCapacity = loadCapacity;
        } else {
            System.out.println("Invalid load capacity!");
        }
    }

    // Display truck information
    public void displayTruckInfo() {

        displayInfo();

        System.out.println(
                "Load Capacity: " + loadCapacity + " Tons"
        );
    }

    // Override toString
    @Override
    public String toString() {

        return super.toString()
                + ", Load Capacity: " + loadCapacity + " Tons";
    }
}
