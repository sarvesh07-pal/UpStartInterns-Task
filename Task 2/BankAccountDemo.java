public class BankAccountDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        System.out.println("Initial Balance: " + account.getBalance());

        // Deposit
        account.deposit(500);

        // Successful withdrawal
        try {
            account.withdraw(200);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        // Insufficient funds case
        try {
            account.withdraw(2000);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        // Current balance
        System.out.println("\nCurrent Balance: " + account.getBalance());

        // Transaction history
        account.printTransactions();
    }
}