# Online Banking Transaction System

## Project Description

The Online Banking Transaction System is a console-based core Java application developed to perform banking operations such as account creation, deposit, withdrawal, and balance enquiry. The system stores account details in a database using JDBC and also maintains transaction history using file handling. Multithreading is used to handle multiple transactions safely.

## Technologies Used

- **Core Java**
- **JDK 21**
- **JDBC** (Java Database Connectivity)
- **MySQL Database**
- **File Handling**
- **Console Application**

## Advanced Concepts Used

- **Arrays** - Temporary account storage
- **Loops** - Menu driver execution
- **Methods** - Transaction logic
- **JDBC Connectivity** - Database operations
- **File Handling** - Transaction logs
- **Multithreading** - Concurrent transaction handling
- **Synchronization** - Thread-safe operations
- **Exception Handling** - Error management

## Project Structure

### 1. MainApp.java
- Contains `main()` method
- Displays menu and controls flow
- Menu-driven console interface

### 2. Account.java
- Stores account details
- Uses arrays for temporary storage
- Provides methods to manage account data in arrays

### 3. TransactionService.java
- Contains deposit and withdrawal methods
- Uses synchronization for thread safety
- Ensures safe concurrent transactions

### 4. DatabaseUtility.java
- Manages JDBC connection and database operations
- Handles account creation, retrieval, and balance updates
- Saves transaction records to database

### 5. TransactionLogger.java
- Stores transaction history into a file
- Logs all transactions with timestamp
- Uses file handling for persistent storage

## Getting Started

### Download or Clone the Project

1. **If downloading from GitHub:**
   - Download the project as ZIP file
   - Extract it to a folder of your choice (e.g., `C:\Projects\` on Windows or `~/Projects/` on Linux/Mac)
   - Remember the path where you extracted the project

2. **If cloning from GitHub:**
   ```bash
   git clone https://github.com/rohitnegi106/Online-banking-transaction-system-java-
   cd online-banking-transaction-system
   ```

3. **Note your project folder path:**
   - This is the folder containing all `.java` files (MainApp.java, Account.java, etc.)
   - You'll need to navigate to this folder in terminal/command prompt for compilation and running

---

## Prerequisites

Before starting, make sure you have:

1. **JDK 21** installed on your system
2. **MySQL Database** installed and running
3. **MySQL JDBC Driver** (mysql-connector-j-8.4.0.jar or similar)

---

## Installation and Setup Guide

### Step 1: Install JDK 21

#### For Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install openjdk-21-jdk -y
```

Verify installation:
```bash
java -version
javac -version
```
Both should show version 21.

#### For Windows:
1. Download JDK 21 from: https://www.oracle.com/java/technologies/downloads/#java21
2. Run the installer and follow the setup wizard
3. Add Java to PATH environment variable
4. Open Command Prompt and verify:
```cmd
java -version
javac -version
```

#### For Mac:
```bash
# Using Homebrew
brew install openjdk@21

# Or download from Oracle website
# https://www.oracle.com/java/technologies/downloads/#java21
```

Verify installation:
```bash
java -version
javac -version
```

---

### Step 2: Install MySQL Database

#### For Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install mysql-server -y
sudo systemctl start mysql
sudo systemctl enable mysql
```

#### For Windows:
1. Download MySQL Installer from: https://dev.mysql.com/downloads/installer/
2. Run the installer
3. Choose "Developer Default" or "Server only"
4. Set root password during installation
5. Complete the setup wizard

#### For Mac:
```bash
# Using Homebrew
brew install mysql
brew services start mysql
```

Or download from: https://dev.mysql.com/downloads/mysql/

---

### Step 3: Create Database and Tables

#### For Linux/Mac:

1. Login to MySQL:
```bash
sudo mysql -u root
```

2. Inside MySQL prompt, run these commands:
```sql
CREATE DATABASE banking_system;
USE banking_system;

CREATE TABLE accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    account_holder_name VARCHAR(100) NOT NULL,
    balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL,
    transaction_type VARCHAR(20) NOT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);

