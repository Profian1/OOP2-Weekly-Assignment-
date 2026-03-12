// Main.java
public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("001", "Alice Mwangi", 10000);
        BankAccount acc2 = new BankAccount("002", "Brian Otieno", 5000);

        acc1.deposit(2000); acc1.deposit(3000); acc1.withdraw(1500);
        acc2.deposit(1000); acc2.deposit(500);  acc2.withdraw(2000);

        System.out.println("\n===== Account 1 =====");
        acc1.displayAccountInfo();
        System.out.println("\n===== Account 2 =====");
        acc2.displayAccountInfo();
    }
}