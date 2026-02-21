package org.srms.repository;

import org.srms.model.Enrollment;
import org.srms.config.DatabaseConfig;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentRepository {

    public void save(Enrollment enrollment) throws SQLException {
        String sql = "INSERT INTO enrollments(studentId, courseId, enrollmentDate) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, enrollment.getStudentId());
            pstmt.setInt(2, enrollment.getCourseId());
            pstmt.setDate(3, Date.valueOf(enrollment.getEnrollmentDate()));
            pstmt.executeUpdate();
        }
    }

    public List<Enrollment> findAll() throws SQLException {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT * FROM enrollments";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Enrollment e = new Enrollment(
                        rs.getInt("studentId"),
                        rs.getInt("courseId"),
                        rs.getDate("enrollmentDate").toLocalDate()
                );
                e.setId(rs.getInt("id"));
                enrollments.add(e);
            }
        }
        return enrollments;
    }

    public void update(Enrollment enrollment) throws SQLException {
        String sql = "UPDATE enrollments SET studentId=?, courseId=?, enrollmentDate=? WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, enrollment.getStudentId());
            pstmt.setInt(2, enrollment.getCourseId());
            pstmt.setDate(3, Date.valueOf(enrollment.getEnrollmentDate()));
            pstmt.setInt(4, enrollment.getId());
            pstmt.executeUpdate();
        }
    }

    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM enrollments WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
}