CREATE USER 'banking_user'@'localhost' IDENTIFIED BY 'banking123';
GRANT ALL PRIVILEGES ON banking_system.* TO 'banking_user'@'localhost';
FLUSH PRIVILEGES;
EXIT;
```

#### For Windows:

1. Open Command Prompt and login to MySQL:
```cmd
mysql -u root -p
```
Enter your root password when prompted.

2. Run the same SQL commands as above (from CREATE DATABASE to EXIT).

---

### Step 4: Download MySQL JDBC Driver

1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Select "Platform Independent" version
3. Download the ZIP file (e.g., `mysql-connector-j-8.4.0.zip`)
4. Extract the ZIP file
5. Find the JAR file inside (e.g., `mysql-connector-j-8.4.0.jar`)
6. **Copy the JAR file to your project folder** (the same folder where your `.java` files like `MainApp.java`, `Account.java`, etc. are located)

**How to find your project folder:**
- It's the folder containing: `MainApp.java`, `Account.java`, `DatabaseUtility.java`, `TransactionService.java`, `TransactionLogger.java`
- On Windows: Right-click on any `.java` file → Properties → Location
- On Linux/Mac: Use `pwd` command when you're in the project folder

**Note:** The JAR file name might be slightly different (like `mysql-connector-java-8.0.33.jar`). Use the exact filename you downloaded.

---

### Step 5: Configure Database Connection

1. Open `DatabaseUtility.java` in a text editor
2. Find these lines (around line 10-12):
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/banking_system";
private static final String DB_USER = "banking_user";
private static final String DB_PASSWORD = "banking123";
```

3. If you used different credentials when creating the MySQL user, update `DB_USER` and `DB_PASSWORD` accordingly.

4. If your MySQL is running on a different port (not 3306), update the port number in `DB_URL`.

---

### Step 6: Compile the Application

1. **Open Terminal (Linux/Mac) or Command Prompt (Windows)**

2. **Navigate to your project folder** (where all `.java` files are located):
   
   #### For Linux/Mac:
   ```bash
   cd /path/to/your/project/folder
   ```
   **Example:** If your project is in `~/Projects/online-banking-transaction-system`, use:
   ```bash
   cd ~/Projects/online-banking-transaction-system
   ```
   
   #### For Windows:
   ```cmd
   cd C:\path\to\your\project\folder
   ```
   **Example:** If your project is in `C:\Projects\online-banking-transaction-system`, use:
   ```cmd
   cd C:\Projects\online-banking-transaction-system
   ```
   
   **Tip:** You can also navigate by:
   - **Windows:** Open File Explorer → Go to project folder → Right-click → "Open in Terminal" or "Open PowerShell window here"
   - **Linux/Mac:** Right-click project folder → "Open in Terminal" or drag folder to terminal

2. **Compile all Java files:**
   
   #### For Linux/Mac:
   ```bash
   javac -cp ".:mysql-connector-j-8.4.0.jar" *.java
   ```
   
   #### For Windows:
   ```cmd
   javac -cp ".;mysql-connector-j-8.4.0.jar" *.java
   ```
   
   **Important Notes:**
   - **Linux/Mac:** Use colon (`:`) in classpath
   - **Windows:** Use semicolon (`;`) in classpath
   - Replace `mysql-connector-j-8.4.0.jar` with your actual JAR filename (the one you downloaded)

3. **Verify compilation:**
   If compilation is successful, you should see `.class` files created in the folder (e.g., `MainApp.class`, `Account.class`, etc.).

---

### Step 7: Run the Application

Make sure you're in the project folder (same folder where `.java` and `.class` files are located).

#### For Linux/Mac:
```bash
java -cp ".:mysql-connector-j-8.4.0.jar" MainApp
```

#### For Windows:
```cmd
java -cp ".;mysql-connector-j-8.4.0.jar" MainApp
```

**Important Notes:**
- **Linux/Mac:** Use colon (`:`) in classpath
- **Windows:** Use semicolon (`;`) in classpath
- Replace `mysql-connector-j-8.4.0.jar` with your actual JAR filename
- Make sure you're in the project folder before running

