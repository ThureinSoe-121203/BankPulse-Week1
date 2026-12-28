import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * One deposit or withdrawal on an account (Week 2).
 * Records when it happened, its type, the amount and the
 * balance that resulted from it.
 */
public class Transaction {
    private static final DateTimeFormatter DISPLAY =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime timestamp;
    private final String type;
    private final double amount;
    private final double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this(LocalDateTime.now(), type, amount, balanceAfter);
    }

    public Transaction(LocalDateTime timestamp, String type,
                       double amount, double balanceAfter) {
        this.timestamp = timestamp;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }

    public String toFileString(int accountNumber) {
        return "TRANSACTION|" + accountNumber + "|" + timestamp
                + "|" + type + "|" + amount + "|" + balanceAfter;
    }

    public static Transaction fromFileFields(String[] parts) {
        return new Transaction(
                LocalDateTime.parse(parts[2]),
                parts[3],
                Double.parseDouble(parts[4]),
                Double.parseDouble(parts[5]));
    }

    @Override
    public String toString() {
        return String.format("%s  %-10s  %10.2f  balance: %.2f",
                timestamp.format(DISPLAY), type, amount, balanceAfter);
    }
}
