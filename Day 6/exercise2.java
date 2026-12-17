import java.util.Scanner;


public class exercise2 {
  public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int rollNo;

        // Validate roll number
        do {
            System.out.print("Enter Roll Number (positive): ");
           rollNo = sc.nextInt();
            if (rollNo <= 0) {
                System.out.println("Invalid! Roll number must be positive.");
            }

        } while (rollNo <= 0);

        float marks;

        // Validate marks
        do {
            System.out.print("Enter Marks (0-100): ");
            marks = sc.nextFloat();
             if (marks < 0 || marks > 100) {
                System.out.println("Invalid! Marks must be between 0 and 100.");
            }

        } while (marks < 0 || marks > 100);

        // Display student details
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);

        sc.close();
    }
}