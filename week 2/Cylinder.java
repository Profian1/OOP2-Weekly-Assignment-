import java.util.Scanner;

public class Cylinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double PI = Math.PI;

        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();

        System.out.print("Enter height: ");
        double height = scanner.nextDouble();

        // Formulae
        double volume     = PI * radius * radius * height;
        double surfaceArea = 2 * PI * radius * radius + 2 * PI * radius * height;

        System.out.println("\n===== Cylinder Results =====");
        System.out.printf("Volume       : %.2f%n", volume);
        System.out.printf("Surface Area : %.2f%n", surfaceArea);
        System.out.println("============================");

        scanner.close();
    }
}