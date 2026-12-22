
class BankAccount {
    final double MIN_BALANCE = 5000;
    final int accountNumber;
    double balance;

    BankAccount(int number, double balance) {
        accountNumber = number;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        System.out.println("Withdrawal not defined");
    }

    void displayBalance() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance required");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance + 20000) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class SecureBankingSystem {
    public static void main(String[] args) {

        BankAccount b1 = new SavingsAccount(101, 20000);
        BankAccount b2 = new CurrentAccount(102, 10000);

        b1.deposit(5000);
        b1.withdraw(10000);
        b1.displayBalance();

        System.out.println();

        b2.deposit(3000);
        b2.withdraw(20000);
        b2.displayBalance();
    }
}
