import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Transaction {
    private final String type;
    private final double amount;
    private final LocalDateTime timestamp;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s of $%.2f",
                timestamp.format(FORMATTER),
                type,
                amount);
    }
}


class Account {
    private final String accountNumber;
    private double balance;
    private final List<Transaction> history;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        // Record the initial state as a "Starting Balance"
        this.history.add(new Transaction("Starting Balance", initialBalance));
        System.out.printf("Account %s created with initial balance: $%.2f%n", accountNumber, initialBalance);
    }


    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            this.history.add(new Transaction("Deposit", amount)); // Add to history
            System.out.printf("Deposited $%.2f into account %s. New balance: $%.2f%n",
                    amount, accountNumber, balance);
        } else {
            System.out.println("Deposit failed: Amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed: Amount must be positive.");
        } else if (amount > this.balance) {
            System.out.printf("Withdrawal failed for account %s: Insufficient funds. Available: $%.2f%n",
                    accountNumber, balance);
        } else {
            this.balance -= amount;
            this.history.add(new Transaction("Withdrawal", amount)); // Add to history
            System.out.printf("Withdrew $%.2f from account %s. New balance: $%.2f%n",
                    amount, accountNumber, balance);
        }
    }

    public double getBalance() {
        return this.balance;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public void printTransactionHistory() {
        System.out.printf("%n--- Transaction History for Account %s ---%n", accountNumber);
        if (history.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction t : history) {
            System.out.println(t);
        }
        System.out.printf("--- End of History. Current Balance: $%.2f ---%n", balance);
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        System.out.println("--- Starting Bank Simulation ---");

        Account myChecking = new Account("C123456", 500.00);

        System.out.println("\n--- Performing Transactions ---");

        myChecking.deposit(150.75);

        myChecking.withdraw(50.00);

        myChecking.withdraw(700.00);

        myChecking.deposit(300.00);

        System.out.printf("\nFinal Balance for Account %s: $%.2f%n",
                myChecking.getAccountNumber(),
                myChecking.getBalance());

        myChecking.printTransactionHistory();

        System.out.println("\n--- Simulation Complete ---");
    }
}