import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * One bank account.
 * Week 1: fields, constructor, encapsulation, input validation.
 * Week 2: every deposit and withdrawal is recorded as a
 * Transaction (date, enum type, amount, resulting balance);
 * printStatement() lists the full transaction history.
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

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void restoreTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return false;
        }
        balance += amount;
        transactions.add(new Transaction(
                Transaction.Type.DEPOSIT, amount, balance));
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
        transactions.add(new Transaction(
                Transaction.Type.WITHDRAWAL, amount, balance));
        return true;
    }

    /** Prints the account and its full transaction history (Week 2). */
    public void printStatement() {
        System.out.printf("Account %d (%s) - Balance: %.2f%n",
                accountNumber, holderName, balance);
        System.out.println("Transaction history:");
        if (transactions.isEmpty()) {
            System.out.println("  No transactions yet.");
            return;
        }
        for (Transaction transaction : transactions) {
            System.out.println("  " + transaction);
        }
    }

    public void printTransactions() {
        printStatement();
    }
}
