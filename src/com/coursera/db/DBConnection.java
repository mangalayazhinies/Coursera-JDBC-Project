package com.coursera.db;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
 
// -------------------------------------------------------
//  DBConnection.java
//  This class handles connecting to the MySQL database.
//  We use it in every module so we don't repeat this code.
// -------------------------------------------------------
 
public class DBConnection {
 
    // Change these three values to match your MySQL setup
    private static final String URL      = "jdbc:mysql://localhost:3306/coursera_db";
    private static final String USERNAME = "root";       // your MySQL username
    private static final String PASSWORD = "root"; // your MySQL password
 
    // This method returns a live connection to the database
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
 