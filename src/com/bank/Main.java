package com.bank;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("     BANK MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    bank.createAccount(accNo, name, password, balance);

                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    String loginAcc = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPass = sc.nextLine();

                    BankAccount account = bank.login(loginAcc, loginPass);

                    if (account != null) {

                        boolean loggedIn = true;

                        while (loggedIn) {

                            System.out.println("\n---------------------------------");
                            System.out.println("Welcome " + account.getAccountHolderName());
                            System.out.println("---------------------------------");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Transfer Money");
                            System.out.println("4. Check Balance");
                            System.out.println("5. Delete Account");
                            System.out.println("6. Logout");
                            System.out.print("Enter Choice: ");

                            int option = sc.nextInt();

                            switch (option) {

                                case 1:

                                    System.out.print("Enter Amount: ");
                                    double deposit = sc.nextDouble();

                                    account.deposit(deposit);

                                    break;

                                case 2:

                                    System.out.print("Enter Amount: ");
                                    double withdraw = sc.nextDouble();

                                    account.withdraw(withdraw);

                                    break;

                                case 3:

                                    sc.nextLine(); // Consume newline

                                    System.out.print("Enter Receiver Account Number: ");
                                    String receiver = sc.nextLine();

                                    System.out.print("Enter Amount: ");
                                    double amount = sc.nextDouble();

                                    bank.transferMoney(
                                            account.getAccountNumber(),
                                            receiver,
                                            amount
                                    );

                                    break;

                                case 4:

                                    System.out.println("Current Balance: ₹" + account.getBalance());

                                    break;

                                case 5:

                                    bank.deleteAccount(account.getAccountNumber());

                                    loggedIn = false;

                                    break;

                                case 6:

                                    loggedIn = false;

                                    System.out.println("Logged Out Successfully!");

                                    break;

                                default:

                                    System.out.println("Invalid Choice!");

                            }

                        }

                    }

                    break;

                case 3:

                    System.out.println("Thank you for using our Bank!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }
}