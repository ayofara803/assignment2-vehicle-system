// Main program: creates vehicles and drivers, then tests them with an array
public class Main {
    public static void main(String[] args) {
        // 1. Create vehicles
        Car car = new Car("Toyota", 2022, 4 , "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2020, false);
        Truck truck = new Truck("Volvo", 2019, 12.5, 3);
        Car spareCar = new Car("Honda", 2018, 2, "Hybrid"); // no driver: tests null safety

        // 2. Create drivers
        Driver driver1 = new Driver("Aidar Nurlanov", "KZ-123456");
        Driver driver2 = new Driver("Dana Sarsen", "KZ-654321");

        // 3. Assign drivers (driver1 drives two vehicles = aggregation)
        car.setDriver(driver1);
        truck.setDriver(driver1);
        motorcycle.setDriver(driver2);

        // 4. One array can hold all vehicle types
        Vehicle[] vehicles = {car, motorcycle, truck, spareCar};

        // 5. Loop through the array
        System.out.println("===== VEHICLES =====");
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("--- Vehicle " + (i + 1) + " ---");
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
        }

        // 6. Show the driver of each vehicle
        System.out.println();
        System.out.println("===== DRIVERS =====");
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("Vehicle " + (i + 1) + " -> ");
            vehicles[i].displayDriver();
        }
    }
}
