
class Employee {
    final int empId;
    final String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
    }

    double calculateSalary() {
        return 0;
    }
}

class TeachingStaff extends Employee {
    double basicSalary;

    TeachingStaff(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

class AdministrativeStaff extends Employee {
    double basicSalary;

    AdministrativeStaff(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}

public class UniversityEmployeeManagement {
    public static void main(String[] args) {

        Employee e1 = new TeachingStaff(101, "Madhan", 30000);
        Employee e2 = new AdministrativeStaff(102, "Arun", 25000);

        e1.displayDetails();
        System.out.println("Salary: " + e1.calculateSalary());

        System.out.println();

        e2.displayDetails();
        System.out.println("Salary: " + e2.calculateSalary());
    }
}
