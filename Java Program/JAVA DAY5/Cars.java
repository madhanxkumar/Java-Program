class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle Default Constructor");
        registrationNumber = "Not Available";
        brand = "Unknown";
        rentPerDay = 0;
    }

    Vehicle(String number, String brand, double rent) {
        System.out.println("Vehicle Parameterized Constructor");
        registrationNumber = number;
        this.brand = brand;
        rentPerDay = rent;
    }

    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor");
        registrationNumber = v.registrationNumber;
        brand = v.brand;
        rentPerDay = v.rentPerDay;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car Default Constructor");
        seats = 0;
        ac = false;
    }

    Car(String number, String brand, double rent,
        int seats, boolean ac) {
        super(number, brand, rent);
        System.out.println("Car Parameterized Constructor");
        this.seats = seats;
        this.ac = ac;
    }

    Car(Car c) {
        super(c);
        System.out.println("Car Copy Constructor");
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (ac) {
            total = total + total * 10 / 100;
        }

        return total;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

public class Cars{
    public static void main(String[] args) {
        Car c1 = new Car(
            "TN38AB1234", "BMW", 2000, 5, true
        );

        System.out.println("\nCopied Car:");
        Car c2 = new Car(c1);

        System.out.println("\nCar Details:");
        c2.display(3);

        System.out.println("\nPlaceholder Car:");
        Car c3 = new Car();
        c3.display(2);
    }
}