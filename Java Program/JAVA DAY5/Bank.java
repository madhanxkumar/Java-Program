
class BankAccount {
    long accountNumber;
    String holderName;
    double balance;

    BankAccount(long number, String name, double balance) {
        accountNumber = number;
        holderName = name;
        this.balance = balance;
    }

    BankAccount(BankAccount b) {
        accountNumber = b.accountNumber;
        holderName = b.holderName;
        balance = b.balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(long number, String name, double balance,
                   double rate, double minimum) {
        super(number, name, balance);
        interestRate = rate;
        minimumBalance = minimum;
    }

    SavingsAccount(SavingsAccount s) {
        super(s);
        interestRate = s.interestRate;
        minimumBalance = s.minimumBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        balance += balance * interestRate / 100;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class Bank{
    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(
            12345, "Madhan", 10000, 5, 2000
        );

        SavingsAccount s2 = new SavingsAccount(s1);

        System.out.println("Original Account:");
        s1.display();

        System.out.println("\nCopied Account:");
        s2.display();

        System.out.println("\nWithdrawal Testing:");
        s2.withdraw(3000);
        s2.withdraw(6000);

        s2.creditInterest();

        System.out.println("\nFinal Balance: " + s2.balance);
    }
}
