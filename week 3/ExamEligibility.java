import java.util.Scanner;

public class ExamEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter attendance percentage: ");
        double attendance = scanner.nextDouble();

        System.out.print("Enter average marks: ");
        double avgMarks = scanner.nextDouble();

        if (attendance >= 75 && avgMarks >= 40) {
            System.out.println("Eligible for final exams.");
        } else {
            System.out.println("Not eligible.");
        }

        scanner.close();
    }
}