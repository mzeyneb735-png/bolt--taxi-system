package BoltSystem;

public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Zeynəb");

        Vehicle car = new Car("Ali", "Baku");

        Ride ride = new Ride(c1, car, 10);

        Payment payment = new CreditCardPayment("1234");

        ride.startRide();
        payment.pay(ride.getPrice());
        ride.completeRide();

        ride.showRide();
    }
}
