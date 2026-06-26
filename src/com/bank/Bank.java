package com.bank;

import java.util.HashMap;

public class Bank {

    private HashMap<String, BankAccount> accounts;

    // Constructor
    public Bank() {
        accounts = new HashMap<>();
    }

    // Create Account
    public void createAccount(String accountNumber,
                              String name,
                              String password,
                              double balance) {

        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account already exists!");
            return;
        }

        BankAccount account = new BankAccount(
                accountNumber,
                name,
                password,
                balance
        );

        accounts.put(accountNumber, account);

        System.out.println("Account created successfully!");
    }

    // Login
    public BankAccount login(String accountNumber, String password) {

        if (!accounts.containsKey(accountNumber)) {
            System.out.println("Account not found!");
            return null;
        }

        BankAccount account = accounts.get(accountNumber);

        if (account.checkPassword(password)) {

            System.out.println("Login Successful!");

            return account;
        }

        System.out.println("Incorrect Password!");
        return null;
    }

    // Transfer Money
    public void transferMoney(String senderAccount,
                              String receiverAccount,
                              double amount) {

        if (!accounts.containsKey(senderAccount)) {
            System.out.println("Sender Account Not Found!");
            return;
        }

        if (!accounts.containsKey(receiverAccount)) {
            System.out.println("Receiver Account Not Found!");
            return;
        }

        BankAccount sender = accounts.get(senderAccount);
        BankAccount receiver = accounts.get(receiverAccount);

        if (sender.deductBalance(amount)) {

            receiver.addBalance(amount);

            System.out.println("Transfer Successful!");
            System.out.println("₹" + amount + " transferred from "
                    + sender.getAccountHolderName()
                    + " to "
                    + receiver.getAccountHolderName());

        } else {

            System.out.println("Transfer Failed! Insufficient Balance.");

        }
    }

    // Delete Account
    public void deleteAccount(String accountNumber) {

        if (accounts.containsKey(accountNumber)) {

            accounts.remove(accountNumber);

            System.out.println("Account Deleted Successfully!");

        } else {

            System.out.println("Account Not Found!");

        }
    }

    // Get Account by Account Number
    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
}