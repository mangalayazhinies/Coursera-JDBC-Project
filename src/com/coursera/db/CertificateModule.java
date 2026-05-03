package com.coursera.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// -------------------------------------------------------
//  CertificateModule.java
//  Module 3 — Certificate Generation
//  This class handles inserting a certificate into the
//  'certificates' table using PreparedStatement.
//
//  Note: A certificate should only be generated when
//  the enrollment status is "completed".
//  The enrollmentId must already exist in the enrollments table.
// -------------------------------------------------------

public class CertificateModule {

    // This method generates (inserts) a certificate for a completed enrollment.
    // enrollmentId must match an existing row in the enrollments table.
    public static void insertCertificate(int enrollmentId, String issuedDate) {

        // Step 1: Write the SQL INSERT query
        String sql = "INSERT INTO certificates (enrollment_id, issued_date) "
                   + "VALUES (?, ?)";

        // Step 2: Open connection and prepare the statement
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            // Step 3: Set the values for each ? placeholder
            pst.setInt(1, enrollmentId);    // must match a valid enrollment_id
            pst.setString(2, issuedDate);   // format: "YYYY-MM-DD"

            // Step 4: Run the INSERT
            int rowsInserted = pst.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("Certificate issued successfully for Enrollment ID: "
                        + enrollmentId + " on " + issuedDate);
            }

        } catch (SQLException e) {
            System.out.println("Error issuing certificate: " + e.getMessage());
        }
    }
}
