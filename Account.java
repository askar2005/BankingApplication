public class Account {

    // 1. --- Attributes (The data) ---
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // 2. --- Constructor (To create a new account object) ---
    public Account(String accountNumber, String accountHolderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
    }

    // 3. --- Getters (To read private data) ---
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // 4. --- Methods (The actions) ---

    /**
     * Adds a positive amount to the balance.
     * @param amount The (double) amount to deposit.
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: $" + amount);
            System.out.println("New balance: $" + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    /**
     * Subtracts a positive amount from the balance, if funds are sufficient.
     * @param amount The (double) amount to withdraw.
     */
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew: $" + amount);
            System.out.println("Remaining balance: $" + balance);
        } else if (amount > balance) {
            System.out.println("Error: Insufficient funds. Your balance is only $" + balance);
        } else {
            System.out.println("Withdrawal amount must be positive.");
        }
    }
}