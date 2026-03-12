// BankAccount.java
public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance       = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.printf("Deposited KES %.2f to %s%n", amount, accountHolder);
    }

    public void withdraw(double amount) {
        if (amount > balance)
            System.out.println("Insufficient balance.");
        else {
            balance -= amount;
            System.out.printf("Withdrew KES %.2f from %s%n", amount, accountHolder);
        }
    }

    public double checkBalance() { return balance; }

    public void displayAccountInfo() {
        System.out.println("Account No : " + accountNumber);
        System.out.println("Holder     : " + accountHolder);
        System.out.printf ("Balance    : KES %.2f%n", balance);
    }

    // Getters & Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public void setAccountHolder(String accountHolder) { this.accountHolder = accountHolder; }
    public void setBalance(double balance) { this.balance = balance; }
}