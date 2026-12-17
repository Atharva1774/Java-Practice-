import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an index (0–" + (numbers.length - 1) + "): ");
        int index = scanner.nextInt();

        if (index >= 0 && index < numbers.length) {
            System.out.println("Value: " + numbers[index]);
        } else {
            System.out.println("Invalid index. Please enter an index within the array.");
        }

        scanner.close();
    }
}