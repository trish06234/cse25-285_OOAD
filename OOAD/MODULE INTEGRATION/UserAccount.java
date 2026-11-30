package com.example.applebanksystem;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class UserAccount {

    private String accountNumber;
    private String password;
    private String idNumber;
    private String fullName;
    private String dateOfBirth;
    private String address;
    private String email;
    private String postal;
    private String income;
    private String employment;
    private String accountType;
    private String phone;
    private String creationDate;
    private double balance;
    private List<String> transactionHistory;

    public UserAccount(String accountNumber,String password,String idNumber,String fullName,String dateOfBirth,String address,String email,String postal,String income,String employment,
                       String accountType,String phone,String creationDate,double balance,List<String> history) {

        this.accountNumber = accountNumber;
        this.password = password;
        this.idNumber = idNumber;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.email = email;
        this.postal = postal;
        this.income = income;
        this.employment = employment;
        this.accountType = accountType;
        this.phone = phone;
        this.creationDate = (creationDate != null && !creationDate.trim().isEmpty()) ? creationDate.trim() : LocalDate.now().toString();
        this.balance = balance;
        this.transactionHistory = (history != null) ? new ArrayList<>(history) : new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (canWithdraw(amount)) {
            balance -= amount;
        }
    }

    public boolean canWithdraw(double amount) {
        if (amount <= 0 || accountType == null) {
            return false;
        }

        LocalDate accountDate = parseCreationDate();
        LocalDate currentDate = LocalDate.now();
        String normalizedType = accountType.trim().toLowerCase();

        if (normalizedType.equals("savings") || normalizedType.equals("savings account")) {
            long yearsElapsed = ChronoUnit.YEARS.between(accountDate, currentDate);
            if (yearsElapsed < 2) {
                return false;
            }
            return amount <= balance;
        }

        if (normalizedType.equals("investment") || normalizedType.equals("investment account")) {
            long monthsElapsed = ChronoUnit.MONTHS.between(accountDate, currentDate);
            if (monthsElapsed < 6) {
                return false;
            }
            return amount < balance;
        }

        if (normalizedType.equals("cheque") || normalizedType.equals("cheque account")) {
            return amount < balance;
        }

        return amount <= balance;
    }

    private LocalDate parseCreationDate() {
        try {
            return LocalDate.parse(creationDate);
        } catch (DateTimeParseException e) {
            return LocalDate.now();
        }
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setTransactionHistory(List<String> transactionHistory) {
        this.transactionHistory = (transactionHistory != null) ? new ArrayList<>(transactionHistory) : new ArrayList<>();
    }

    public String getAccountNumber() { 
        return accountNumber; 
    }
    public String getPassword() { 
        return password; 
    }
    public String getIdNumber() { 
        return idNumber; 
    }
    public String getFullName() { 
        return fullName; 
    }
    public String getDateOfBirth() { 
        return dateOfBirth; 
    }
    public String getAddress() { 
        return address; 
    }
    public String getEmail() { 
        return email; 
    }
    public String getPostal() { 
        return postal; 
    }
    public String getIncome() { 
        return income; 
    }
    public String getEmployment() { 
        return employment; 
    }
    public String getAccountType() { 
        return accountType; 
    }
    public String getPhone() { 
        return phone;
    }
    public String getCreationDate() { 
        return creationDate; 
    }
    public double getBalance() { 
        return balance; 
    }
    public List<String> getTransactionHistory() { 
        return transactionHistory;
    }
}
