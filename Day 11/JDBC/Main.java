package com.academy;

import com.academy.dao.StudentDAO;
import com.academy.model.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("");
            try {
                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: listStudents(); break;
                    case 3: searchStudent(); break;
                    case 4: updateStudent(); break;
                    case 5: deleteStudent(); break;
                    case 6: System.out.println("Exiting. Goodbye!"); break;
                    default: System.out.println("Invalid choice. Enter a number from 1 to 6.");
                }
            } catch (SQLException e) {
                handleSqlError(e);
            }
        } while (choice != 6);
    }

    private static void showMenu() {
        System.out.println("\n===== Student Management (JDBC) =====");
        System.out.println("1. Add");
        System.out.println("2. List");
        System.out.println("3. Search");
        System.out.println("4. Update");
        System.out.println("5. Delete");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    // ---------- Operations ----------
    private static void addStudent() throws SQLException {
        int id = readInt("Enter student ID: ");
        if (id <= 0) { System.out.println("Student ID must be a positive number."); return; }
        if (dao.findById(id) != null) {
            System.out.println("A student with ID " + id + " already exists.");
            return;
        }
        Student s = readStudentDetails(id);
        if (s == null) return;
        if (dao.addStudent(s)) {
            System.out.println("Student added successfully.");
        }
    }

    private static void listStudents() throws SQLException {
        List<Student> list = dao.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.printf("%-6s %-18s %-26s %-12s %-4s %-6s%n",
                "ID", "Name", "Email", "Phone", "Age", "Course");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    private static void searchStudent() throws SQLException {
        int id = readInt("Enter student ID to search: ");
        Student s = dao.findById(id);
        if (s == null) {
            System.out.println("Student with ID " + id + " not found.");
        } else {
            System.out.println(s);
        }
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Enter student ID to update: ");
        if (dao.findById(id) == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        System.out.println("Enter the new details:");
        Student s = readStudentDetails(id);
        if (s == null) return;
        if (dao.updateStudent(s)) {
            System.out.println("Student updated successfully.");
        }
    }

    private static void deleteStudent() throws SQLException {
        int id = readInt("Enter student ID to delete: ");
        if (dao.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    // ---------- Input helpers ----------
    // Returns null (after printing a message) if any field is invalid.
    private static Student readStudentDetails(int id) {
        String name = readText("Enter full name: ");
        if (name.isEmpty()) { System.out.println("Full name cannot be blank."); return null; }

        String email = readText("Enter email: ");
        if (email.isEmpty()) { System.out.println("Email cannot be blank."); return null; }

        String phone = readText("Enter phone: ");
        if (phone.isEmpty()) { System.out.println("Phone cannot be blank."); return null; }

        int age = readInt("Enter age: ");
        if (age < 1 || age > 120) {
            System.out.println("Invalid age. Enter a number between 1 and 120.");
            return null;
        }

        int courseId = readInt("Enter course ID (1-Java, 2-Python, 3-Data Science, 4-Web Dev): ");
        if (courseId <= 0) {
            System.out.println("Invalid course ID.");
            return null;
        }
        return new Student(id, name, email, phone, age, courseId);
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    // Returns -1 if the input is not a valid number.
    private static int readInt(String prompt) {
        if (!prompt.isEmpty()) System.out.print(prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ---------- Error handling ----------
    private static void handleSqlError(SQLException e) {
        int code = e.getErrorCode();
        if (code == 1062) {
            System.out.println("Error: that email (or ID) already exists. Use a different one.");
        } else if (code == 1452) {
            System.out.println("Error: that course ID does not exist. Use a valid course ID.");
        } else {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
