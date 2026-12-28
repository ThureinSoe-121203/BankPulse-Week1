import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * One deposit or withdrawal on an account (Week 2).
 * Records the date/time, the type (enum DEPOSIT or WITHDRAWAL),
 * the amount and the balance that resulted from it.
 */
public class Transaction {
    public enum Type { DEPOSIT, WITHDRAWAL }

    private static final DateTimeFormatter DISPLAY =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime timestamp;
    private final Type type;
    private final double amount;
    private final double balanceAfter;

    public Transaction(Type type, double amount, double balanceAfter) {
        this(LocalDateTime.now(), type, amount, balanceAfter);
    }

    public Transaction(LocalDateTime timestamp, Type type,
                       double amount, double balanceAfter) {
        this.timestamp = timestamp;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public Type getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }

    public String toFileString(int accountNumber) {
        return "TRANSACTION|" + accountNumber + "|" + timestamp
                + "|" + type + "|" + amount + "|" + balanceAfter;
    }

    public static Transaction fromFileFields(String[] parts) {
        return new Transaction(
                LocalDateTime.parse(parts[2]),
                Type.valueOf(parts[3]),
                Double.parseDouble(parts[4]),
                Double.parseDouble(parts[5]));
    }

    @Override
    public String toString() {
        return String.format("%s  %-10s  %10.2f  balance: %.2f",
                timestamp.format(DISPLAY), type, amount, balanceAfter);
    }
}
