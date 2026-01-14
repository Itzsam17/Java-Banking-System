package Banking;

import java.util.ArrayList;
import java.util.Scanner;

public class BankApp {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            showMainMenu();
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> selectAccount();
                case 3 -> listAccounts();
                case 4 -> {
                    running = false;
                    System.out.println("Thank you for using the banking system.");
                }
                default -> System.out.println("Invalid option.");
            }
            System.out.println();
        }
    }

    static void showMainMenu() {
        System.out.println("===== BANK SYSTEM =====");
        System.out.println("1. Create Account");
        System.out.println("2. Select Account");
        System.out.println("3. View All Accounts");
        System.out.println("4. Exit");
        System.out.print("Choose option: ");
    }

    static void createAccount() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        accounts.add(new Account(accNo, name));
        System.out.println("Account created successfully.");
    }

    static void selectAccount() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                accountMenu(acc);
                return;
            }
        }
        System.out.println("Account not found.");
    }

    static void accountMenu(Account acc) {
        boolean active = true;

        while (active) {
            System.out.println("\n--- Account Menu (" + acc.getHolderName() + ") ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> System.out.printf("Balance: ₹%.2f\n", acc.getBalance());
                case 2 -> {
                    System.out.print("Enter deposit amount: ");
                    acc.deposit(sc.nextDouble());
                }
                case 3 -> {
                    System.out.print("Enter withdraw amount: ");
                    acc.withdraw(sc.nextDouble());
                }
                case 4 -> acc.showTransactionHistory();
                case 5 -> active = false;
                default -> System.out.println("Invalid option.");
            }
        }
    }

    static void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("---- All Accounts ----");
        for (Account acc : accounts) {
            System.out.println(
                    "Account No: " + acc.getAccountNumber() +
                            " | Name: " + acc.getHolderName() +
                            " | Balance: ₹" + acc.getBalance()
            );
        }
    }
}
