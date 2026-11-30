package com.example.applebanksystem;

import java.util.Map;

public class LoginController {

    public boolean register(Customer customer, UserAccount account) {
        if (customer == null || account == null) {
            return false;
        }
        if (account.getAccountNumber() == null || !account.getAccountNumber().matches("\\d{9}")) {
            return false;
        }
        if (account.getPassword() == null || account.getPassword().length() < 4) {
            return false;
        }
        if ("Investment Account".equalsIgnoreCase(account.getAccountType()) && account.getBalance() < 500.0) {
            return false;
        }

        CustomerDAO.saveCustomer(customer);
        AccountDAO.saveAccount(account);

        String entry = "Opened Account (" + account.getAccountType() + ") | Balance: P"
                + String.format("%.2f", account.getBalance());
        TransactionDAO.addTransaction(account.getAccountNumber(), entry);
        account.getTransactionHistory().add(entry);
        return true;
    }

    public UserAccount login(String accountNumber, String password) {
        if (accountNumber == null || !accountNumber.matches("\\d{9}") || password == null) {
            return null;
        }
        Map<String, UserAccount> accounts = AccountDAO.loadAllAccounts();
        UserAccount account = accounts.get(accountNumber.trim());
        if (account != null && password.equals(account.getPassword())) {
            return account;
        }
        return null;
    }
}
