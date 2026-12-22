class Inventory {
    static double tax;

    static {
        tax = 18.0;
        System.out.println("Inventory System Loaded");
    }
}

class Product extends Inventory {
    int productId;
    String name;
    double price;

    Product(int id, String name, double price) {
        productId = id;
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " +
                calculateFinalPrice(price));
    }

    static double calculateFinalPrice(double price) {
        return price + (price * tax / 100);
    }
}

public class ProductInventoryManagement {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphone", 2000);

        System.out.println("Before Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        Inventory.tax = 12.0;

        System.out.println("\nAfter Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Final Price: " +
                Product.calculateFinalPrice(10000));
    }
}