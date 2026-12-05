package banking;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Console-based Bank Account Management System.
 * Data is stored in memory and is reset when the program closes.
 */
public class BankingApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Map<String, BankAccount> accounts = new LinkedHashMap<>();
    private static int nextAccountNumber = 1001;

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("       JAVA BANKING APPLICATION");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    transferMoney();
                    break;
                case 6:
                    viewTransactionHistory();
                    break;
                case 7:
                    viewAllAccounts();
                    break;
                case 8:
                    running = false;
                    System.out.println("Thank you for using our banking application.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 8.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. Create new account");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Check account balance");
        System.out.println("5. Transfer money");
        System.out.println("6. View transaction history");
        System.out.println("7. View all accounts");
        System.out.println("8. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        double openingBalance = readDouble("Enter opening balance (Rs.): ");
        if (openingBalance < 0) {
            System.out.println("Opening balance cannot be negative.");
            return;
        }

        String accountNumber = String.valueOf(nextAccountNumber++);
        BankAccount account = new BankAccount(accountNumber, name, openingBalance);
        accounts.put(accountNumber, account);

        System.out.println("\nAccount created successfully!");
        account.displayAccountDetails();
    }

    private static void depositMoney() {
        BankAccount account = findAccount();
        if (account == null) return;

        double amount = readDouble("Enter amount to deposit (Rs.): ");
        if (account.deposit(amount)) {
            System.out.println("Money deposited successfully.");
            printBalance(account);
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    private static void withdrawMoney() {
        BankAccount account = findAccount();
        if (account == null) return;

        double amount = readDouble("Enter amount to withdraw (Rs.): ");
        if (account.withdraw(amount)) {
            System.out.println("Please collect your cash. Withdrawal successful.");
            printBalance(account);
        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    private static void checkBalance() {
        BankAccount account = findAccount();
        if (account != null) {
            account.displayAccountDetails();
        }
    }

    private static void transferMoney() {
        System.out.println("Enter sender account number:");
        BankAccount sender = findAccount();
        if (sender == null) return;

        System.out.print("Enter receiver account number: ");
        String receiverNumber = scanner.nextLine().trim();
        BankAccount receiver = accounts.get(receiverNumber);

        if (receiver == null) {
            System.out.println("Receiver account not found.");
            return;
        }

        double amount = readDouble("Enter amount to transfer (Rs.): ");
        if (sender.transferTo(receiver, amount)) {
            System.out.println("Transfer completed successfully.");
            printBalance(sender);
        } else {
            System.out.println("Transfer failed. Check the amount and available balance.");
        }
    }

    private static void viewTransactionHistory() {
        BankAccount account = findAccount();
        if (account == null) return;

        System.out.println("\n--- Transaction History ---");
        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : account.getTransactions()) {
            System.out.println(transaction);
        }
    }

    private static void viewAllAccounts() {
        System.out.println("\n--- All Bank Accounts ---");
        if (accounts.isEmpty()) {
            System.out.println("No accounts have been created yet.");
            return;
        }

        for (BankAccount account : accounts.values()) {
            account.displayAccountDetails();
        }
    }

    private static BankAccount findAccount() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();
        BankAccount account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account not found. Please check the account number.");
        }
        return account;
    }

    private static void printBalance(BankAccount account) {
        System.out.printf("Available balance: Rs. %.2f%n", account.getBalance());
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
