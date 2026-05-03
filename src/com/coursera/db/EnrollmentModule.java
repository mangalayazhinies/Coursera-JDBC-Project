package com.coursera.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// -------------------------------------------------------
//  EnrollmentModule.java
//  Module 2 — Course Enrollment (Part B: Enrolling Users)
//  This class handles inserting an enrollment record into
//  the 'enrollments' table using PreparedStatement.
//
//  Note: A user must already exist in the 'users' table
//  and the course must already exist in the 'courses' table
//  before you can insert an enrollment.
// -------------------------------------------------------

public class EnrollmentModule {

    // This method enrolls a user in a course.
    // userId and courseId must match existing rows in users and courses tables.
    public static void insertEnrollment(int userId, int courseId,
                                        String status, String enrolledDate) {

        // Step 1: Write the SQL INSERT query
        // user_id and course_id are foreign keys — they reference other tables
        String sql = "INSERT INTO enrollments (user_id, course_id, status, enrolled_date) "
                   + "VALUES (?, ?, ?, ?)";

        // Step 2: Open connection and prepare the statement
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // Step 3: Set values for each placeholder in order
            pst.setInt(1, userId);          // must match a valid user_id
            pst.setInt(2, courseId);        // must match a valid course_id
            pst.setString(3, status);       // "enrolled" or "completed"
            pst.setString(4, enrolledDate); // format: "YYYY-MM-DD"

            // Step 4: Run the INSERT
            int rowsInserted = pst.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Enrollment inserted successfully — "
                        + "User ID: " + userId + " → Course ID: " + courseId);
            }

        } catch (SQLException e) {
            // This error often means the userId or courseId doesn't exist yet
            System.out.println("Error inserting enrollment: " + e.getMessage());
        }
    }
}