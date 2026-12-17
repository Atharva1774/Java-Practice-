import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {
    InvalidPaymentException(String message) {
        super(message);
    }
}

public class FeePaymentSystem { 

    static Scanner sc = new Scanner(System.in);

    // Input Validation Method
    static double validatePayment(double fee, double totalPaid)
            throws InvalidPaymentException {

        System.out.print("Enter amount to pay: ");

        if (!sc.hasNextDouble()) {
            sc.next(); // Clear invalid input
            throw new InvalidPaymentException(
                "Invalid input! Enter numeric value only.");
        }

        double amount = sc.nextDouble();

        if (amount < 0) {
            throw new InvalidPaymentException(
                "Negative payment is not allowed.");
        }

        if (amount == 0) {
            throw new InvalidPaymentException(
                "Payment cannot be zero.");
        }

        if (amount > fee - totalPaid) {
            throw new InvalidPaymentException(
                "Payment exceeds outstanding fee.");
        }

        return amount;
    }

    // Payment Calculation Method
    static double calculatePayment(double totalPaid, double amount) {
        return totalPaid + amount;
    }

    // Receipt Display Method
    static void displayReceipt(String id, String name,
            double fee, double totalPaid) {

        double balance = fee - totalPaid;

        String status;

        if (balance == 0) {
            status = "Paid";
        } else if (totalPaid > 0) {
            status = "Partially Paid";
        } else {
            status = "Pending";
        }

        System.out.println("\n----- PAYMENT RECEIPT -----");
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Course Fee: " + fee);
        System.out.println("Total Paid: " + totalPaid);
        System.out.println("Remaining Balance: " + balance);
        System.out.println("Payment Status: " + status);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double fee;

        // Validate Course Fee
        while (true) {
            try {
                System.out.print("Enter Course Fee: ");

                if (!sc.hasNextDouble()) {
                    sc.next();
                    throw new InvalidPaymentException(
                        "Course fee must be numeric.");
                }

                fee = sc.nextDouble();

                if (fee <= 0) {
                    throw new InvalidPaymentException(
                        "Course fee must be greater than zero.");
                }

                break;

            } catch (InvalidPaymentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        double totalPaid = 0;

        // Multiple Installments
        while (totalPaid < fee) {

            try {
                double amount = validatePayment(fee, totalPaid);

                totalPaid = calculatePayment(totalPaid, amount);

                System.out.println("Payment successful!");

                displayReceipt(id, name, fee, totalPaid);

            } catch (InvalidPaymentException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }

        System.out.println("\nCourse fee fully paid!");
        sc.close();
    }
}