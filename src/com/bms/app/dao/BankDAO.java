package com.bms.app.dao;

import com.bms.app.model.Account;
import com.bms.app.model.Transactions;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public interface BankDAO {
   void createAccount(Account account);
   void deposite(long account_number,double amount,Transactions Transaction) throws SQLException;
   void withdraw(long account_number,double amount,Transactions Transaction) throws SQLException;
//   void checkBalance(int account_number);
   ArrayList<String> transaction_history(long account_number);
}
