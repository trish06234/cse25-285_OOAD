package com.example.applebanksystem;

import java.time.LocalDate;

public class SavingsAccount extends Account implements InterestBearing {

    public SavingsAccount(String accountNumber, String password, Customer customer) {
        super(accountNumber, password, customer);
    }

    @Override
    public void withdraw(double amount) {
        LocalDate today = LocalDate.now();
        LocalDate earliestFromOpen = openedDate.plusYears(2);

        if (today.isBefore(earliestFromOpen)) {
            System.out.println("Withdrawal denied: Savings withdrawals are not allowed within 2 years of opening (eligible from "
                    + earliestFromOpen + ").");
            return;
        }

        if (lastWithdrawalDate != null) {
            LocalDate nextAllowedDate = lastWithdrawalDate.plusYears(2);
            if (today.isBefore(nextAllowedDate)) {
                System.out.println("Withdrawal denied: Only one withdrawal is allowed every 2 years (next eligible on "
                        + nextAllowedDate + ").");
                return;
            }
        }

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            lastWithdrawalDate = today;
            transactionHistory.add("Withdrawal: -P" + String.format("%.2f", amount));
        } else {
            System.out.println("Withdrawal failed: Invalid amount or insufficient balance.");
        }
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.0005;
        balance += interest;
        transactionHistory.add("Interest (0.05%): +P" + String.format("%.2f", interest));
    }
}
