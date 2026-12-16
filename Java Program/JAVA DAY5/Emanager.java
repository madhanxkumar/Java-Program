
class Employee {
    int id;
    String name;
    double basicSalary;

    Employee() {
        id = 0;
        name = "Not Updated";
        basicSalary = 0;
    }

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        basicSalary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        bonusPercentage = 0;
        teamSize = 0;
    }

    Manager(int id, String name, double salary,
            double bonus, int team) {
        super(id, name, salary);
        bonusPercentage = bonus;
        teamSize = team;
    }

    double totalSalary() {
        return basicSalary +
               (basicSalary * bonusPercentage / 100);
    }

    void display() {
        super.display();
        System.out.println("Bonus Percentage: " + bonusPercentage);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + totalSalary());
    }
}

public class Emanager{
    public static void main(String[] args) {
        Manager m1 = new Manager(
            101, "Madhan", 30000, 20, 5
        );

        Manager m2 = new Manager();

        System.out.println("Full Details:");
        m1.display();

        System.out.println("\nPlaceholder Details:");
        m2.display();
    }
}
