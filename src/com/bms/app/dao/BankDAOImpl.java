package com.bms.app.dao;

import com.bms.app.model.Account;
import com.bms.app.model.Transactions;
import com.bms.app.util.DBConnection;


import java.sql.*;
import java.sql.SQLException;
import java.util.ArrayList;

public class BankDAOImpl implements BankDAO {
    @Override
    public void createAccount(Account account) {
        String createAccount = "INSERT into accounts(account_number,name,balance)values(?,?,?)";
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(createAccount);
            ps.setLong(1, account.accountNumber);
            ps.setString(2, account.name);
            ps.setInt(3, account.balance);
            ps.executeUpdate();
            System.out.println("Account Created Successfully ✅");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deposite(long account_number, double amount, Transactions Transaction) throws SQLException {
        String sqlStatement = "UPDATE accounts set balance=balance+? where account_number=?";
        String sqlStatementTransaction = "INSERT into transactions(transactions_id,account_number,type,amount) values(?,?,?,?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            // Deposite
            PreparedStatement ps = conn.prepareStatement(sqlStatement);
            ps.setLong(2, account_number);
            ps.setDouble(1, amount);
            ps.executeUpdate();
            //Transaction Update
            PreparedStatement psTransaction = conn.prepareStatement(sqlStatementTransaction);
            psTransaction.setInt(1, Transaction.getTransaction_id());
            psTransaction.setLong(2, account_number);
            psTransaction.setString(3, Transaction.getType());
            psTransaction.setDouble(4, Transaction.getAmount());
            psTransaction.executeUpdate();
            conn.commit();
            System.out.println("Amount Deposite Successful and Transaction History Updated ✅");
        } catch (SQLException e) {
            conn.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void withdraw(long account_number, double amount, Transactions Transaction) throws SQLException {
        String sqlStatement = "UPDATE accounts set balance=balance-? where account_number=?";
        String sqlStatementTransaction = "INSERT into transactions(transactions_id,account_number,type,amount) values(?,?,?,?)";
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            //Withdrawl
            PreparedStatement ps = conn.prepareStatement(sqlStatement);
            ps.setLong(2, account_number);
            ps.setDouble(1, amount);
            ps.executeUpdate();
            //Transaction Update
            PreparedStatement psTransaction = conn.prepareStatement(sqlStatementTransaction);
            psTransaction.setInt(1, Transaction.getTransaction_id());
            psTransaction.setLong(2, account_number);
            psTransaction.setString(3, Transaction.getType());
            psTransaction.setDouble(4, Transaction.getAmount());
            psTransaction.executeUpdate();
            conn.commit();
            System.out.println("Amount Withdrawl Successful and Transaction History Updated ✅");
        } catch (SQLException e) {
            conn.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public ArrayList<String> transaction_history(long account_number) {
        String sqlStatement = "SELECT * FROM transactions t RIGHT JOIN accounts a on t.account_number=a.account_number where t.account_number=? ";
        ArrayList<String> transactionsHistory = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sqlStatement);
            ps.setLong(1, account_number);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String statement = account_number +"\t"+ rs.getString("name")+"\t"+ rs.getString("type") +"\t"+ rs.getInt("amount");
                transactionsHistory.add(statement);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactionsHistory;
    }
}
