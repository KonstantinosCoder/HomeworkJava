package Week03;

public class BankAccount {

    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    // Returns the current balance
    public double getBalance() {
        return balance;
    }

    // Deposits money into the account
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    // Withdraws money if there is enough balance
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public class Main {
        public static void main(String[] args) {

            BankAccount a = new BankAccount(1020);

            System.out.println(a.getBalance()); // 1020.0

            a.withdraw(500);
            System.out.println(a.getBalance()); // 520.0

            a.deposit(600);
            System.out.println(a.getBalance()); // 1120.0

            a.withdraw(1500); // Insufficient balance
            System.out.println(a.getBalance()); // 1120.0
        }
    }








}
