package BoltSystem;
 class Car extends Vehicle {

        public Car(String driverName, String location) {
            super(driverName, location);
        }

        @Override
        public double calculatePrice(double km) {
            return km * 2;
        }

        @Override
        public void display() {
            System.out.println("Car driver: " + driverName);
        }
    }
