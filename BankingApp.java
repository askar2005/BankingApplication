import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankingApp {

    // A Map to store all accounts.
    // The Key (String) is the accountNumber, and the Value (Account) is the account object itself.
    private static Map<String, Account> accounts = new HashMap<>();
    
    // A simple counter to generate unique account numbers
    private static long nextAccountNumber = 100001;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // The main menu loop
        while (running) {
            System.out.println("\n--- Welcome to Java Bank ---");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Please enter your choice (1-5): ");

            int choice = -1;
            
            // Handle non-numeric input
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue; // Restart the loop
            }

            // Handle user's choice
            switch (choice) {
                case 1:
                    createAccount(scanner);
                    break;
                case 2:
                    depositMoney(scanner);
                    break;
                case 3:
                    withdrawMoney(scanner);
                    break;
                case 4:
                    checkBalance(scanner);
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using Java Bank. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1-5.");
            }
        }
        scanner.close(); // Close the scanner when the program exits
    }

    /**
     * Helper method to create a new account.
     */
    private static void createAccount(Scanner scanner) {
        System.out.print("Enter your full name: ");
        String name = scanner.nextLine();
        
        double initialDeposit = 0;
        boolean validAmount = false;
        while (!validAmount) {
            System.out.print("Enter your initial deposit amount: $");
            try {
                initialDeposit = Double.parseDouble(scanner.nextLine());
                if (initialDeposit < 0) {
                    System.out.println("Initial deposit cannot be negative.");
                } else {
                    validAmount = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }

        // Generate a new unique account number
        String accountNumber = String.valueOf(nextAccountNumber++);
        
        // Create the new Account object and store it in the Map
        Account newAccount = new Account(accountNumber, name, initialDeposit);
        accounts.put(accountNumber, newAccount);

        System.out.println("\n--- Account Created Successfully! ---");
        System.out.println("Account Holder: " + name);
        System.out.println("Your new Account Number is: " + accountNumber);
        System.out.println("Initial Balance: $" + initialDeposit);
    }

    /**
     * Helper method to find an account by its number.
     * This is used by deposit, withdraw, and checkBalance.
     */
    private static Account getAccount(Scanner scanner) {
        System.out.print("Enter your Account Number: ");
        String accNum = scanner.nextLine();
        Account account = accounts.get(accNum); // This is why a Map is great!
        
        if (account == null) {
            System.out.println("Error: Account not found.");
        }
        return account;
    }

    /**
     * Helper method to deposit money into an account.
     */
    private static void depositMoney(Scanner scanner) {
        Account account = getAccount(scanner);
        if (account != null) {
            System.out.print("Enter amount to deposit: $");
            try {
                double amount = Double.parseDouble(scanner.nextLine());
                account.deposit(amount);
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }
    }

    /**
     * Helper method to withdraw money from an account.
     */
    private static void withdrawMoney(Scanner scanner) {
        Account account = getAccount(scanner);
        if (account != null) {
            System.out.print("Enter amount to withdraw: $");
            try {
                double amount = Double.parseDouble(scanner.nextLine());
                account.withdraw(amount);
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }
    }

    /**
     * Helper method to check an account's balance.
     */
    private static void checkBalance(Scanner scanner) {
        Account account = getAccount(scanner);
        if (account != null) {
            System.out.println("--- Account Details ---");
            System.out.println("Account Holder: " + account.getAccountHolderName());
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Current Balance: $" + account.getBalance());
        }
    }
}