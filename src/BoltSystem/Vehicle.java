package BoltSystem;

abstract class Vehicle {
    String driverName;
     String location;

    public Vehicle(String driverName, String location) {
        this.driverName = driverName;
        this.location = location;
    }

    public abstract double calculatePrice(double km);

    public abstract void display();
}
