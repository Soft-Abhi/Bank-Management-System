package com.bank;

public class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private String password;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName,
                       String password, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.password = password;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Password Check
    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    // Deposit
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
            return;
        }

        balance += amount;

        System.out.println("₹" + amount + " deposited successfully.");
        System.out.println("Current Balance: ₹" + balance);
    }

    // Withdraw
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= amount;

        System.out.println("₹" + amount + " withdrawn successfully.");
        System.out.println("Current Balance: ₹" + balance);
    }

    // Used internally for Transfer
    public boolean deductBalance(double amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    // Used internally for Transfer
    public void addBalance(double amount) {
        balance += amount;
    }
}