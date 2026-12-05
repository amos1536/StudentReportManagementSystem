package org.srms.config;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.*;

public class DatabaseConfig {

    private static final Dotenv dotenv = Dotenv.load();

    private static final String DB_URL = dotenv.get("DB_URL");
    private static final String USER = dotenv.get("DB_USER");
    private static final String PASS = dotenv.get("DB_PASSWORD");
    private static final String DB_NAME = dotenv.get("DB_NAME");

    // Initialize database and tables
    public static void initializeDatabase() {

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            // Create database if not exists
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + DB_NAME + "`");

            System.out.println("Database created/verified: " + DB_NAME);

            try (Connection dbConn = DriverManager.getConnection(
                    DB_URL + DB_NAME, USER, PASS);
                 Statement dbStmt = dbConn.createStatement()) {

                // Students table
                dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS students("
                        + "id INT AUTO_INCREMENT PRIMARY KEY,"
                        + "registrationNumber VARCHAR(50) UNIQUE,"
                        + "firstName VARCHAR(50),"
                        + "lastName VARCHAR(50),"
                        + "email VARCHAR(100),"
                        + "dateOfBirth DATE,"
                        + "department VARCHAR(50),"
                        + "enrollmentDate DATE)");

                // Courses table
                dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS courses("
                        + "id INT AUTO_INCREMENT PRIMARY KEY,"
                        + "courseCode VARCHAR(20) UNIQUE,"
                        + "courseTitle VARCHAR(100),"
                        + "credits INT)");

                // Enrollments table
                dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS enrollments("
                        + "id INT AUTO_INCREMENT PRIMARY KEY,"
                        + "studentId INT,"
                        + "courseId INT,"
                        + "enrollmentDate DATE,"
                        + "FOREIGN KEY(studentId) REFERENCES students(id),"
                        + "FOREIGN KEY(courseId) REFERENCES courses(id))");

                // Grades table
                dbStmt.executeUpdate("CREATE TABLE IF NOT EXISTS grades("
                        + "id INT AUTO_INCREMENT PRIMARY KEY,"
                        + "enrollmentId INT,"
                        + "grade VARCHAR(5),"
                        + "FOREIGN KEY(enrollmentId) REFERENCES enrollments(id))");

                System.out.println("Tables created/verified successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Utility method to get connection to SRMS database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                DB_URL + DB_NAME, USER, PASS);
    }
}
