import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Collect user inputs
        System.out.print("Enter your height (in meters): ");
        float height = scanner.nextFloat();

        System.out.print("Enter your bank balance (KES): ");
        double bankBalance = scanner.nextDouble();

        System.out.print("Enter your phone number: ");
        String phoneNumber = scanner.next();

        // Display the entered details
        System.out.println("\n===== Your Details =====");
        System.out.println("Height       : " + height + " m");
        System.out.printf ("Bank Balance : KES %.2f%n", bankBalance);
        System.out.println("Phone Number : " + phoneNumber);
        System.out.println("========================");

        scanner.close();
    }
}


