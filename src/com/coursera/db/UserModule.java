package com.coursera.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// -------------------------------------------------------
//  UserModule.java
//  Module 1 — User Registration
//  This class handles inserting a new user into the
//  'users' table using PreparedStatement.
// -------------------------------------------------------

public class UserModule {

    // This method inserts one user into the users table.
    // We pass all the user details as parameters.
    public static void insertUser(String fullName, String email,
                                  String password, String phoneNumber,
                                  String createdDate) {

        // Step 1: Write the SQL INSERT query.
        // We use ? as placeholders — PreparedStatement fills them in safely.
        String sql = "INSERT INTO users (full_name, email, password, phone_number, created_date) "
                   + "VALUES (?, ?, ?, ?, ?)";

        // Step 2: Open a connection and prepare the statement.
        // 'try-with-resources' automatically closes the connection when done.
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // Step 3: Fill in the ? placeholders in order (1 = first ?, 2 = second ?, etc.)
            pst.setString(1, fullName);
            pst.setString(2, email);
            pst.setString(3, password);
            pst.setString(4, phoneNumber);
            pst.setString(5, createdDate);  // format: "YYYY-MM-DD"

            // Step 4: Run the INSERT query
            int rowsInserted = pst.executeUpdate();

            // Step 5: Check if it worked
            if (rowsInserted > 0) {
                System.out.println("User inserted successfully: " + fullName);
            }

        } catch (SQLException e) {
            // If something goes wrong (e.g. duplicate email), print the error
            System.out.println("Error inserting user: " + e.getMessage());
        }
    }
}