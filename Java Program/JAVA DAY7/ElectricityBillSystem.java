class ElectricityBoard {
    static double rate = 5.50;
}

class Consumer extends ElectricityBoard {
    int consumerNumber;
    int units;

    Consumer(int number, int units) {
        consumerNumber = number;
        this.units = units;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill: Rs." + calculateBill(units));
    }

    static double calculateBill(int units) {
        return units * rate;
    }
}

public class ElectricityBillSystem {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        c1.display();
        c2.display();

        ElectricityBoard.rate = 7.00;

        System.out.println("\nAfter Rate Revision:");

        c1.display();
        c2.display();

        System.out.println("Bill for 150 units: Rs." +
                Consumer.calculateBill(150));
    }
}