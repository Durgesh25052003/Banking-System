package com.bms.app.model;

import java.sql.Date;
import java.util.Random;

public class Transactions {
    private int transaction_id;
    private long account_number;
    private String type;
    private double amount;
    private Date transaction_date;

    public Transactions(long account_number, String type, double amount) {
        Random random = new Random();
        int min = 100000000; // Smallest 10-digit number
        int max = 999999999; // Largest 10-digit number
        this.transaction_id=min+(int)(random.nextDouble()*(max-min+1));
        this.account_number = account_number;
        this.amount = amount;
        this.type = type;
    }

    public int getTransaction_id(){
        return this.transaction_id;
    }

    public long getAccount_number(){
        return this.account_number;
    }

    public String getType(){
        return this.type;
    }

    public double getAmount(){
        return this.amount;
    }

    public Date getTransaction_date(){
        return this.transaction_date;
    }
}
