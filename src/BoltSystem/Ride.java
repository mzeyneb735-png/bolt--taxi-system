package BoltSystem;

public class Ride {
        private Customer customer;
        private Vehicle vehicle;
        private double distance;
        private RideStatus status;

        public Ride(Customer customer, Vehicle vehicle, double distance) {
            this.customer = customer;
            this.vehicle = vehicle;
            this.distance = distance;
            this.status = RideStatus.REQUESTED;
        }

        public double getPrice() {
            return vehicle.calculatePrice(distance);
        }

        public void startRide() {
            status = RideStatus.ONGOING;
        }

        public void completeRide() {
            status = RideStatus.COMPLETED;
        }

        public void showRide() {
            System.out.println("Customer: " + customer.getName());
            System.out.println("Price: " + getPrice());
            System.out.println("Status: " + status);
        }
    }
