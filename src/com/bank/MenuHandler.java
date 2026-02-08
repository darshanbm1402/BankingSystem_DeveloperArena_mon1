package com.bank;

import com.bank.factory.AccountFactory;
import com.bank.model.*;
import com.bank.service.BankingService;
import com.bank.util.AccountNumberGenerator;

import java.util.Scanner;

public class MenuHandler {

    private final BankingService bankingService;
    private final Scanner scanner;

    public MenuHandler() {
        this.bankingService = new BankingService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean exit = false;

        System.out.println("🏦 WELCOME TO JAVA BANKING SYSTEM 🏦");

        while (!exit) {
            printMenu();
            int choice = getIntInput("Choose an option: ");

            try {
                switch (choice) {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        deposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                    case 4:
                        transfer();
                        break;
                    case 5:
                        viewAccount();
                        break;
                    case 6:
                        bankingService.displayAllAccounts();
                        break;
                    case 0:
                        exit = true;
                        System.out.println("👋 Thank you for using Java Banking System");
                        break;
                    default:
                        System.out.println("❌ Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("⚠️ ERROR: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. View Account Details");
        System.out.println("6. View All Accounts");
        System.out.println("0. Exit");
        System.out.println("==========================");
    }

    private void createAccount() {
        System.out.println("\n--- Create Account ---");

        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();

        System.out.println("Account Type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.println("3. Fixed Deposit");

        int typeChoice = getIntInput("Choose type: ");
        AccountType accountType = switch (typeChoice) {
            case 1 -> AccountType.SAVINGS;
            case 2 -> AccountType.CURRENT;
            case 3 -> AccountType.FIXED_DEPOSIT;
            default -> throw new IllegalArgumentException("Invalid account type");
        };

        String accountNumber = AccountNumberGenerator.generate();
        Account account = AccountFactory.createAccount(
                accountType, accountNumber, name
        );

        bankingService.addAccount(account);

        System.out.println("✅ Account created successfully!");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Initial Balance: ₹0");
    }

    private void deposit() {
        System.out.println("\n--- Deposit Money ---");

        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();

        double amount = getDoubleInput("Enter amount: ");
        bankingService.deposit(accNo, amount);

        System.out.println("✅ Deposit successful");
    }

    private void withdraw() {
        System.out.println("\n--- Withdraw Money ---");

        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();

        double amount = getDoubleInput("Enter amount: ");
        bankingService.withdraw(accNo, amount);

        System.out.println("✅ Withdrawal successful");
    }

    private void transfer() {
        System.out.println("\n--- Transfer Money ---");

        System.out.print("From Account: ");
        String from = scanner.nextLine();

        System.out.print("To Account: ");
        String to = scanner.nextLine();

        double amount = getDoubleInput("Enter amount: ");
        bankingService.transfer(from, to, amount);

        System.out.println("✅ Transfer successful");
    }

    private void viewAccount() {
        System.out.println("\n--- Account Details ---");

        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();

        Account account = bankingService.getAccount(accNo);
        System.out.println(account);
    }

    // ---------- Input Helpers ----------

    private int getIntInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private double getDoubleInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid amount: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
