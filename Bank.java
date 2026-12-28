import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Holds all accounts.
 * Week 1: ArrayList, auto-incrementing account numbers, searching.
 * Week 2: accounts and their transaction history are saved to a
 * text file and loaded again on startup, so data survives a restart.
 *
 * Data file format (one record per line, pipe-separated):
 *   ACCOUNT|1001|Holder Name|750.0
 *   TRANSACTION|1001|2026-12-28T21:30:00|DEPOSIT|1000.0|1000.0
 */
public class Bank {
    public static final String DATA_FILE = "bankpulse-data.txt";

    private final List<Account> accounts = new ArrayList<>();
    private final Path dataPath;
    private int nextAccountNumber = 1001;

    public Bank() {
        this(Paths.get(DATA_FILE));
    }

    public Bank(Path dataPath) {
        this.dataPath = dataPath;
        load();
    }

    public Account openAccount(String holderName) {
        Account account = new Account(nextAccountNumber++, holderName);
        accounts.add(account);
        save();
        System.out.printf("Account opened. Number: %d, Holder: %s%n",
                account.getAccountNumber(), account.getHolderName());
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
            System.out.printf("%d | %s | %.2f%n",
                    account.getAccountNumber(),
                    account.getHolderName(),
                    account.getBalance());
        }
    }

    /** Loads accounts and transactions from the data file, if it exists. */
    public final void load() {
        if (!Files.exists(dataPath)) {
            return;
        }
        try (BufferedReader reader =
                     Files.newBufferedReader(dataPath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if ("ACCOUNT".equals(parts[0]) && parts.length == 4) {
                    int number = Integer.parseInt(parts[1]);
                    accounts.add(new Account(number, parts[2],
                            Double.parseDouble(parts[3])));
                    nextAccountNumber = Math.max(nextAccountNumber, number + 1);
                } else if ("TRANSACTION".equals(parts[0]) && parts.length == 6) {
                    Account account = findAccount(Integer.parseInt(parts[1]));
                    if (account != null) {
                        account.restoreTransaction(
                                Transaction.fromFileFields(parts));
                    }
                }
            }
            System.out.printf("Loaded %d account(s) from %s%n",
                    accounts.size(), dataPath.getFileName());
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not load data file: " + e.getMessage());
        }
    }

    /** Saves every account and transaction to the data file. */
    public void save() {
        try (BufferedWriter writer =
                     Files.newBufferedWriter(dataPath, StandardCharsets.UTF_8)) {
            for (Account account : accounts) {
                writer.write("ACCOUNT|" + account.getAccountNumber() + "|"
                        + account.getHolderName().replace("|", " ") + "|"
                        + account.getBalance());
                writer.newLine();
                for (Transaction transaction : account.getTransactions()) {
                    writer.write(transaction.toFileString(
                            account.getAccountNumber()));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Could not save data file: " + e.getMessage());
        }
    }
}
