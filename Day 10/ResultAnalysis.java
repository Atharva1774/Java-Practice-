import java.util.Scanner;

class ResultAnalysis {

    // Method to calculate total marks
    static int calculateTotal(int marks[]) {
        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
        }

        return total;
    }

    // Method to calculate average
    static double calculateAverage(int marks[]) {
        return (double) calculateTotal(marks) / marks.length;
    }

    // Method to check pass or fail
    static boolean checkPass(int marks[]) {

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }

        return true;
    }

    // Method to calculate grade
    static String calculateGrade(double average, boolean passed) {

        if (!passed) {
            return "F";
        }
        else if (average >= 85) {
            return "A";
        }
        else if (average >= 70) {
            return "B";
        }
        else if (average >= 55) {
            return "C";
        }
        else {
            return "D";
        }
    }

    // Method to find highest mark index
    static int highestIndex(int marks[]) {

        int max = 0;

        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[max]) {
                max = i;
            }
        }

        return max;
    }

    // Method to find lowest mark index
    static int lowestIndex(int marks[]) {

        int min = 0;

        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < marks[min]) {
                min = i;
            }
        }

        return min;
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String subjects[] = {
            "Java",
            "Database",
            "Web Technology",
            "Computer Networks",
            "Software Testing"
        };

        double classTotal = 0;

        // Process 10 students
        for (int s = 1; s <= 10; s++) {

            System.out.println("\n===== STUDENT " + s + " =====");

            // Student name
            String name;

            while (true) {
                System.out.print("Enter student name: ");
                name = sc.nextLine().trim();

                if (!name.isEmpty()) {
                    break;
                }

                System.out.println("Name cannot be blank!");
            }

            int marks[] = new int[5];

            // Accept marks for five subjects
            for (int i = 0; i < 5; i++) {

                while (true) {

                    System.out.print("Enter marks for "
                            + subjects[i] + ": ");

                    try {
                        int m = Integer.parseInt(sc.nextLine());

                        if (m >= 0 && m <= 100) {
                            marks[i] = m;
                            break;
                        }
                        else {
                            System.out.println(
                                "Marks must be between 0 and 100!");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number!");
                    }
                }
            }

            // Calculate results
            int total = calculateTotal(marks);

            double average = calculateAverage(marks);

            boolean passed = checkPass(marks);

            String grade = calculateGrade(average, passed);

            // Find highest and lowest marks
            int max = highestIndex(marks);
            int min = lowestIndex(marks);

            // Add marks to class total
            classTotal += total;

            // Display result
            System.out.println("\n========== RESULT ==========");

            System.out.println("Student Name : " + name);

            System.out.println("\nSubject-wise Marks:");

            for (int i = 0; i < 5; i++) {
                System.out.println(subjects[i] + " : " + marks[i]);
            }

            System.out.println("----------------------------");

            System.out.println("Total Marks  : " + total);
            System.out.printf("Average      : %.2f%n", average);

            System.out.println("Status       : "
                    + (passed ? "PASS" : "FAIL"));

            System.out.println("Grade        : " + grade);

            System.out.println("Highest Mark : "
                    + subjects[max] + " (" + marks[max] + ")");

            System.out.println("Lowest Mark  : "
                    + subjects[min] + " (" + marks[min] + ")");

            System.out.println("============================");
        }

        // Calculate class average
        double classAverage = classTotal / (10 * 5);

        System.out.println("\n===== CLASS RESULT =====");

        System.out.printf("Total Class Marks : %.2f%n", classTotal);

        System.out.printf("Class Average     : %.2f%n",
                classAverage);

        System.out.println("========================");

        sc.close();
    }
}
