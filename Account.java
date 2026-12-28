import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * One bank account.
 * Week 1: fields, constructor, encapsulation, input validation.
 * Week 2: every deposit and withdrawal is recorded as a
 * Transaction (date, type, amount, resulting balance) so the
 * full history can be printed and saved to a file.
 */
public class Account {
    private final int accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0;
    }

    /** Restores an account loaded from the data file (Week 2). */
    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    /** Adds a transaction loaded from the data file (Week 2). */
    public void restoreTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return false;
        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, balance));
        return true;
    }

    public void printStatement() {
        System.out.printf("Account %d (%s) - Balance: %.2f%n",
                accountNumber, holderName, balance);
    }

    /** Prints the full transaction history (Week 2). */
    public void printTransactions() {
        System.out.printf("Transaction history for account %d (%s):%n",
                accountNumber, holderName);
        if (transactions.isEmpty()) {
            System.out.println("  No transactions yet.");
            return;
        }
        for (Transaction transaction : transactions) {
            System.out.println("  " + transaction);
        }
        System.out.printf("  Current balance: %.2f%n", balance);
    }
}
