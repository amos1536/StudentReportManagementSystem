package org.srms.repository;

import org.srms.model.Course;
import org.srms.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseRepository {

    public void save(Course course) throws SQLException {
        String sql = "INSERT INTO courses(courseCode, courseTitle, credits) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, course.getCourseCode());
            pstmt.setString(2, course.getCourseTitle());
            pstmt.setInt(3, course.getCredits());
            pstmt.executeUpdate();
        }
    }

    public List<Course> findAll() throws SQLException {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Course c = new Course(
                        rs.getLong("id"),
                        rs.getString("courseCode"),
                        rs.getString("courseTitle"),
                        rs.getInt("credits")
                );
                courses.add(c);
            }
        }
        return courses;
    }

    public void update(Course course) throws SQLException {
        String sql = "UPDATE courses SET courseTitle=?, credits=? WHERE courseCode=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, course.getCourseTitle());
            pstmt.setInt(2, course.getCredits());
            pstmt.setString(3, course.getCourseCode());
            pstmt.executeUpdate();
        }
    }

    public void deleteByCode(String courseCode) throws SQLException {
        String sql = "DELETE FROM courses WHERE courseCode=?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, courseCode);
            pstmt.executeUpdate();
        }
    }
}