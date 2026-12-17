import java.util.Scanner;

class MenuDrivenStudentDesk {

    static String names[] = new String[20];
    static String courses[] = new String[20];

    static int count = 0;

    // Method to display menu
    static void displayMenu() {

        System.out.println("\n===== MINI ACADEMY STUDENT DESK =====");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search by Name");
        System.out.println("4. Count Students");
        System.out.println("5. Exit");
        System.out.println("6. Update Course");
        System.out.println("7. Delete Student");

        System.out.print("Enter your choice: ");
    }

    // Method to add student
    static void addStudent(Scanner sc) {

        if (count >= 20) {
            System.out.println("Student list is full!");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be blank!");
            return;
        }

        // Check duplicate name
        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(name)) {
                System.out.println("Duplicate name not allowed!");
                return;
            }
        }

        System.out.print("Enter course name: ");
        String course = sc.nextLine().trim();

        if (course.isEmpty()) {
            System.out.println("Course name cannot be blank!");
            return;
        }

        names[count] = name;
        courses[count] = course;

        count++;

        System.out.println("Student added successfully!");
    }

    // Method to list students
    static void listStudents() {

        if (count == 0) {
            System.out.println("Student list is empty!");
            return;
        }

        System.out.println("\n========== STUDENT LIST ==========");

        System.out.printf("%-10s %-20s %-20s%n",
                "Serial No.", "Student Name", "Course");

        for (int i = 0; i < count; i++) {

            System.out.printf("%-10d %-20s %-20s%n",
                    (i + 1), names[i], courses[i]);
        }
    }

    // Method to search student
    static void searchStudent(Scanner sc) {

        System.out.print("Enter student name to search: ");
        String search = sc.nextLine().trim();

        if (search.isEmpty()) {
            System.out.println("Search name cannot be blank!");
            return;
        }

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(search)) {

                System.out.println("\nStudent Found!");
                System.out.println("Serial No. : " + (i + 1));
                System.out.println("Name       : " + names[i]);
                System.out.println("Course     : " + courses[i]);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Method to count students
    static void countStudents() {

        System.out.println("Total Students: " + count);
    }

    // Method to update course
    static void updateCourse(Scanner sc) {

        System.out.print("Enter student name: ");
        String search = sc.nextLine().trim();

        if (search.isEmpty()) {
            System.out.println("Name cannot be blank!");
            return;
        }

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(search)) {

                System.out.println("Current Course: " + courses[i]);

                System.out.print("Enter new course: ");
                String newCourse = sc.nextLine().trim();

                if (newCourse.isEmpty()) {
                    System.out.println("Course cannot be blank!");
                    return;
                }

                courses[i] = newCourse;

                System.out.println("Course updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Method to delete student
    static void deleteStudent(Scanner sc) {

        System.out.print("Enter student name to delete: ");
        String search = sc.nextLine().trim();

        if (search.isEmpty()) {
            System.out.println("Name cannot be blank!");
            return;
        }

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(search)) {

                // Shift array elements to the left
                for (int j = i; j < count - 1; j++) {

                    names[j] = names[j + 1];
                    courses[j] = courses[j + 1];
                }

                // Clear last position
                names[count - 1] = null;
                courses[count - 1] = null;

                count--;

                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        do {

            displayMenu();

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    listStudents();
                    break;

                case 3:
                    searchStudent(sc);
                    break;

                case 4:
                    countStudents();
                    break;

                case 5:
                    System.out.println("Thank you! Exiting program...");
                    break;

                case 6:
                    updateCourse(sc);
                    break;

                case 7:
                    deleteStudent(sc);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
