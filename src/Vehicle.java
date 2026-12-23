public abstract class Vehicle {
    // protected: visible in this class and in its subclasses
    protected String brand;
    protected int year;
    // Each vehicle has a driver (can be null if nobody is assigned)
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }


    // Abstract methods have no body: every subclass must write its own version
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method: all subclasses inherit it
    public void displayInfo() {
        System.out.println("Vehicle: " + getBrandAndYear());
    }

    // No modifier = default access (visible only inside the same package)
    String getBrandAndYear() {
        return brand + ", " + year;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Safe version: checks for null before using the driver
    public void displayDriver(){
        if (driver == null) {
            System.out.println("No driver assigned to this vehicle.");
        } else {
            driver.displayDriverInfo();
        }
    }
}
