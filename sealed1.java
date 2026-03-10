package app;


sealed class Vehicle permits Car, Bike, Truck {
    void type() {
        System.out.println("Vehicle");
    }
}


final class Car extends Vehicle {
    void type() {
        System.out.println("Car");
    }
}

final class Bike extends Vehicle {
    void type() {
        System.out.println("Bike");
    }
}


non-sealed class Truck extends Vehicle {
    void type() {
        System.out.println("Truck");
    }
}


class MiniTruck extends Truck {
    void type() {
        System.out.println("Mini Truck");
    }
}

public class sealed1 {
    public static void main(String[] args) {

        Car c = new Car();
        Bike b = new Bike();
        Truck t = new Truck();
        MiniTruck m = new MiniTruck();

        c.type();
        b.type();
        t.type();
        m.type();
    }
}