
class Payment {
    final int transactionId;
    double amount;

    Payment(int id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    boolean validateTransaction() {
        return amount > 0;
    }

    void processPayment() {
        System.out.println("General Payment");
    }

    void display() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Amount: " + amount);
    }
}

class CreditCard extends Payment {

    CreditCard(int id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validateTransaction()) {
            System.out.println("Credit Card Payment Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }
}

class UPI extends Payment {

    UPI(int id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validateTransaction()) {
            System.out.println("UPI Payment Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }
}

class NetBanking extends Payment {

    NetBanking(int id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validateTransaction()) {
            System.out.println("Net Banking Payment Successful");
        } else {
            System.out.println("Invalid Amount");
        }
    }
}

public class ECommercePaymentGateway {
    public static void main(String[] args) {

        Payment p1 = new CreditCard(101, 5000);
        Payment p2 = new UPI(102, 2000);
        Payment p3 = new NetBanking(103, 3000);

        Payment[] payments = {p1, p2, p3};

        for (Payment p : payments) {
            p.display();
            p.processPayment();
            System.out.println();
        }
    }
}
