class Vehicle {
    static int count = 0;

    String registrationNumber;
    String type;

    Vehicle(String number, String type) {
        registrationNumber = number;
        this.type = type;
        count++;
    }

    void display() {
        System.out.println("Registration Number: " +
                registrationNumber);
        System.out.println("Vehicle Type: " + type);
    }

    static boolean sameCategory(Vehicle v1, Vehicle v2) {
        return v1.type.equals(v2.type);
    }

    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }
}

class RentalVehicle extends Vehicle {

    RentalVehicle(String number, String type) {
        super(number, type);
    }
}

public class VehicleRentalManagement {
    public static void main(String[] args) {

        RentalVehicle v1 = new RentalVehicle("TN01AB1234", "Car");
        RentalVehicle v2 = new RentalVehicle("TN02CD4567", "Bike");
        RentalVehicle v3 = new RentalVehicle("TN03EF7890", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.totalVehicles();

        if (Vehicle.sameCategory(v1, v3)) {
            System.out.println("Same Category");
        } else {
            System.out.println("Different Category");
        }
    }
}