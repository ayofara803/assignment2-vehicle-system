public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    // Constructor: passes brand and year to Vehicle with super()
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: engine started with the kick starter.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle, Sidecar: " + hasSidecar);
    }
}
