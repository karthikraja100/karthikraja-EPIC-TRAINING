package rental;
public class Vehicle {
    private String vehicleId;
    private String category;
    private String brand;
    private String model;
    private double rentalPrice;
    private boolean isAvailable;

    // Constructor
    public Vehicle(String vehicleId, String category, String brand, String model, double rentalPrice) {
        this.vehicleId = vehicleId;
        this.category = category;
        this.brand = brand;
        this.model = model;
        this.rentalPrice = rentalPrice;
        this.isAvailable = true; // Initially, the vehicle is available
    }

    // Getters
    public String getVehicleId() { return vehicleId; }
    public String getCategory() { return category; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getRentalPrice() { return rentalPrice; }
    public boolean isAvailable() { return isAvailable; }

    // Methods to rent and return a vehicle
    public void rentVehicle() { this.isAvailable = false; }
    public void returnVehicle() { this.isAvailable = true; }

    @Override
    public String toString() {
        return String.format("ID: %s, Category: %s, Brand: %s, Model: %s, Price: %.2f, Available: %s",
                vehicleId, category, brand, model, rentalPrice, isAvailable ? "Yes" : "No");
    }
}
