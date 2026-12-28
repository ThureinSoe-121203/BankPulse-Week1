import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * File storage (Week 2): saves all accounts and their transaction
 * history to accounts.txt and loads them back on startup, so data
 * survives closing and reopening the program.
 *
 * Format (one record per line, pipe-separated):
 *   ACCOUNT|1001|Holder Name|750.0
 *   TRANSACTION|1001|2026-12-28T21:30:00|DEPOSIT|1000.0|1000.0
 */
public class FileStorage {
    public static final String FILE_NAME = "accounts.txt";

    public static void saveAccounts(List<Account> accounts) {
        saveAccounts(accounts, FILE_NAME);
    }

    public static void saveAccounts(List<Account> accounts, String path) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(path))) {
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
            System.out.println("Could not save " + path
                    + ": " + e.getMessage());
        }
    }

    public static List<Account> loadAccounts() {
        return loadAccounts(FILE_NAME);
    }

    public static List<Account> loadAccounts(String path) {
        List<Account> accounts = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if ("ACCOUNT".equals(parts[0]) && parts.length == 4) {
                    accounts.add(new Account(
                            Integer.parseInt(parts[1]), parts[2],
                            Double.parseDouble(parts[3])));
                } else if ("TRANSACTION".equals(parts[0])
                        && parts.length == 6) {
                    int number = Integer.parseInt(parts[1]);
                    for (Account account : accounts) {
                        if (account.getAccountNumber() == number) {
                            account.restoreTransaction(
                                    Transaction.fromFileFields(parts));
                        }
                    }
                }
            }
        } catch (IOException e) {
            // First run: no accounts.txt yet, start empty.
            return accounts;
        }
        return accounts;
    }
}
