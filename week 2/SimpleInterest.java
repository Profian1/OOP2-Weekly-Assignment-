import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount (KES): ");
        double principal = scanner.nextDouble();

        System.out.print("Enter time (years): ");
        double time = scanner.nextDouble();

        System.out.print("Enter rate (%): ");
        double rate = scanner.nextDouble();

        double simpleInterest = (principal * time * rate) / 100;

        System.out.printf("Simple Interest: KES %.2f%n", simpleInterest);

        scanner.close();
    }
}