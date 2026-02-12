/**
 * TransactionService class contains deposit and withdrawal methods
 * Uses synchronization for thread safety
 */
public class TransactionService {
    
    /**
     * Deposit amount to account
     * Synchronized to ensure thread safety
     */
    public static synchronized boolean deposit(String accountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return false;
        }
        
        try {
            // Get account from database
            Account account = DatabaseUtility.getAccount(accountNumber);
            if (account == null) {
                System.out.println("Account not found.");
                return false;
            }
            
            // Calculate new balance
            double newBalance = account.getBalance() + amount;
            
            // Update balance in database
            if (DatabaseUtility.updateBalance(accountNumber, newBalance)) {
                // Update balance in array
                Account.updateBalanceInArray(accountNumber, newBalance);
                
                // Save transaction to database
                DatabaseUtility.saveTransaction(accountNumber, "DEPOSIT", amount);
                
                // Log transaction to file
                TransactionLogger.logTransaction(accountNumber, "DEPOSIT", amount, newBalance);
                
                System.out.println("Deposit successful. New balance: " + newBalance);
                return true;
            } else {
                System.out.println("Failed to update balance.");
                return false;
            }
        } catch (Exception e) {
            System.err.println("Error during deposit: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Withdraw amount from account
     * Synchronized to ensure thread safety
     */
    public static synchronized boolean withdraw(String accountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return false;
        }
        
        try {
            // Get account from database
            Account account = DatabaseUtility.getAccount(accountNumber);
            if (account == null) {
                System.out.println("Account not found.");
                return false;
            }
            
            // Check if balance is sufficient
            if (amount > account.getBalance()) {
                System.out.println("Insufficient balance. Current balance: " + account.getBalance());
                return false;
            }
            
            // Calculate new balance
            double newBalance = account.getBalance() - amount;
            
            // Update balance in database
            if (DatabaseUtility.updateBalance(accountNumber, newBalance)) {
                // Update balance in array
                Account.updateBalanceInArray(accountNumber, newBalance);
                
                // Save transaction to database
                DatabaseUtility.saveTransaction(accountNumber, "WITHDRAWAL", amount);
                
                // Log transaction to file
                TransactionLogger.logTransaction(accountNumber, "WITHDRAWAL", amount, newBalance);
                
                System.out.println("Withdrawal successful. New balance: " + newBalance);
                return true;
            } else {
                System.out.println("Failed to update balance.");
                return false;
            }
        } catch (Exception e) {
            System.err.println("Error during withdrawal: " + e.getMessage());
            return false;
        }
    }
}

