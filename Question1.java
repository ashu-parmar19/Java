// Custom Exception Class
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Bank Account Class
class BankAccount {
    double balance;

    // Constructor
    BankAccount(double balance) {
        this.balance = balance;
    }

    // Withdraw method using throws keyword
    void withdraw(double amount) throws InsufficientBalanceException {

        // Using throw keyword
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient Balance! Available balance is: " + balance
            );
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Remaining Balance: " + balance);
    }
}

// Main Class
public class BankSystem {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount(5000);

        try {
            // Try withdrawing amount
            acc.withdraw(7000);

        } catch (InsufficientBalanceException e) {

            // Printing exception message
            System.out.println("Exception Caught: " + e.getMessage());

        } finally {

            // Executes always
            System.out.println("Transaction attempt completed");
        }
    }
}
