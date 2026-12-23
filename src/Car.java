public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // sends brand and year to Vehicle
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: engine started with a key turn.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // first run the version from Vehicle
        System.out.println("Type: Car, Doors: " + doors + ", Fuel: " + fuelType);
    }
}