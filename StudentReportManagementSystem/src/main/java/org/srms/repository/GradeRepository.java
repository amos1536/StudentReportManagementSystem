package org.srms.repository;

import org.srms.model.Grade;
import org.srms.config.DatabaseConfig;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GradeRepository {

    public void save(Grade grade) throws SQLException {
        String sql = "INSERT INTO grades(enrollmentId, grade) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // enrollmentId is derived from studentId + courseId in your schema
            pstmt.setLong(1, grade.getId()); // or map enrollmentId properly
            pstmt.setString(2, grade.getGradeValue());
            pstmt.executeUpdate();
        }
    }

    public List<Grade> findAll() throws SQLException {
        List<Grade> grades = new ArrayList<>();
        String sql = "SELECT * FROM grades";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Grade g = new Grade(
                        rs.getLong("id"),
                        0, // studentId can be resolved via enrollment join
                        0, // courseId can be resolved via enrollment join
                        rs.getString("grade"),
                        LocalDate.now() // you can extend schema to store dateRecorded
                );
                grades.add(g);
            }
        }
        return grades;
    }

    public void update(Grade grade) throws SQLException {
        String sql = "UPDATE grades SET grade=? WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, grade.getGradeValue());
            pstmt.setLong(2, grade.getId());
            pstmt.executeUpdate();
        }
    }

    public void deleteById(long id) throws SQLException {
        String sql = "DELETE FROM grades WHERE id=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }
}