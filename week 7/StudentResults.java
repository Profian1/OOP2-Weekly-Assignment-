import java.io.*;

public class StudentResults {
    public static void main(String[] args) {
        // Read student records from binary file
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("results.dat"))) {
            System.out.println("===== Student Results =====");
            while (true) {
                try {
                    String name   = (String) ois.readObject();
                    String regNo  = (String) ois.readObject();
                    int marks     = ois.readInt();
                    System.out.println("Name: " + name + " | Marks: " + marks);
                } catch (EOFException e) {
                    break; // end of file
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}