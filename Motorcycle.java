
public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    // Constructor
    public Motorcycle(String vehicleNumber, String color,
                      boolean hasSidecar) {

        super(vehicleNumber, "Motorcycle", color);

        this.hasSidecar = hasSidecar;
    }

    // Getter
    public boolean hasSidecar() {
        return hasSidecar;
    }

    // Setter
    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    // Display motorcycle information
    public void displayMotorcycleInfo() {

        displayInfo();

        System.out.println("Has Sidecar: " + hasSidecar);
    }

    // Override toString
    @Override
    public String toString() {

        return super.toString()
                + ", Has Sidecar: " + hasSidecar;
    }
}
