/**
 * TransactionLogger class to store transaction history into a file
 */
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionLogger {
    private static final String LOG_FILE = "transaction_log.txt";
    
    /**
     * Log transaction to file
     */
    public static synchronized void logTransaction(String accountNumber, String transactionType, double amount, double balance) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = now.format(formatter);
            
            writer.println(String.format("[%s] Account: %s | Type: %s | Amount: %.2f | Balance: %.2f", 
                timestamp, accountNumber, transactionType, amount, balance));
        } catch (IOException e) {
            System.err.println("Error writing to transaction log: " + e.getMessage());
        }
    }
}

