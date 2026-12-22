class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Employee extends Person {
    static int nextId = 1001;
    static int count = 0;

    int id;
    double salary;

    Employee(String name, double salary) {
        super(name);

        id = nextId++;
        this.salary = salary;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    static void totalEmployees() {
        System.out.println("Total Employees: " + count);
    }
}

public class EmployeePayrollManagement {
    public static void main(String[] args) {

        Employee e1 = new Employee("Madhan", 25000);
        Employee e2 = new Employee("Arun", 30000);
        Employee e3 = new Employee("Bala", 28000);
        Employee e4 = new Employee("Kumar", 35000);
        Employee e5 = new Employee("Ravi", 32000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.totalEmployees();
    }
}