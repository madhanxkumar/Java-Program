class Bank {
    static double rate = 6.0;
}

class Account extends Bank {
    int accountNumber;
    double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + rate + "%");
    }

    static double calculateInterest(double balance) {
        return balance * rate / 100;
    }
}

public class BankAccountManagementSystem {
    public static void main(String[] args) {

        Account a1 = new Account(101, 10000);
        Account a2 = new Account(102, 20000);

        a1.display();
        a2.display();

        System.out.println("Interest: " +
                Account.calculateInterest(10000));

        Bank.rate = 8.0;

        System.out.println("\nAfter Rate Revision:");

        a1.display();
        a2.display();

        System.out.println("New Interest: " +
                Account.calculateInterest(10000));
    }
}