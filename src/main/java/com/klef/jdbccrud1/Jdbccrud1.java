package com.klef.jdbccrud1; // Ensure this matches your package name

//--- THESE IMPORTS WERE MISSING ---
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
//----------------------------------

public class Jdbccrud1 {
 public static void main(String[] args) {
     System.out.println("Hello World!");

     String url = "jdbc:mysql://localhost:3306/students_db";
     String username = "root";
     String password = "Guest99*"; 

     try {
         // Load Driver
         Class.forName("com.mysql.cj.jdbc.Driver");

         // Create Connection
         Connection con = DriverManager.getConnection(url, username, password);
         System.out.println("MySQL Connected to Jdbc Program");

         // Create Statement
         Statement stmt = con.createStatement();

         // Execute Query
         ResultSet rs = stmt.executeQuery("SELECT * FROM student");

         // Process Result
         while (rs.next()) {
             System.out.println(rs.getInt(1) + " " + rs.getString(2));
         }

         // Close Connection
         con.close();

     } catch (Exception e) {
         System.out.println(e);
     }
 }
}