
class Employee {
    String name;
    final String policyCode;

    Employee(String name, String policyCode) {
        this.name = name;
        this.policyCode = policyCode;
    }

    void recordAttendance(int presentDays) {
        System.out.println("Present Days: " + presentDays);
    }

    double calculateDeduction(int absentDays) {
        return 0;
    }

    void generateReport(int presentDays, int absentDays) {
        System.out.println("Employee: " + name);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Salary Deduction: " +
                calculateDeduction(absentDays));
    }
}

class PermanentEmployee extends Employee {
    double dailySalary;

    PermanentEmployee(String name, String code, double salary) {
        super(name, code);
        dailySalary = salary;
    }

    @Override
    double calculateDeduction(int absentDays) {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {
    double dailySalary;

    ContractEmployee(String name, String code, double salary) {
        super(name, code);
        dailySalary = salary;
    }

    @Override
    double calculateDeduction(int absentDays) {
        return absentDays * dailySalary * 1.10;
    }
}

public class EmployeeAttendenceSystem {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(
                "Madhan", "POL101", 1000);

        Employee e2 = new ContractEmployee(
                "Arun", "POL102", 800);

        e1.recordAttendance(25);
        e1.generateReport(25, 5);

        System.out.println();

        e2.recordAttendance(20);
        e2.generateReport(20, 10);
    }
}
