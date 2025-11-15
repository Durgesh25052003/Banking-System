package com.bms.app.model;

import java.time.LocalDate;
import java.sql.Date;
import java.util.Locale;
import java.util.Random;

public class Account {
    public long accountNumber;
    public String name;
    public int balance;
    public Date createdAt;

    public Account(){
        Random random = new Random();
        long min = 100_000_000_000L; // Smallest 12-digit number
        long max = 999_999_999_999L; // Largest 12-digit number
        this.accountNumber= min+(long)(random.nextDouble()*(max-min+1));
    }
    public void setName(String Name){
        this.name=Name;
    }
    public void setBalance(int balance){
        this.balance=balance;
    }
}
