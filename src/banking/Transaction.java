package banking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Stores one transaction performed on a bank account.
 */
public class Transaction {
    private final String type;
    private final double amount;
    private final String description;
    private final LocalDateTime dateTime;

    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.dateTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return dateTime.format(formatter) + " | " + type
                + " | Rs. " + String.format("%.2f", amount)
                + " | " + description;
    }
}
