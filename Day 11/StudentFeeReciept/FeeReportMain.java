package com.academy;

import com.academy.dao.FeeReportDAO;
import com.academy.dao.FeeReportDAO.FeeSummary;
import com.academy.dao.FeeReportDAO.ModeTotal;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class FeeReportMain {

    private static final Scanner sc = new Scanner(System.in);
    private static final FeeReportDAO dao = new FeeReportDAO();

    // Same widths for header and rows so the columns line up
    private static final String HEADER_FMT = "%-4s %-18s %-16s %11s %11s %11s  %-14s%n";
    private static final String ROW_FMT    = "%-4d %-18s %-16s %,11.2f %,11.2f %,11.2f  %-14s%n";
    private static final String LINE = "-".repeat(92);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt();
            try {
                switch (choice) {
                    case 1: showStudentReport(); break;
                    case 2: showModeReport(); break;
                    case 3: searchStudent(); break;
                    case 4: System.out.println("Exiting. Goodbye!"); break;
                    default: System.out.println("Invalid choice. Enter a number from 1 to 4.");
                }
            } catch (SQLException e) {
                handleSqlError(e);
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n===== Fee Collection Report =====");
        System.out.println("1. Student-wise fee report");
        System.out.println("2. Collection by payment mode");
        System.out.println("3. Search report by student ID");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    // ---------- Report 1 ----------
    private static void showStudentReport() throws SQLException {
        List<FeeSummary> list = dao.getStudentFeeSummary();
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\nSTUDENT-WISE FEE REPORT");
        printSummaryHeader();
        BigDecimal totalFee = BigDecimal.ZERO;
        BigDecimal totalPaid = BigDecimal.ZERO;
        BigDecimal totalBalance = BigDecimal.ZERO;
        for (FeeSummary f : list) {
            printSummaryRow(f);
            totalFee = totalFee.add(f.courseFee);
            totalPaid = totalPaid.add(f.totalPaid);
            totalBalance = totalBalance.add(f.balance);
        }
        System.out.println(LINE);
        System.out.printf(Locale.US, "%-4s %-18s %-16s %,11.2f %,11.2f %,11.2f%n",
                "", "TOTAL", "", totalFee, totalPaid, totalBalance);
    }

    // ---------- Report 2 ----------
    private static void showModeReport() throws SQLException {
        List<ModeTotal> list = dao.getCollectionByPaymentMode();
        if (list.isEmpty()) {
            System.out.println("No payments recorded yet.");
            return;
        }
        System.out.println("\nCOLLECTION BY PAYMENT MODE");
        System.out.printf("%-14s %10s %16s%n", "Payment Mode", "Payments", "Total Collected");
        System.out.println("-".repeat(42));
        BigDecimal grand = BigDecimal.ZERO;
        int count = 0;
        for (ModeTotal m : list) {
            System.out.printf(Locale.US, "%-14s %10d %,16.2f%n",
                    m.paymentMode, m.paymentCount, m.totalCollected);
            grand = grand.add(m.totalCollected);
            count += m.paymentCount;
        }
        System.out.println("-".repeat(42));
        System.out.printf(Locale.US, "%-14s %10d %,16.2f%n", "GRAND TOTAL", count, grand);
    }

    // ---------- Search ----------
    private static void searchStudent() throws SQLException {
        System.out.print("Enter student ID: ");
        int id = readInt();
        if (id <= 0) {
            System.out.println("Invalid ID. Please enter a positive whole number.");
            return;
        }
        FeeSummary f = dao.findStudentFeeSummary(id);
        if (f == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        System.out.println();
        printSummaryHeader();
        printSummaryRow(f);
        if (f.totalPaid.signum() == 0) {
            System.out.println("Note: this student has made no payments yet.");
        }
    }

    // ---------- Print helpers ----------
    private static void printSummaryHeader() {
        System.out.printf(HEADER_FMT, "ID", "Name", "Course", "Fee", "Paid", "Balance", "Status");
        System.out.println(LINE);
    }

    private static void printSummaryRow(FeeSummary f) {
        System.out.printf(Locale.US, ROW_FMT, f.studentId, f.fullName, f.courseName,
                f.courseFee, f.totalPaid, f.balance, f.getStatus());
    }

    // ---------- Input / errors ----------
    private static int readInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void handleSqlError(SQLException e) {
        if (e.getErrorCode() == 1146) {
            System.out.println("Table not found. Run fee_setup.sql in academy_db first.");
        } else if (e.getErrorCode() == 1054) {
            System.out.println("Column not found (course_fee missing?). Run fee_setup.sql first.");
        } else {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
