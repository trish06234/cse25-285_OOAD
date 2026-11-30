import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:applebank.db";

    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
            ensureSchema(conn);
        } catch (SQLException e) {
            System.out.println("Database Connection Error: " + e.getMessage());
        }
        return conn;
    }

    private static void ensureSchema(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS customers (
                    id_number TEXT PRIMARY KEY,full_name TEXT NOT NULL,dob TEXT,address TEXT,email TEXT,postal TEXT,income TEXT,employment TEXT,phone TEXT)""");
                    
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS accounts (account_number TEXT PRIMARY KEY,password TEXT NOT NULL,id_number TEXT,full_name TEXT,dob TEXT,address TEXT,email TEXT,postal TEXT,income TEXT,
                    employment TEXT,account_type TEXT,phone TEXT,creation_date TEXT,balance REAL NOT NULL DEFAULT 0.0)""");
                    
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS transactions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,account_number TEXT NOT NULL,transaction_details TEXT NOT NULL)""");
        }
    }
}