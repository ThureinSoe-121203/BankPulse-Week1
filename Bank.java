import java.util.ArrayList;
import java.util.List;

/**
 * Holds all accounts.
 * Week 1 concepts: ArrayList, auto-incrementing account numbers, searching a list.
 */
public class Bank {
    private final List<Account> accounts = new ArrayList<>();
    private int nextAccountNumber = 1001;

    public Account openAccount(String holderName) {
        Account account = new Account(nextAccountNumber++, holderName);
        accounts.add(account);
        System.out.println("Account opened: " + account);
        return account;
    }

    /** Returns the account, or null if the number does not exist. */
    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts yet.");
            return;
        }
        System.out.println("Account | Holder | Balance");
        for (Account account : accounts) {
            System.out.println(account);
        }
    }
}
