
public class Vehicle {

    private String vehicleNumber;
    private String vehicleType;
    private String color;

    public Vehicle(String vehicleNumber, String vehicleType, String color) {

        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.color = color;
    }

    // Getters
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getPlateNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public String getColor() {
        return color;
    }

    // Display vehicle information
    public void displayInfo() {

        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Color: " + color);
    }

    @Override
    public String toString() {

        return "Vehicle Number: " + vehicleNumber
                + ", Type: " + vehicleType
                + ", Color: " + color;
    }
}
