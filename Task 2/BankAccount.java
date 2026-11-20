import java.util.ArrayList;

public class BankAccount {

    private double balance;

    private ArrayList<String> transactions = new ArrayList<>();

    // Constructor
    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        balance = initialBalance;
        transactions.add("Account opened with balance: " + balance);
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        balance += amount;

        transactions.add("Deposited: " + amount);

        System.out.println("Deposit successful: " + amount);
    }

    // Withdraw money
    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds! Withdrawal denied.");
        }

        balance -= amount;

        transactions.add("Withdrawn: " + amount);

        System.out.println("Withdrawal successful: " + amount);
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    // Print transaction history
    public void printTransactions() {

        System.out.println("\n----- Transaction History -----");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}