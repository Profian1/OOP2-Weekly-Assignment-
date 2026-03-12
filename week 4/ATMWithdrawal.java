import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 5000.00; // starting balance

        System.out.println("Current Balance: KES " + balance);

        while (balance > 0) {
            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();

            if (amount > balance) {
                System.out.println("Insufficient funds. Available balance: KES " + balance);
            } else {
                balance -= amount;
                System.out.printf("Withdrawal successful. Balance: KES %.2f%n", balance);
            }
        }

        System.out.println("Your balance is zero. No more withdrawals possible.");
        scanner.close();
    }
}