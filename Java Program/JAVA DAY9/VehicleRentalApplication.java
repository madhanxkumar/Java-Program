
class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String number, double rate) {
        registrationNumber = number;
        rentalRate = rate;
    }

    double calculateRental(int days) {
        return 0;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {

    Car(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days;
    }
}

public class VehicleRentalApplication {
    public static void main(String[] args) {

        Vehicle v1 = new Car("TN38AB1234", 1500);
        Vehicle v2 = new Bike("TN38CD5678", 500);

        v1.display();
        System.out.println("Car Rental: " + v1.calculateRental(3));

        System.out.println();

        v2.display();
        System.out.println("Bike Rental: " + v2.calculateRental(3));
    }
}
