package com.techforge.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection connection = DBConnection.getConnection()) {
            System.out.println("Connected to database: " + connection.getCatalog());

            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt("Choose an option: ");

                switch (choice) {
                    case 1 -> displayAll(connection);
                    case 2 -> addRecord(connection);
                    case 3 -> searchByVehicleId(connection);
                    case 4 -> updateChallan(connection);
                    case 5 -> deleteRecord(connection);
                    case 0 -> {
                        running = false;
                        System.out.println("Goodbye!");
                    }
                    default -> System.out.println("Invalid choice. Choose 0–5.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database connection or query failed: " + e.getMessage());
            System.out.println("Check DBConnection.java and db.properties.");
        } finally {
            SC.close();
        }
    }

    private static void printMenu() {
        System.out.println("\n===== VEHICLE CHALLAN MENU =====");
        System.out.println("1. Display all records");
        System.out.println("2. Add a record");
        System.out.println("3. Search by vehicle ID");
        System.out.println("4. Update challan details");
        System.out.println("5. Delete a record");
        System.out.println("0. Exit");
    }

    private static void displayAll(Connection connection) throws SQLException {
        String sql = """
                SELECT vehicle_id, brand, challan_number, total_no_of_challans,
                       challan_category, challan_category_amount, total_amount,
                       vehicle_owner_name, vehicle_owner_mobile_number
                FROM car_challan_detail
                ORDER BY vehicle_id
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {

            boolean found = false;
            while (results.next()) {
                found = true;
                printRecord(results);
            }

            if (!found) {
                System.out.println("No records found.");
            }
        }
    }

    private static void addRecord(Connection connection) throws SQLException {
        String sql = """
                INSERT INTO car_challan_detail
                    (vehicle_id, brand, challan_number, total_no_of_challans,
                     challan_category, challan_category_amount, total_amount,
                     vehicle_owner_name, vehicle_owner_mobile_number)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        int vehicleId = readInt("Vehicle ID: ");
        String brand = readText("Brand: ");
        String challanNumber = readText("Challan number: ");
        int challanCount = readInt("Total number of challans: ");
        String category = readText("Challan category: ");
        BigDecimal categoryAmount = readAmount("Challan category amount: ");
        BigDecimal totalAmount = readAmount("Total amount: ");
        String ownerName = readText("Vehicle owner name: ");
        String ownerNumber = readText("Vehicle owner mobile number: ");

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicleId);
            statement.setString(2, brand);
            statement.setString(3, challanNumber);
            statement.setInt(4, challanCount);
            statement.setString(5, category);
            statement.setBigDecimal(6, categoryAmount);
            statement.setBigDecimal(7, totalAmount);
            statement.setString(8, ownerName);
            statement.setString(9, ownerNumber);

            int rows = statement.executeUpdate();
            System.out.println(rows + " record added.");
        }
    }

    private static void searchByVehicleId(Connection connection) throws SQLException {
        String sql = """
                SELECT vehicle_id, brand, challan_number, total_no_of_challans,
                       challan_category, challan_category_amount, total_amount,
                       vehicle_owner_name, vehicle_owner_mobile_number
                FROM car_challan_detail
                WHERE vehicle_id = ?
                """;

        int vehicleId = readInt("Vehicle ID to search: ");

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicleId);

            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    printRecord(results);
                } else {
                    System.out.println("No record found for vehicle ID " + vehicleId + ".");
                }
            }
        }
    }

    private static void updateChallan(Connection connection) throws SQLException {
        String sql = """
                UPDATE car_challan_detail
                SET total_no_of_challans = ?,
                    challan_category = ?,
                    challan_category_amount = ?,
                    total_amount = ?
                WHERE vehicle_id = ?
                """;

        int vehicleId = readInt("Vehicle ID to update: ");
        int challanCount = readInt("New total number of challans: ");
        String category = readText("New challan category: ");
        BigDecimal categoryAmount = readAmount("New category amount: ");
        BigDecimal totalAmount = readAmount("New total amount: ");

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, challanCount);
            statement.setString(2, category);
            statement.setBigDecimal(3, categoryAmount);
            statement.setBigDecimal(4, totalAmount);
            statement.setInt(5, vehicleId);

            int rows = statement.executeUpdate();
            System.out.println(rows == 0 ? "No matching vehicle ID found." : "Record updated.");
        }
    }

    private static void deleteRecord(Connection connection) throws SQLException {
        String sql = "DELETE FROM car_challan_detail WHERE vehicle_id = ?";
        int vehicleId = readInt("Vehicle ID to delete: ");

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, vehicleId);

            int rows = statement.executeUpdate();
            System.out.println(rows == 0 ? "No matching vehicle ID found." : "Record deleted.");
        }
    }

    private static void printRecord(ResultSet results) throws SQLException {
        System.out.printf(
                "ID: %d | Brand: %s | Challan: %s | Count: %d | Category: %s"
                        + " | Category amount: %s | Total: %s | Owner: %s | Mobile: %s%n",
                results.getInt("vehicle_id"),
                results.getString("brand"),
                results.getString("challan_number"),
                results.getInt("total_no_of_challans"),
                results.getString("challan_category"),
                results.getBigDecimal("challan_category_amount"),
                results.getBigDecimal("total_amount"),
                results.getString("vehicle_owner_name"),
                results.getString("vehicle_owner_mobile_number")
        );
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private static BigDecimal readAmount(String prompt) {
        while (true) {
            try {
                BigDecimal amount = new BigDecimal(readText(prompt));
                if (amount.signum() >= 0) {
                    return amount;
                }
            } catch (NumberFormatException e) {
                // Show the validation message below.
            }
            System.out.println("Enter a valid amount that is zero or greater.");
        }
    }
}