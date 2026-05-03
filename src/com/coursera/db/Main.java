package com.coursera.db;

//-------------------------------------------------------
//Main.java
//This is the starting point of the program.
//It calls all three modules and inserts sample data
//into the database.
//
//Run order matters:
//1. Insert users first
//2. Insert courses next
//3. Insert enrollments (needs user_id and course_id)
//4. Insert certificates last (needs enrollment_id)
//-------------------------------------------------------

public class Main {

public static void main(String[] args) {

    System.out.println("========================================");
    System.out.println("   Coursera JDBC Demo — Data Insertion  ");
    System.out.println("========================================\n");

    // ------------------------------------------------
    //  MODULE 1 — User Registration
    //  Inserting 3 sample users into the users table
    // ------------------------------------------------

    System.out.println("--- Module 1: Inserting Users ---");

    // insertUser(fullName, email, password, phoneNumber, createdDate)
    UserModule.insertUser(
        "Arjun Sharma",
        "arjun.sharma@gmail.com",
        "pass123",
        "9876543210",
        "2024-01-10"
    );

    UserModule.insertUser(
        "Priya Nair",
        "priya.nair@gmail.com",
        "priya456",
        "9123456789",
        "2024-01-12"
    );

    UserModule.insertUser(
        "Rahul Verma",
        "rahul.verma@gmail.com",
        "rahul789",
        "9988776655",
        "2024-01-15"
    );

    System.out.println();

    // ------------------------------------------------
    //  MODULE 2 — Part A: Adding Courses
    //  Inserting 3 sample courses into the courses table
    // ------------------------------------------------

    System.out.println("--- Module 2 (Part A): Inserting Courses ---");

    // insertCourse(courseName, instructorName, durationHours)
    CourseModule.insertCourse(
        "Java for Beginners",
        "Dr. Ramesh Kumar",
        30
    );

    CourseModule.insertCourse(
        "Python and Data Science",
        "Prof. Sneha Iyer",
        45
    );

    CourseModule.insertCourse(
        "Web Development with HTML & CSS",
        "Mr. Anil Mehta",
        20
    );

    System.out.println();

    // ------------------------------------------------
    //  MODULE 2 — Part B: Enrolling Users in Courses
    //
    //  IMPORTANT: The user_id and course_id values
    //  must match the AUTO_INCREMENT IDs generated
    //  when we inserted users and courses above.
    //
    //  Since we inserted in order:
    //    user_id  1 = Arjun Sharma
    //    user_id  2 = Priya Nair
    //    user_id  3 = Rahul Verma
    //    course_id 1 = Java for Beginners
    //    course_id 2 = Python and Data Science
    //    course_id 3 = Web Development
    // ------------------------------------------------

    System.out.println("--- Module 2 (Part B): Inserting Enrollments ---");

    // insertEnrollment(userId, courseId, status, enrolledDate)
    EnrollmentModule.insertEnrollment(1, 1, "completed", "2024-01-20");
    // Arjun enrolled in Java for Beginners — and completed it

    EnrollmentModule.insertEnrollment(2, 2, "enrolled",  "2024-01-22");
    // Priya enrolled in Python and Data Science — still in progress

    EnrollmentModule.insertEnrollment(3, 3, "completed", "2024-01-25");
    // Rahul enrolled in Web Development — and completed it

    EnrollmentModule.insertEnrollment(1, 2, "enrolled",  "2024-02-01");
    // Arjun also enrolled in Python — still in progress
    // (this shows one user can enroll in multiple courses)

    System.out.println();

    // ------------------------------------------------
    //  MODULE 3 — Certificate Generation
    //
    //  Certificates are only given for enrollments
    //  that are marked as "completed".
    //
    //  From the enrollments above:
    //    enrollment_id 1 = Arjun + Java  (completed) ✓
    //    enrollment_id 2 = Priya + Python (enrolled)  ✗ no cert yet
    //    enrollment_id 3 = Rahul + Web    (completed) ✓
    //    enrollment_id 4 = Arjun + Python (enrolled)  ✗ no cert yet
    // ------------------------------------------------

    System.out.println("--- Module 3: Issuing Certificates ---");

    // insertCertificate(enrollmentId, issuedDate)
    CertificateModule.insertCertificate(1, "2024-02-05");
    // Certificate for Arjun — Java for Beginners

    CertificateModule.insertCertificate(3, "2024-02-07");
    // Certificate for Rahul — Web Development

    System.out.println();
    System.out.println("========================================");
    System.out.println("   All data inserted successfully!      ");
    System.out.println("   Check your MySQL database to verify. ");
    System.out.println("========================================");
}
}