class Cart {
    static int totalProducts = 0;
}

class CustomerCart extends Cart {
    String customerName;
    int products = 0;

    CustomerCart(String name) {
        customerName = name;
    }

    void addProduct(int n) {
        products = products + n;
        totalProducts = totalProducts + n;
    }

    void display() {
        System.out.println("Customer: " + customerName);
        System.out.println("Cart Products: " + products);
    }

    static void totalCartProducts() {
        System.out.println("Overall Products: " + totalProducts);
    }
}

public class OnlineShoppingCardSystem {
    public static void main(String[] args) {

        CustomerCart c1 = new CustomerCart("Madhan");
        CustomerCart c2 = new CustomerCart("Arun");
        CustomerCart c3 = new CustomerCart("Bala");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        CustomerCart.totalCartProducts();
    }
}