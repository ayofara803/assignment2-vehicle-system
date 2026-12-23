# Vehicle Management System

## A. Project Overview
This Java project is a small Vehicle Management System. It models different kinds of vehicles (cars, motorcycles and trucks) and the drivers who drive them.

It uses three main OOP ideas:
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend the abstract class `Vehicle`.
- **Abstraction:** `Vehicle` is abstract. It declares `startEngine()` and `stopEngine()` without a body, so every subclass must write its own version.
- **Composition and aggregation:** every `Vehicle` has a `Driver` field. One `Driver` object can be shared by several vehicles.

## B. Class Hierarchy

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        #String brand
        #int year
        -Driver driver
        +startEngine()
        +stopEngine()
        +displayInfo()
        +displayDriver()
    }
    class Car
    class Motorcycle
    class Truck
    class Driver {
        -String name
        -String licenseNumber
        +displayDriverInfo()
    }
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle o-- Driver
```

### Superclass and subclasses
- **Vehicle (abstract):** fields `brand` and `year`, a constructor, two abstract
  methods (`startEngine`, `stopEngine`) and the concrete methods `displayInfo`
  and `displayDriver`.
- **Car:** adds `doors` and `fuelType`.
- **Motorcycle:** adds `hasSidecar`.
- **Truck:** adds `capacity` and `numAxles`.
- Each subclass constructor calls `super(brand, year)`.

### Overridden methods
- `startEngine()` and `stopEngine()` are overridden in all three subclasses, so
  each vehicle prints its own message.
- `displayInfo()` is also overridden. It calls `super.displayInfo()` first and
  then prints the extra fields of the subclass.

### Access modifiers used
- `private`: the fields of `Driver` and the subclass fields (for example `doors`),
  and the `driver` field in `Vehicle`.
- `protected`: `brand` and `year` in `Vehicle`, so subclasses can use them directly.
- default (no modifier): the method `getBrandAndYear()` in `Vehicle`, visible
  only inside the same package.
- `public`: constructors and methods that other classes need to call.

### Driver association
- Composition: each `Vehicle` contains a `Driver` field.
- Aggregation: in `Main`, `driver1` is assigned to both the car and the truck.
- Null safety: `displayDriver()` checks `driver == null` before using it.

## C. How to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
**Vehicles (startEngine, displayInfo, stopEngine):**

![Vehicles output](docs/screenshots/output-vehicles.png)

**Drivers (including a vehicle with no driver):**

![Drivers output](docs/screenshots/output-drivers.png)

## E. Reflection
Inheritance made this project much easier. Instead of writing brand, year and displayInfo() three times, I wrote them once in Vehicle, and Car, Motorcycle and Truck just added their own details. Overriding was my favorite part. In Main I put all vehicles in one array, called startEngine() in a loop, and each vehicle did its own thing. It felt a bit like magic at first.

It wasn't all smooth. My program didn't build at first because I forgot the word abstract in Vehicle. I also got confused about who can see what, so I used protected for brand and year and kept everything else private. The null check for vehicles without a driver was a good lesson too. Next time I'll check for it from the start. I also used default access for one helper method, getBrandAndYear(), which can only be used inside the same package.