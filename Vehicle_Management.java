class Vehicle {
    String brand;
    int speed;

    void start() {
        System.out.println("Vehicle Started");
    }

    void stop() {
        System.out.println("Vehicle Stopped");
    }
}

class Car extends Vehicle {
    int numberOfDoors;

    void carDetails() {
        System.out.println("Car Doors: " + numberOfDoors);
    }
}

class Bike extends Vehicle {
    boolean hasGear;

    void bikeDetails() {
        System.out.println("Bike Gear: " + hasGear);
    }
}

class Truck extends Vehicle {
    int loadCapacity;

    void truckDetails() {
        System.out.println("Truck Load: " + loadCapacity);
    }
}

class Main {
    public static void main(String[] args) {

        Car c = new Car();
        c.brand = "BMW";
        c.speed = 120;
        c.numberOfDoors = 4;
        c.start();
        c.carDetails();
        c.stop();

        Bike b = new Bike();
        b.brand = "Honda";
        b.speed = 80;
        b.hasGear = true;
        b.start();
        b.bikeDetails();
        b.stop();

        Truck t = new Truck();
        t.brand = "Tata";
        t.speed = 60;
        t.loadCapacity = 5000;
        t.start();
        t.truckDetails();
        t.stop();
    }
}
