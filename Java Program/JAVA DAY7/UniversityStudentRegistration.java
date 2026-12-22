class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    int id;
    static int count = 0;

    Student(int id, String name) {
        super(name);
        this.id = id;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    static void totalStudents() {
        System.out.println("Total Students: " + count);
    }
}

public class UniversityStudentRegistration {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Madhan");
        Student s2 = new Student(102, "Arun");
        Student s3 = new Student(103, "Bala");
        Student s4 = new Student(104, "Kumar");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.totalStudents();
    }
}