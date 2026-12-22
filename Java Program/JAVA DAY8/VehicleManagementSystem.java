
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle Engine Started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle Servicing Completed");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol Engine Ignition Started");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric Motor Activated");
    }

    @Override
    public double calculateMileage() {
        return 6.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol and Electric Power Activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class VehicleManagementSystem {
    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        v = new ElectricCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/kWh");
        v.displayVehicleDetails();

        System.out.println();

        v = new HybridCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();
    }
}
