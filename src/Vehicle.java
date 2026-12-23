public class Vehicle {
    // protected: visible in this class and in its subclasses
    protected String brand;
    protected int year;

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
}
