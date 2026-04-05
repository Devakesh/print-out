package com.example.printout;

import java.sql.*;
import java.util.Scanner;

public class PrintoutApplication {

    // Database configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/printout_app";
    private static final String DB_USER = "root";  // Change this if using different username
    private static final String DB_PASSWORD = ""; // Change this if using password

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Printout Application ===");
        System.out.print("Enter your data: ");
        String userInput = scanner.nextLine();

        // Print the data back to user
        System.out.println("\nYou entered: " + userInput);

        // Save to database
        try {
            saveToDatabase(userInput);
            System.out.println("Data saved successfully with timestamp!");
        } catch (SQLException e) {
            System.err.println("Error saving to database: " + e.getMessage());
            System.err.println("\nTo fix this:");
            System.err.println("1. Make sure MySQL is running");
            System.err.println("2. Update DB_USER and DB_PASSWORD in the code if needed");
            System.err.println("3. Run the database_setup.sql script first");
        }

        scanner.close();
    }

    private static void saveToDatabase(String data) throws SQLException {
        String query = "INSERT INTO user_data (data) VALUES (?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, data);
            pstmt.executeUpdate();
        }
    }
}
