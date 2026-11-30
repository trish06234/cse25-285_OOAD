package com.example.applebanksystem;

import java.sql.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountDAO {

    public static void saveAccount(UserAccount user) {
        String sql = "INSERT OR REPLACE INTO accounts(account_number, password, id_number, full_name, dob, address, email, postal, income, employment, account_type, phone, creation_date, balance) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getAccountNumber());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getIdNumber());
            pstmt.setString(4, user.getFullName());
            pstmt.setString(5, user.getDateOfBirth());
            pstmt.setString(6, user.getAddress());
            pstmt.setString(7, user.getEmail());
            pstmt.setString(8, user.getPostal());
            pstmt.setString(9, user.getIncome());
            pstmt.setString(10, user.getEmployment());
            pstmt.setString(11, user.getAccountType());
            pstmt.setString(12, user.getPhone());
            pstmt.setString(13, user.getCreationDate());
            pstmt.setDouble(14, user.getBalance());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving account: " + e.getMessage());
        }
    }

    public static Map<String, UserAccount> loadAllAccounts() {
        Map<String, UserAccount> users = new HashMap<>();
        String sql = "SELECT * FROM accounts";

        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String accNum = rs.getString("account_number");
                List<String> history = TransactionDAO.getTransactions(accNum);

                UserAccount user = new UserAccount(accNum,rs.getString("password"),rs.getString("id_number"),rs.getString("full_name"),rs.getString("dob"),rs.getString("address"),rs.getString("email"),rs.getString("postal"),
                        rs.getString("income"),rs.getString("employment"),rs.getString("account_type"),rs.getString("phone"),rs.getString("creation_date"),rs.getDouble("balance"),
                        history);

                users.put(accNum, user);
            }
        } catch (SQLException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
        return users;
    }

    public static void updateBalance(String accountNumber, double newBalance) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, accountNumber);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating balance: " + e.getMessage());
        }
    }

    public static void addTransaction(String accountNumber, String details) {
        TransactionDAO.addTransaction(accountNumber, details);
    }

    public static void deleteAccount(String accountNumber) {
        String deleteTx = "DELETE FROM transactions WHERE account_number = ?";
        String deleteAcc = "DELETE FROM accounts WHERE account_number = ?";

        try (Connection conn = DatabaseConnection.connect()) {
            try (PreparedStatement ps1 = conn.prepareStatement(deleteTx)) {
                ps1.setString(1, accountNumber);
                ps1.executeUpdate();
            }
            try (PreparedStatement ps2 = conn.prepareStatement(deleteAcc)) {
                ps2.setString(1, accountNumber);
                ps2.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Error deleting account: " + e.getMessage());
        }
    }
}
