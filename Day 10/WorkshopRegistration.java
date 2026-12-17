import java.util.Scanner;

class WorkshopRegistration {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== WORKSHOP REGISTRATION =====");

            // Participant name
            System.out.print("Enter participant name (or Exit): ");
            String name = sc.nextLine().trim();

            if (name.equalsIgnoreCase("Exit")) {
                System.out.println("Thank you! Program ended.");
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be blank.");
                continue;
            }

            // Seat count
            System.out.print("Enter number of seats: ");
            int seats;

            try {
                seats = Integer.parseInt(sc.nextLine());

                if (seats < 1 || seats > 20) {
                    System.out.println("Error: Seats must be between 1 and 20.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Enter a valid seat number.");
                continue;
            }

            // Ticket category
            System.out.println("\n1. Student - Rs.1200 per seat");
            System.out.println("2. Professional - Rs.2000 per seat");
            System.out.print("Enter ticket category (1 or 2): ");

            int category;

            try {
                category = Integer.parseInt(sc.nextLine());

                if (category != 1 && category != 2) {
                    System.out.println("Error: Invalid category.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Enter 1 or 2.");
                continue;
            }

            // Early bird status
            System.out.print("Early bird registration? (Y/N): ");
            String early = sc.nextLine().trim();

            if (!early.equalsIgnoreCase("Y") &&
                !early.equalsIgnoreCase("N")) {
                System.out.println("Error: Enter Y or N.");
                continue;
            }

            // Ticket price
            String categoryName;
            double price;

            if (category == 1) {
                categoryName = "Student";
                price = 1200;
            } else {
                categoryName = "Professional";
                price = 2000;
            }

            // Calculate subtotal
            double subtotal = price * seats;

            // Early bird discount
            double earlyDiscount = 0;

            if (early.equalsIgnoreCase("Y")) {
                earlyDiscount = subtotal * 0.10;
            }     

            // Amount after early bird discount
            double amountAfterEarly = subtotal - earlyDiscount;

            // Group discount (5 or more seats)
            double groupDiscount = 0;

            if (seats >= 5) {
                groupDiscount = amountAfterEarly * 0.05;
            }

            // Taxable amount
            double taxableAmount = amountAfterEarly - groupDiscount;

            // GST 18%
            double gst = taxableAmount * 0.18;

            // Final payable amount
            double finalAmount = taxableAmount + gst;

            // Print invoice
            System.out.println("\n========== WORKSHOP INVOICE ==========");
            System.out.println("Participant Name : " + name);
            System.out.println("Ticket Category  : " + categoryName);
            System.out.println("Number of Seats  : " + seats);
            System.out.println("--------------------------------------");

            System.out.printf("Subtotal         : Rs. %.2f%n", subtotal);
            System.out.printf("Early Discount   : Rs. %.2f%n", earlyDiscount);
            System.out.printf("Group Discount   : Rs. %.2f%n", groupDiscount);

            System.out.println("--------------------------------------");

            System.out.printf("Taxable Amount   : Rs. %.2f%n", taxableAmount);
            System.out.printf("GST (18%%)        : Rs. %.2f%n", gst);

            System.out.println("--------------------------------------");

            System.out.printf("Final Amount     : Rs. %.2f%n", finalAmount);

            System.out.println("======================================");
        }

        sc.close();
    }
}