You should see the menu:
```
========================================
  ONLINE BANKING TRANSACTION SYSTEM
========================================

1. Create account
2. Deposit amount
3. Withdraw amount
4. Check balance
5. Exit

Enter your choice:
```

---

## How to Use the Application

1. **Create Account** (Option 1):
   - Enter account number (e.g., `ACC001`)
   - Enter account holder name (e.g., `John Doe`)
   - Enter initial balance (e.g., `1000`)
   - Account will be created and stored in database

2. **Deposit Amount** (Option 2):
   - Enter account number
   - Enter amount to deposit (must be greater than 0)
   - Balance will be updated immediately

3. **Withdraw Amount** (Option 3):
   - Enter account number
   - Enter amount to withdraw (must not exceed current balance)
   - Balance will be updated immediately

4. **Check Balance** (Option 4):
   - Enter account number
   - Current balance will be displayed

5. **Exit** (Option 5):
   - Exits the application

---

## Verify Database Setup

To check if your database is set up correctly, run:

#### For Linux/Mac:
```bash
sudo mysql -u root -e "SHOW DATABASES LIKE 'banking_system';"
sudo mysql -u root banking_system -e "SHOW TABLES;"
```

#### For Windows:
```cmd
mysql -u root -p -e "SHOW DATABASES LIKE 'banking_system';"
mysql -u root -p banking_system -e "SHOW TABLES;"
```

You should see:
- Database: `banking_system`
- Tables: `accounts` and `transactions`

---

## Transaction Log File

After running transactions, a file named `transaction_log.txt` will be created in your project folder (same folder where you run the application). This file contains all transaction history with timestamps.

To view the log:

#### For Linux/Mac:
```bash
cat transaction_log.txt
```

#### For Windows:
```cmd
type transaction_log.txt
```

**Note:** Make sure you're in the project folder when viewing the log file.

---

## Troubleshooting

### Error: "JDBC Driver not found"
- Make sure the JAR file is in the project folder
- Check the JAR filename matches in your compile/run commands
- Verify the classpath includes the JAR file

### Error: "Access denied for user"
- Verify the username and password in `DatabaseUtility.java`
- Make sure you created the `banking_user` in MySQL
- Check if the user has proper privileges

### Error: "Unknown database"
- Make sure you created the `banking_system` database
- Verify the database name in `DB_URL` matches exactly

### Error: "Table doesn't exist"
- Run the CREATE TABLE commands again
- Make sure you're using the correct database (`USE banking_system;`)

### Error: "Connection refused"
- Make sure MySQL service is running:
  - Linux: `sudo systemctl status mysql`
  - Windows: Check Services (services.msc) for MySQL
  - Mac: `brew services list`

---

## Functional Requirements

✅ User can create a new bank account  
✅ Deposit amount must be greater than zero  
✅ Withdrawal amount must not exceed balance  
✅ Balance is updated immediately after each transaction  
✅ All account data is stored in database using JDBC  
✅ Transaction details are stored in a file (`transaction_log.txt`)  
✅ Program handles multiple transactions safely using synchronization  
✅ Loop continues until user exits the program  

---

## Project Flow

1. User creates a new bank account
2. Account details are stored in database using JDBC
3. User selects banking operations from menu
4. Deposit and withdrawal operations are handled using methods
5. Multithreading ensures safe transactions when multiple operations occur
6. Each transaction is logged into a file
7. User can check balance at any time

---

## Files Generated

- `transaction_log.txt` - Contains all transaction history with timestamps
- `*.class` files - Compiled Java bytecode files

---

## Notes

- The application uses synchronized methods to ensure thread-safe transactions
- Account data is stored both in database (permanent) and arrays (temporary)
- All transactions are logged to both database and file
- The application follows DRY (Don't Repeat Yourself) principles with minimal, efficient code

---

## Conclusion

This project demonstrates advanced usage of core Java concepts combined with JDBC, multithreading, and file handling. It provides real-time exposure to enterprise-level Java programming using JDK 21.
