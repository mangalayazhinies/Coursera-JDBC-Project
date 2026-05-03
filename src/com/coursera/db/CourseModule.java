package com.coursera.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// -------------------------------------------------------
//  CourseModule.java
//  Module 2 — Course Enrollment (Part A: Adding Courses)
//  This class handles inserting a new course into the
//  'courses' table using PreparedStatement.
// -------------------------------------------------------

public class CourseModule {

    // This method inserts one course into the courses table.
    public static void insertCourse(String courseName, String instructorName,
                                    int durationHours) {

        // Step 1: Write the SQL INSERT query with ? placeholders
        String sql = "INSERT INTO courses (course_name, instructor_name, duration_hours) "
                   + "VALUES (?, ?, ?)";

        // Step 2: Open a connection and prepare the statement
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // Step 3: Set the values for each ? in order
            pst.setString(1, courseName);
            pst.setString(2, instructorName);
            pst.setInt(3, durationHours);   // setInt for number values

            // Step 4: Execute the INSERT
            int rowsInserted = pst.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Course inserted successfully: " + courseName);
            }

        } catch (SQLException e) {
            System.out.println("Error inserting course: " + e.getMessage());
        }
    }
}