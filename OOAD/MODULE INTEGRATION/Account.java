package com.example.applebanksystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    protected String accountNumber;
    protected String password;
    protected double balance;
    protected Customer customer;
    protected LocalDate openedDate;
    protected LocalDate lastWithdrawalDate;
    protected List<String> transactionHistory;

    public Account(String accountNumber, String password, Customer customer) {
        this.accountNumber = accountNumber;
        this.password = password;
        this.customer = customer;
        this.balance = 0.0;
        this.openedDate = LocalDate.now();
        this.lastWithdrawalDate = null;

        transactionHistory = new ArrayList<>();
        transactionHistory.add("Account Opened on " + openedDate);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposit: P" + String.format("%.2f", amount));
        }
    }

    public abstract void withdraw(double amount);

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    public LocalDate getLastWithdrawalDate() {
        return lastWithdrawalDate;
    }

    public List<String> getTransactionHistory() {
        return transactionHistory;
    }

    public Customer getCustomer() {
        return customer;
    }
}
