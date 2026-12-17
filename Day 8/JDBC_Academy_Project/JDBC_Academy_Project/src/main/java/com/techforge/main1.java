package com.techforge;

// import java.util.Connection;
// import java.sql.connection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class main1 {

    // database configuration;
    private static final String db_url = "jdbc:mysql://127.0.0.1:3306/vechile_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String db_username = "root";
    private static final String db_password = "@Arb1587";

    // database connection method;
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(db_url, db_username, db_password);
    }

    // Main Method;
    public static void main(String[] args) {
        System.out.println("Starting JDBC App");
        // try with resources automatically closes connection;
        try (Connection connection = getConnection()) {
            System.out.println("Database established successfully");
            // Display database information
            System.out.println("Database Name:" + connection.getCatalog());
            // Connection is closed;
            System.out.println("Database Connection Status: " + connection.getCatalog());

        } catch (SQLException e) {
            System.out.println("Database connection failed");
            System.out.println("Error: " + e.getMessage());
        }
        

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
    

}
