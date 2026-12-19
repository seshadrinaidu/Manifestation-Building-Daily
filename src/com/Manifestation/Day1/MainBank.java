package com.Manifestation.Day1;

import java.util.Scanner;

public class MainBank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Customer w = null;
        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Show Account Details");
            System.out.println("3. Check Balance");
            System.out.println("4. Deposit Money");
            System.out.println("5. Make Payment (Pay)");
            System.out.println("6. Check Daily Limit & Spent Today");
            System.out.println("7. Change PIN");
            System.out.println("8. View Transaction History");
            System.out.println("9. Exit");
            System.out.print("Choose Your Preference Here: ");

            int choice = sc.nextInt();

            if (choice >= 2 && choice <= 8 && w == null) {
                System.out.println("No account found! Please select option 1 to create an account first.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Wallet ID: ");
                        int id = sc.nextInt();
                        sc.nextLine(); // Clear leftover newline

                        System.out.print("Enter Owner Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        System.out.print("Set Daily Limit: ");
                        double limit = sc.nextDouble();

                        System.out.print("Set 4-digit PIN: ");
                        String pin = sc.next();

                        w = new Customer(id, name, balance, limit, 0.0, pin, false, null);
                        System.out.println("Account created successfully!");
                        break;

                    case 2:
                        System.out.println("Customer id: "+w.getWalletId());
                        System.out.println( "Customer Name: "+w.getOwnerName());
                        System.out.println("Daily Limit: "+w.getDailyLimit());
                        System.out.println("Account Status: "+w.isLocked());
                        break;

                    case 3:
                        System.out.println("Current Balance: "+w.getBalance());
                        break;

                    case 4:
                        System.out.print("Enter deposit amount: ");
                        double depositAmt = sc.nextDouble();
                         w.deposit(depositAmt);
                        break;

                    case 5:
                        System.out.print("Enter payment amount: ");
                        double payAmt = sc.nextDouble();
                        System.out.print("Enter 4-digit PIN: ");
                        String inputPin = sc.next();
                         w.payMoney(payAmt, inputPin);
                        break;

                    case 6:
                        System.out.println("Daily Limit: "+w.getDailyLimit() +"\n"+"Total Spent: "+ w.getSpentToday());
                        break;

                    case 7:
                        System.out.print("Enter current PIN: ");
                        String oldPin = sc.next();
                        System.out.print("Enter new 4-digit PIN: ");
                        String newPin = sc.next();
                        w.changePin(oldPin, newPin);
                        break;

                    case 8:
                        System.out.println("View Transactions: "+w.getTransactionHistory());
                        break;

                    case 9:
                        System.out.println("Thank you for banking with us. Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Please enter a number between 1 and 9.");
                }
            } catch (IllegalArgumentException | IllegalStateException | SecurityException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}