/**
 * MainApp class contains main() method
 * Displays menu and controls flow
 */
import java.util.Scanner;

public class MainApp {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  ONLINE BANKING TRANSACTION SYSTEM");
        System.out.println("========================================");
        System.out.println();
        
        int choice;
        
        // Loop continues until user exits the program
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositAmount();
                    break;
                case 3:
                    withdrawAmount();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    System.out.println("Thank you for using Online Banking Transaction System!");
                    DatabaseUtility.closeConnection();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        } while (choice != 5);
        
        scanner.close();
    }
    
    /**
     * Display menu options
     */
    private static void displayMenu() {
        System.out.println("1. Create account");
        System.out.println("2. Deposit amount");
        System.out.println("3. Withdraw amount");
        System.out.println("4. Check balance");
        System.out.println("5. Exit");
        System.out.println();
    }
    
    /**
     * Create a new bank account
     */
    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        // Check if account already exists
        Account existingAccount = DatabaseUtility.getAccount(accountNumber);
        if (existingAccount != null) {
            System.out.println("Account already exists with this account number.");
            return;
        }
        
        System.out.print("Enter account holder name: ");
        String accountHolderName = scanner.nextLine();
        
        System.out.print("Enter initial balance: ");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        if (initialBalance < 0) {
            System.out.println("Initial balance cannot be negative.");
            return;
        }
        
        // Create account object
        Account account = new Account(accountNumber, accountHolderName, initialBalance);
        
        // Store in database using JDBC
        if (DatabaseUtility.createAccount(account)) {
            // Add to temporary array storage
            Account.addToArray(account);
            System.out.println("Account created successfully!");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Initial Balance: " + initialBalance);
        } else {
            System.out.println("Failed to create account. Please try again.");
        }
    }
    
    /**
     * Deposit amount to account
     */
    private static void depositAmount() {
        System.out.println("\n--- Deposit Amount ---");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        TransactionService.deposit(accountNumber, amount);
    }
    
    /**
     * Withdraw amount from account
     */
    private static void withdrawAmount() {
        System.out.println("\n--- Withdraw Amount ---");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        TransactionService.withdraw(accountNumber, amount);
    }
    
    /**
     * Check balance of account
     */
    private static void checkBalance() {
        System.out.println("\n--- Check Balance ---");
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        Account account = DatabaseUtility.getAccount(accountNumber);
        if (account != null) {
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Account Holder: " + account.getAccountHolderName());
            System.out.println("Current Balance: " + account.getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }
}

