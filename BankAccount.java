package banking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a bank account and provides basic banking operations.
 */
public class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder, double openingBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();

        if (openingBalance > 0) {
            transactions.add(new Transaction(
                    "DEPOSIT", openingBalance, "Opening balance"));
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, "Cash deposited"));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, "Cash withdrawn"));
        return true;
    }

    public boolean transferTo(BankAccount receiver, double amount) {
        if (receiver == null || receiver == this || amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        receiver.balance += amount;

        transactions.add(new Transaction(
                "TRANSFER", amount, "Transferred to account " + receiver.accountNumber));
        receiver.transactions.add(new Transaction(
                "RECEIVED", amount, "Received from account " + accountNumber));
        return true;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account holder : " + accountHolder);
        System.out.println("Account number : " + accountNumber);
        System.out.printf("Balance        : Rs. %.2f%n", balance);
    }
}
