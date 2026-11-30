package com.example.applebanksystem;

import java.util.Map;

public class AccountController {

    public boolean deposit(UserAccount account, double amount) {
        if (account == null || amount <= 0) {
            return false;
        }

        account.deposit(amount);
        AccountDAO.updateBalance(account.getAccountNumber(), account.getBalance());

        String entry = "Deposit +P" + String.format("%.2f", amount)
                + " | Balance: P" + String.format("%.2f", account.getBalance());
        TransactionDAO.addTransaction(account.getAccountNumber(), entry);
        account.getTransactionHistory().add(entry);
        return true;
    }

    public boolean withdraw(UserAccount account, double amount) {
        if (account == null || amount <= 0 || !account.canWithdraw(amount)) {
            return false;
        }

        account.withdraw(amount);
        AccountDAO.updateBalance(account.getAccountNumber(), account.getBalance());

        String entry = "Withdraw -P" + String.format("%.2f", amount)
                + " | Balance: P" + String.format("%.2f", account.getBalance());
        TransactionDAO.addTransaction(account.getAccountNumber(), entry);
        account.getTransactionHistory().add(entry);
        return true;
    }

    public boolean transfer(UserAccount sender, String recipientAccountNumber, double amount) {
        if (sender == null || recipientAccountNumber == null || !recipientAccountNumber.matches("\\d{9}")) {
            return false;
        }
        if (sender.getAccountNumber().equals(recipientAccountNumber) || amount <= 0) {
            return false;
        }
        if (!withdraw(sender, amount)) {
            return false;
        }

        Map<String, UserAccount> accounts = AccountDAO.loadAllAccounts();
        UserAccount recipient = accounts.get(recipientAccountNumber);
        if (recipient != null) {
            recipient.deposit(amount);
            AccountDAO.updateBalance(recipient.getAccountNumber(), recipient.getBalance());
            TransactionDAO.addTransaction(
                    recipient.getAccountNumber(),
                    "Transfer from " + sender.getAccountNumber() + " +P" + String.format("%.2f", amount)
                            + " | Balance: P" + String.format("%.2f", recipient.getBalance())
            );
        }

        String outEntry = "Transfer to " + recipientAccountNumber + " -P" + String.format("%.2f", amount)
                + " | Balance: P" + String.format("%.2f", sender.getBalance());
        TransactionDAO.addTransaction(sender.getAccountNumber(), outEntry);
        sender.getTransactionHistory().add(outEntry);
        return true;
    }
}
