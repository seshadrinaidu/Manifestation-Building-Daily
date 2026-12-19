package com.Manifestation.Day1;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final int walletId;
    private final String ownerName;
    private double balance;
    private double dailyLimit;
    private double spentToday;
    private String pin;
    private boolean locked;
    private int failedAttempts = 0;
    private List<String> transactionHistory;

    public Customer(int walletId, String ownerName, double balance, double dailyLimit,
                    double spentToday, String pin, boolean locked, List<String> transactionHistory) {
        if (walletId <= 0) {
            throw new IllegalArgumentException("Invalid Id: must be greater than 0");
        }
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Invalid Owner Name");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        if (dailyLimit <= 0) {
            throw new IllegalArgumentException("Daily limit must be greater than 0");
        }
        if (spentToday < 0 || spentToday > dailyLimit) {
            throw new IllegalArgumentException("Invalid spentToday amount");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        this.walletId = walletId;
        this.ownerName = ownerName.trim();
        this.balance = balance;
        this.dailyLimit = dailyLimit;
        this.spentToday = spentToday;
        this.pin = pin;
        this.locked = locked;
        // Prevents NullPointerException if null is passed to the constructor
        this.transactionHistory = (transactionHistory != null) ? new ArrayList<>(transactionHistory) : new ArrayList<>();
    }


   void deposit(double amount){
        if (locked){
            throw new IllegalArgumentException("Wallet is Locked");
        }
        if (amount<=0){
            throw new IllegalArgumentException("Deposit Amount must be grater than 0");
        }
        balance+=amount;

    }


    public void payMoney(double amount, String inputPin) {
        // 1. Reject if locked or amount <= 0
        if (locked) {
            throw new IllegalStateException("Wallet is locked due to multiple failed PIN attempts.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero.");
        }
        if (inputPin == null || !this.pin.equals(inputPin)) {
            failedAttempts++;
            if (failedAttempts >= 3) {
                locked = true;
                throw new SecurityException("Invalid PIN. Wallet is now locked after 3 failed attempts.");
            }
            throw new IllegalArgumentException("Invalid PIN. Attempts remaining: " + (3 - failedAttempts));
        }
        failedAttempts = 0;
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        if (spentToday + amount > dailyLimit) {
            throw new IllegalArgumentException("Daily limit exceeded");
        }
        balance -= amount;
        spentToday += amount;
        transactionHistory.add("- " + amount + " | Payment");
    }
    public void changePin(String oldPin, String newPin) {
        if (locked) {
            throw new IllegalStateException("Wallet is locked. Cannot change PIN.");
        }
        if (oldPin == null || !this.pin.equals(oldPin)) {
            throw new IllegalArgumentException("Invalid current PIN");
        }
        if (newPin == null || !newPin.matches("\\d{4}")) {
            throw new IllegalArgumentException("New PIN must be exactly 4 digits");
        }
        if (this.pin.equals(newPin)) {
            throw new IllegalArgumentException("New PIN must be different from the old PIN");
        }
        this.pin = newPin;
        transactionHistory.add("PIN changed");
    }

    public int getWalletId() {
        return walletId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public double getDailyLimit() {
        return dailyLimit;
    }

    public double getSpentToday() {
        return spentToday;
    }
    public boolean isLocked() {
        return locked;
    }
    public List<String> getTransactionHistory() {
        return List.copyOf(transactionHistory);
    }
}