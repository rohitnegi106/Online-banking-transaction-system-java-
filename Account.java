/**
 * Account class to store account details
 * Uses arrays for temporary storage
 */
public class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    
    // Arrays for temporary account storage
    private static String[] accountNumbers = new String[100];
    private static String[] accountHolderNames = new String[100];
    private static double[] balances = new double[100];
    private static int accountCount = 0;
    
    // Constructor
    public Account(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    
    // Getters and Setters
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    // Method to add account to temporary array storage
    public static void addToArray(Account account) {
        if (accountCount < accountNumbers.length) {
            accountNumbers[accountCount] = account.getAccountNumber();
            accountHolderNames[accountCount] = account.getAccountHolderName();
            balances[accountCount] = account.getBalance();
            accountCount++;
        }
    }
    
    // Method to find account in array by account number
    public static Account findInArray(String accountNumber) {
        for (int i = 0; i < accountCount; i++) {
            if (accountNumbers[i] != null && accountNumbers[i].equals(accountNumber)) {
                return new Account(accountNumbers[i], accountHolderNames[i], balances[i]);
            }
        }
        return null;
    }
    
    // Method to update balance in array
    public static void updateBalanceInArray(String accountNumber, double newBalance) {
        for (int i = 0; i < accountCount; i++) {
            if (accountNumbers[i] != null && accountNumbers[i].equals(accountNumber)) {
                balances[i] = newBalance;
                break;
            }
        }
    }
    
    // Method to get account count
    public static int getAccountCount() {
        return accountCount;
    }
}

