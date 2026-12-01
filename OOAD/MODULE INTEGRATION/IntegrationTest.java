package com.example.applebanksystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;

public class IntegrationTest {

    public static void main(String[] args) {
        LoginController loginCtrl = new LoginController();
        AccountController accCtrl = new AccountController();

        String testAccNum = "888777666";
        String testPass = "Test@123";

        AccountDAO.deleteAccount(testAccNum);
        CustomerDAO.deleteCustomer("BW-999888");

        Customer customer = new Customer("BW-999888","Boitumelo Kgosi","2001-04-18","Gaborone","boitumelo@gmail.com","P.O. Box 200","Salary","Software Developer","72000111"
        );

        UserAccount account = new UserAccount(testAccNum,testPass,customer.getIdNumber(),customer.getFullName(),customer.getDateOfBirth(),customer.getAddress(),customer.getEmail(),customer.getPostal(),
                customer.getIncome(),customer.getEmployment(),"Cheque Account",customer.getPhone(),LocalDate.now().toString(),500.0,new ArrayList<>() );

        boolean regOk = loginCtrl.register(customer, account);
        assertTrue(regOk, "Registration should succeed");

        UserAccount loggedIn = loginCtrl.login(testAccNum, testPass);
        assertTrue(loggedIn != null, "Login should succeed with valid credentials");
        assertTrue(loginCtrl.login(testAccNum, "wrongpass") == null, "Login should reject wrong password");

        assertTrue(accCtrl.deposit(loggedIn, 400.0), "Deposit of P400 should succeed");
        assertTrue(accCtrl.withdraw(loggedIn, 250.0), "Withdrawal of P250 should succeed");

        Map<String, UserAccount> reloadedMap = AccountDAO.loadAllAccounts();
        UserAccount reloaded = reloadedMap.get(testAccNum);
        assertTrue(reloaded != null, "Reloaded account should exist in SQLite");
        assertTrue(Math.abs(reloaded.getBalance() - 1150.0) < 0.001,
                "Expected balance P1150.00 but got P" + reloaded.getBalance());
        assertTrue(reloaded.getTransactionHistory().size() >= 3,
                "Expected at least 3 transaction entries in database");

        System.out.println("ALL INTEGRATION TESTS PASSED!");
        System.out.println("Final Persisted Balance: P" + String.format("%.2f", reloaded.getBalance()));
        System.out.println("Persisted Transactions: " + reloaded.getTransactionHistory().size());

        AccountDAO.deleteAccount(testAccNum);
        CustomerDAO.deleteCustomer("BW-999888");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }
    }
}
