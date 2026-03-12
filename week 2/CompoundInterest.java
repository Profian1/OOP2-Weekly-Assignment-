import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount (KES): ");
        double principal = scanner.nextDouble();

        System.out.print("Enter time (years): ");
        double time = scanner.nextDouble();

        System.out.print("Enter rate (%): ");
        double rate = scanner.nextDouble();

        // Formula: A = P(1 + r/100)^t
        double amount = principal * Math.pow((1 + rate / 100), time);
        double compoundInterest = amount - principal;

        System.out.printf("Compound Interest: KES %.2f%n", compoundInterest);
        System.out.printf("Total Amount     : KES %.2f%n", amount);

        scanner.close();
    }
}