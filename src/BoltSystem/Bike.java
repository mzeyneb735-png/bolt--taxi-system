package BoltSystem;

public class Bike extends Vehicle {
        public Bike(String driverName, String location) {
            super(driverName, location);
        }

        @Override
        public double calculatePrice(double km) {
            return km * 1.2;
        }

        @Override
        public void display() {
            System.out.println("Bike driver: " + driverName);
        }
    }
