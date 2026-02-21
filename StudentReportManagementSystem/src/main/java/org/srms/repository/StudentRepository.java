
package org.srms.repository;

import org.srms.config.DatabaseConfig;
import org.srms.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    //  Save new student
    public void save(Student student) {
        String sql = "INSERT INTO students (registrationNumber, firstName, lastName, email, dateOfBirth, department, enrollmentDate) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getRegistrationNumber());
            pstmt.setString(2, student.getFirstName());
            pstmt.setString(3, student.getLastName());
            pstmt.setString(4, student.getEmail());


            if (student.getDateOfBirth() != null) {
                pstmt.setDate(5, Date.valueOf(student.getDateOfBirth()));
            } else {
                pstmt.setNull(5, Types.DATE);
            }

            pstmt.setString(6, student.getDepartment());

            if (student.getEnrollmentDate() != null) {
                pstmt.setDate(7, Date.valueOf(student.getEnrollmentDate()));
            } else {
                pstmt.setNull(7, Types.DATE);
            }

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //  Update existing student
    public void update(Student student) {
        String sql = "UPDATE students SET firstName=?, lastName=?, email=?, dateOfBirth=?, department=?, enrollmentDate=? "
                + "WHERE registrationNumber=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setString(3, student.getEmail());

            if (student.getDateOfBirth() != null) {
                pstmt.setDate(4, Date.valueOf(student.getDateOfBirth()));
            } else {
                pstmt.setNull(4, Types.DATE);
            }

            pstmt.setString(5, student.getDepartment());

            if (student.getEnrollmentDate() != null) {
                pstmt.setDate(6, Date.valueOf(student.getEnrollmentDate()));
            } else {
                pstmt.setNull(6, Types.DATE);
            }

            pstmt.setString(7, student.getRegistrationNumber());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //  Delete student by registration number
    public void delete(String registrationNumber) {
        String sql = "DELETE FROM students WHERE registrationNumber=?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, registrationNumber);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //  Get all students
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT registrationNumber, firstName, lastName, email, dateOfBirth, department, enrollmentDate FROM students";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student s = new Student(
                        null, // no id column, use null
                        rs.getString("registrationNumber"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("email"),
                        rs.getDate("dateOfBirth") != null ? rs.getDate("dateOfBirth").toLocalDate() : null,
                        rs.getString("department"),
                        rs.getDate("enrollmentDate") != null ? rs.getDate("enrollmentDate").toLocalDate() : null
                );
                students.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }
}
