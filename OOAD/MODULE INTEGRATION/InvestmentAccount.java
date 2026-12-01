package com.example.applebanksystem;

import java.time.LocalDate;

public class InvestmentAccount extends Account implements InterestBearing {

    public static final double MINIMUM_OPENING_DEPOSIT = 500.0;

    public InvestmentAccount(String accountNumber, String password, Customer customer, double initialDeposit) {
        super(accountNumber, password, customer);
        if (initialDeposit < MINIMUM_OPENING_DEPOSIT) {
            throw new IllegalArgumentException(
                    "Investment Account requires a minimum opening deposit of P"
                            + String.format("%.2f", MINIMUM_OPENING_DEPOSIT));
        }
        deposit(initialDeposit);
    }

    @Override
    public void withdraw(double amount) {
        LocalDate today = LocalDate.now();
        LocalDate earliestFromOpen = openedDate.plusMonths(6);

        if (today.isBefore(earliestFromOpen)) {
            System.out.println("Withdrawal denied: Investment withdrawals are not allowed within 6 months of opening (eligible from "
                    + earliestFromOpen + ").");
            return;
        }

        if (lastWithdrawalDate != null) {
            LocalDate nextAllowedDate = lastWithdrawalDate.plusMonths(6);
            if (today.isBefore(nextAllowedDate)) {
                System.out.println("Withdrawal denied: Only one withdrawal is allowed every 6 months (next eligible on "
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
        double interest = balance * 0.05;
        balance += interest;
        transactionHistory.add("Interest (5.00%): +P" + String.format("%.2f", interest));
    }
}
