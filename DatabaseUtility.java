/**
 * DatabaseUtility class to manage JDBC connection and database operations
 */
import java.sql.*;

public class DatabaseUtility {
    private static Connection connection = null;
    
    // Database configuration - Update these values according to your setup
    private static final String DB_URL = "jdbc:mysql://localhost:3306/banking_system";
    private static final String DB_USER = "banking_user";
    private static final String DB_PASSWORD = "banking123";
    
    // For Oracle Database, use:
    // private static final String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
    // private static final String DB_USER = "system";
    // private static final String DB_PASSWORD = "password";
    
    /**
     * Establish database connection
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // For MySQL 8.4+ (driver is auto-loaded via SPI)
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                
                // For Oracle Database, use:
                // Class.forName("oracle.jdbc.driver.OracleDriver");
                // connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            }
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
        }
        return connection;
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
    
    /**
     * Create a new account in database
     */
    public static boolean createAccount(Account account) {
        try {
            Connection conn = getConnection();
            String query = "INSERT INTO accounts (account_number, account_holder_name, balance) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, account.getAccountNumber());
            pstmt.setString(2, account.getAccountHolderName());
            pstmt.setDouble(3, account.getBalance());
            
            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error creating account: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get account details from database
     */
    public static Account getAccount(String accountNumber) {
        try {
            Connection conn = getConnection();
            String query = "SELECT * FROM accounts WHERE account_number = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, accountNumber);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Account account = new Account(
                    rs.getString("account_number"),
                    rs.getString("account_holder_name"),
                    rs.getDouble("balance")
                );
                rs.close();
                pstmt.close();
                return account;
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Error retrieving account: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Update account balance in database
     */
    public static boolean updateBalance(String accountNumber, double newBalance) {
        try {
            Connection conn = getConnection();
            String query = "UPDATE accounts SET balance = ? WHERE account_number = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, accountNumber);
            
            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Save transaction to database
     */
    public static boolean saveTransaction(String accountNumber, String transactionType, double amount) {
        try {
            Connection conn = getConnection();
            String query = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, transactionType);
            pstmt.setDouble(3, amount);
            
            int result = pstmt.executeUpdate();
            pstmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error saving transaction: " + e.getMessage());
            return false;
        }
    }
}

