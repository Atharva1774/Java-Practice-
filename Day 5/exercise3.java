import java.util.Scanner;
public class exercise3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Valid String");
        String input = scanner.nextLine();

        try {
            int number = Integer.parseInt(input);
            System.out.println("The String is Converted to a integer" + number);

        } catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
        scanner.close();

    }
}
