package com.example.applebanksystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:applebank.db";
    private static volatile boolean schemaInitialized = false;

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC driver not found on classpath: " + e.getMessage());
        }
    }

    public static Connection connect() {
        try {
            Connection conn = DriverManager.getConnection(URL);
            if (conn != null && !schemaInitialized) {
                synchronized (DatabaseConnection.class) {
                    if (!schemaInitialized) {
                        ensureSchema(conn);
                        schemaInitialized = true;
                    }
                }
            }
            return conn;
        } catch (SQLException e) {
            System.out.println("Database Connection Error: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    private static void ensureSchema(Connection conn) throws SQLException {
        String createCustomersSql = "CREATE TABLE IF NOT EXISTS customers ("
                + "id_number TEXT PRIMARY KEY, "
                + "full_name TEXT NOT NULL, "
                + "dob TEXT, "
                + "address TEXT, "
                + "email TEXT, "
                + "postal TEXT, "
                + "income TEXT, "
                + "employment TEXT, "
                + "phone TEXT"
                + ")";

        String createAccountsSql = "CREATE TABLE IF NOT EXISTS accounts ("
                + "account_number TEXT PRIMARY KEY, "
                + "password TEXT NOT NULL, "
                + "id_number TEXT, "
                + "full_name TEXT, "
                + "dob TEXT, "
                + "address TEXT, "
                + "email TEXT, "
                + "postal TEXT, "
                + "income TEXT, "
                + "employment TEXT, "
                + "account_type TEXT, "
                + "phone TEXT, "
                + "creation_date TEXT, "
                + "balance REAL NOT NULL DEFAULT 0.0"
                + ")";

        String createTransactionsSql = "CREATE TABLE IF NOT EXISTS transactions ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "account_number TEXT NOT NULL, "
                + "transaction_details TEXT NOT NULL"
                + ")";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createCustomersSql);
            stmt.execute(createAccountsSql);
            stmt.execute(createTransactionsSql);
        }
    }
}
