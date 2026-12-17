import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the dividend: ");
        int dividend = scanner.nextInt();

        System.out.print("Enter the divisor: ");
        int divisor = scanner.nextInt();

        if (divisor == 0) {
            System.out.println("Cannot divide by zero. Please enter a nonzero divisor.");
        } else {
            System.out.println("Quotient: " + (dividend / divisor));
        }

        scanner.close();
    }
}

