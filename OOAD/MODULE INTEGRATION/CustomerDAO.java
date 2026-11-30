package com.example.applebanksystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public static void saveCustomer(Customer customer) {
        String sql = "INSERT OR REPLACE INTO customers(id_number, full_name, dob, address, email, postal, income, employment, phone) VALUES(?,?,?,?,?,?,?,?,?)";

        Connection conn = DatabaseConnection.connect();
        if (conn == null) {
            throw new IllegalStateException("DatabaseConnection.connect() returned null. Check your SQLite/JDBC setup.");
        }

        try (Connection c = conn;
             PreparedStatement pstmt = c.prepareStatement(sql)) {

            pstmt.setString(1, customer.getIdNumber());
            pstmt.setString(2, customer.getFullName());
            pstmt.setString(3, customer.getDateOfBirth());
            pstmt.setString(4, customer.getAddress());
            pstmt.setString(5, customer.getEmail());
            pstmt.setString(6, customer.getPostal());
            pstmt.setString(7, customer.getIncome());
            pstmt.setString(8, customer.getEmployment());
            pstmt.setString(9, customer.getPhone());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error saving customer: " + e.getMessage());
            throw new RuntimeException("Failed to save customer", e);
        }
    }

    public static Customer loadCustomer(String idNumber) {
        String sql = "SELECT * FROM customers WHERE id_number = ?";

        Connection conn = DatabaseConnection.connect();
        if (conn == null) {
            System.out.println("Error loading customer: DatabaseConnection.connect() returned null.");
            return null;
        }

        try (Connection c = conn;
             PreparedStatement pstmt = c.prepareStatement(sql)) {

            pstmt.setString(1, idNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                            rs.getString("id_number"),
                            rs.getString("full_name"),
                            rs.getString("dob"),
                            rs.getString("address"),
                            rs.getString("email"),
                            rs.getString("postal"),
                            rs.getString("income"),
                            rs.getString("employment"),
                            rs.getString("phone")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error loading customer: " + e.getMessage());
        }
        return null;
    }

    public static List<Customer> loadAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers";

        Connection conn = DatabaseConnection.connect();
        if (conn == null) {
            System.out.println("Error loading customers: DatabaseConnection.connect() returned null.");
            return customers;
        }

        try (Connection c = conn;
             Statement stmt = c.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                customers.add(new Customer(
                        rs.getString("id_number"),
                        rs.getString("full_name"),
                        rs.getString("dob"),
                        rs.getString("address"),
                        rs.getString("email"),
                        rs.getString("postal"),
                        rs.getString("income"),
                        rs.getString("employment"),
                        rs.getString("phone")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error loading customers: " + e.getMessage());
        }
        return customers;
    }

    public static void updateCustomer(Customer customer) {
        String sql = "UPDATE customers SET full_name=?, dob=?, address=?, email=?, postal=?, income=?, employment=?, phone=? WHERE id_number=?";

        Connection conn = DatabaseConnection.connect();
        if (conn == null) {
            System.out.println("Error updating customer: DatabaseConnection.connect() returned null.");
            return;
        }

        try (Connection c = conn;
             PreparedStatement pstmt = c.prepareStatement(sql)) {

            pstmt.setString(1, customer.getFullName());
            pstmt.setString(2, customer.getDateOfBirth());
            pstmt.setString(3, customer.getAddress());
            pstmt.setString(4, customer.getEmail());
            pstmt.setString(5, customer.getPostal());
            pstmt.setString(6, customer.getIncome());
            pstmt.setString(7, customer.getEmployment());
            pstmt.setString(8, customer.getPhone());
            pstmt.setString(9, customer.getIdNumber());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error updating customer: " + e.getMessage());
        }
    }

    public static void deleteCustomer(String idNumber) {
        String sql = "DELETE FROM customers WHERE id_number=?";

        Connection conn = DatabaseConnection.connect();
        if (conn == null) {
            System.out.println("Error deleting customer: DatabaseConnection.connect() returned null.");
            return;
        }

        try (Connection c = conn;
             PreparedStatement pstmt = c.prepareStatement(sql)) {

            pstmt.setString(1, idNumber);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error deleting customer: " + e.getMessage());
        }
    }
}
