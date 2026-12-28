import java.util.List;

/**
 * Holds all accounts.
 * Week 1: ArrayList, auto-incrementing account numbers, searching.
 * Week 2: accounts are loaded from accounts.txt on startup and
 * saved after every change via FileStorage, so data survives
 * closing and reopening the program.
 */
public class Bank {
    public static final String DATA_FILE = FileStorage.FILE_NAME;

    private final List<Account> accounts;
    private int nextAccountNumber = 1001;

    public Bank() {
        accounts = FileStorage.loadAccounts();
        for (Account account : accounts) {
            nextAccountNumber = Math.max(nextAccountNumber,
                    account.getAccountNumber() + 1);
        }
        if (!accounts.isEmpty()) {
            System.out.printf("Loaded %d account(s) from %s%n",
                    accounts.size(), DATA_FILE);
        }
    }

    public Account openAccount(String holderName) {
        Account account = new Account(nextAccountNumber++, holderName);
        accounts.add(account);
        save();
        System.out.printf("Account opened. Number: %d, Holder: %s%n",
                account.getAccountNumber(), account.getHolderName());
        return account;
    }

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
            System.out.printf("%d | %s | %.2f%n",
                    account.getAccountNumber(),
                    account.getHolderName(),
                    account.getBalance());
        }
    }

    /** Saves all accounts and transactions to accounts.txt. */
    public void save() {
        FileStorage.saveAccounts(accounts);
    }
}
