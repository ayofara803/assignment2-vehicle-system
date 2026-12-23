public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    // Constructor: passes brand and year to Vehicle with super()
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // sends brand and year to Vehicle
        this.doors = doors;
        this.fuelType = fuelType;
    }

    // Overrides the abstract method with a car-specific message
    @Override
    public void startEngine() {
        System.out.println(brand + " car: engine started with a key turn.");
    }

    // Overrides stopEngine()
    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped.");
    }

    // Overrides displayInfo(): prints the common info, then the car details
    @Override
    public void displayInfo() {
        super.displayInfo(); // first run the version from Vehicle
        System.out.println("Type: Car, Doors: " + doors + ", Fuel: " + fuelType);
    }
}