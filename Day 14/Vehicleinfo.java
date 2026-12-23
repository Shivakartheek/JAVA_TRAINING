class Vehicle {
    String brand;
    int speed;
    Vehicle(String b, int s) {
        brand = b;
        speed = s;
    }
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}
class Car extends Vehicle {
    int numberOfDoors;
    Car(String b, int s, int d) {
        super(b, s);
        numberOfDoors = d;
    }
    @Override
    void displayDetails() {
        System.out.println("Car Details:");
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}
class Bike extends Vehicle {
    String bikeType;
    Bike(String b, int s, String t) {
        super(b, s);
        bikeType = t;
    }

    @Override
    void displayDetails() {
        System.out.println("Bike Details:");
        super.displayDetails();
        System.out.println("Bike Type: " + bikeType);
    }
}
class Vehicleinfo {
    public static void main(String[] args) {
        Car c = new Car("Toyota", 180, 4);
        Bike b = new Bike("Yamaha", 120, "Sports");
        c.displayDetails();
        System.out.println();
        b.displayDetails();
    }
}