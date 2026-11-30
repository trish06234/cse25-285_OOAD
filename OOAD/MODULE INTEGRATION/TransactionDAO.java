package com.example.applebanksystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public static void addTransaction(String accountNumber, String details) {
        String sql = "INSERT INTO transactions(account_number, transaction_details) VALUES(?, ?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, accountNumber);
            pstmt.setString(2, details);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error recording transaction: " + e.getMessage());
        }
    }

    public static List<String> getTransactions(String accountNumber) {
        List<String> history = new ArrayList<>();
        String sql = "SELECT transaction_details FROM transactions WHERE account_number = ? ORDER BY id ASC";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, accountNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    history.add(rs.getString("transaction_details"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }
        return history;
    }
}
