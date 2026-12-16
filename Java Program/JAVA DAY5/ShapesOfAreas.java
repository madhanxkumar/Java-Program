abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class ShapesOfAreas {
    public static void main(String[] args) {

        Shape shapes[] = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(8, 6)
        };

        double largest = 0;
        String largestShape = "";

        for (int i = 0; i < shapes.length; i++) {

            double a = shapes[i].area();

            System.out.println(shapes[i].name + " Area: " + a);
            if (a > largest) {
                largest = a;
                largestShape = shapes[i].name;
            }
        }

        System.out.println("\nLargest Shape: " + largestShape);
        System.out.println("Largest Area: " + largest);
    }
}
