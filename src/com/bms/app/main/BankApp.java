package com.bms.app.main;

import com.bms.app.dao.BankDAO;
import com.bms.app.dao.BankDAOImpl;
import com.bms.app.model.Account;
import com.bms.app.model.Transactions;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;


public class BankApp {
    public static void main(String[]args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        BankDAOImpl bank = new BankDAOImpl();
        while (true) {
            System.out.println("---WELCOME TO JDBC Bank----\n");
            System.out.println(("1) For Account Creation"));
            System.out.println("2) For Deposite");
            System.out.println("3) For Withdrawl");
            System.out.println("4) For Checking Transaction History");
            System.out.println("5) Exit\n");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    Account acc1 = new Account();
                    System.out.println("Enter you Name...");
                    acc1.name = sc.nextLine();
                    System.out.println("Enter balance..");
                    acc1.balance = sc.nextInt();
                    bank.createAccount(acc1);
                    break;
                case 2:
                    System.out.print("Enter The Account Number...\n");
                    long accNumber = sc.nextLong();
                    System.out.println("Enter The Amount...\n");
                    int amount = sc.nextInt();
                    Transactions Transaction = new Transactions(accNumber, "deposite", amount);
                    bank.deposite(accNumber, amount, Transaction);
                    break;
                case 3:
                    System.out.print("Enter The Account Number...\n");
                    long accNumberWithdraw = sc.nextLong();
                    System.out.println("Enter The Amount...\n");
                    int amountWithdraw = sc.nextInt();
                    Transactions TransactionWithraw = new Transactions(accNumberWithdraw, "withdraw", amountWithdraw);
                    bank.withdraw(accNumberWithdraw, amountWithdraw, TransactionWithraw);
                    break;
                case 4:
                    System.out.print("Enter The Account Number...\n");
                    long accNumberTransactionHistoryCheck = sc.nextLong();
                    ArrayList<String> transaction_history = bank.transaction_history(accNumberTransactionHistoryCheck);
                    for (String s : transaction_history) {
                        System.out.println(s);
                    }
                    break;
                case 5:
                    System.exit(1);
                default:
                    System.out.println("Invalid Choice...");
            }
        }
    }

}
