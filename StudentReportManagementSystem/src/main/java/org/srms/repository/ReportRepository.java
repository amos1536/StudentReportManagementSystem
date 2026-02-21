package org.srms.repository;

import org.srms.config.DatabaseConfig;
import org.srms.model.Report;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportRepository {

    public List<Report> getReportData() {
        List<Report> rows = new ArrayList<>();

        String sql =
                "SELECT s.registrationNumber, s.firstName, s.lastName, " +
                        "c.courseCode, c.courseTitle, g.grade " +
                        "FROM grades g " +
                        "JOIN enrollments e ON g.enrollmentId = e.id " +
                        "JOIN students s ON e.studentId = s.id " +
                        "JOIN courses c ON e.courseId = c.id";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String regNo = rs.getString("registrationNumber");
                String name = rs.getString("firstName") + " " + rs.getString("lastName");
                String courseCode = rs.getString("courseCode");
                String courseTitle = rs.getString("courseTitle");
                String grade = rs.getString("grade");

                rows.add(new Report(regNo, name, courseCode, courseTitle, grade));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }
}