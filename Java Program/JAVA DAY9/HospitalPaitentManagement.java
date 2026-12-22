
class Patient {
    final int patientId;
    String name;

    Patient(int id, String name) {
        patientId = id;
        this.name = name;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }

    double calculateCharge() {
        return 0;
    }
}

class Inpatient extends Patient {
    int days;
    double roomCharge;

    Inpatient(int id, String name, int days, double charge) {
        super(id, name);
        this.days = days;
        roomCharge = charge;
    }

    @Override
    double calculateCharge() {
        return days * roomCharge + 2000;
    }
}

class Outpatient extends Patient {
    double consultationFee;

    Outpatient(int id, String name, double fee) {
        super(id, name);
        consultationFee = fee;
    }

    @Override
    double calculateCharge() {
        return consultationFee + 500;
    }
}

public class HospitalPaitentManagement {
    public static void main(String[] args) {

        Patient p1 = new Inpatient(101, "Madhan", 3, 2000);
        Patient p2 = new Outpatient(102, "Arun", 1000);

        p1.displayRecord();
        System.out.println("Treatment Charge: " + p1.calculateCharge());

        System.out.println();

        p2.displayRecord();
        System.out.println("Treatment Charge: " + p2.calculateCharge());
    }
}
