package com.klef.jdbcdemo1; // Use just one package

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcDemoApp1 {

    public static void main(String[] args) {
        
        // --- Part 1: The Console Output (from your first file) ---
        System.out.println("Fsd SECTION-67");
        System.out.println("HELLO WORLD");
        System.out.println("WELCOME TO ECLIPSE IDE FOR JAVA & WEB DEVELOPERS");
        System.out.println("Jdbc demo");
        System.out.println("------------------------------------------------");

        // --- Part 2: The Database Connection (from your second file) ---
        String url = "jdbc:mysql://localhost:3306/students_db";
        String username = "root";
        String password = "Guest99*";

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            System.out.println("Attempting to connect to database...");
            
            try (Connection con = DriverManager.getConnection(url, username, password)) {
                System.out.println("Connection established successfully!");
            }

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found. Please add the JAR to your library.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}