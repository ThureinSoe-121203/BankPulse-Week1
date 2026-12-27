import java.util.ArrayList;
import java.util.List;

/**
 * One bank account.
 * Week 1 concepts: fields, constructor, encapsulation (private + getters),
 * methods that validate input before changing state.
 */
public class Account {
    private final int accountNumber;
    private final String holderName;
    private double balance;
    private final List<String> transactions = new ArrayList<>();

    public Account(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0;
        transactions.add("Account opened. Balance: 0.00");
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

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return false;
        }
        balance += amount;
        transactions.add(String.format("Deposit  +%.2f  Balance: %.2f", amount, balance));
        System.out.printf("Deposited %.2f. New balance: %.2f%n", amount, balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
            return false;
        }
        // Over-balance withdrawal is rejected: balance must never go negative.
        if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal rejected.");
            return false;
        }
        balance -= amount;
        transactions.add(String.format("Withdraw -%.2f  Balance: %.2f", amount, balance));
        System.out.printf("Withdrew %.2f. New balance: %.2f%n", amount, balance);
        return true;
    }

    public void printTransactions() {
        System.out.println("Transactions for account " + accountNumber + " (" + holderName + "):");
        for (String t : transactions) {
            System.out.println("  " + t);
        }
    }

    @Override
    public String toString() {
        return String.format("%d | %s | %.2f", accountNumber, holderName, balance);
    }
}
