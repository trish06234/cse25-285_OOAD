package com.example.applebanksystem;

public class ChequeAccount extends Account {

    public ChequeAccount(String accountNumber,
                         String password,
                         Customer customer) {

        super(accountNumber, password, customer);
    }

    @Override
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance -= amount;

            transactionHistory.add(
                    "Withdrawal: P" + amount
            );
        }
    }
}
