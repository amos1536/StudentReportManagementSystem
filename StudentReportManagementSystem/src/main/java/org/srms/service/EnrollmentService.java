package org.srms.service;

import org.srms.model.Enrollment;
import org.srms.repository.EnrollmentRepository;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository repo = new EnrollmentRepository();

    public void addEnrollment(Enrollment enrollment) {
        if (enrollment.getStudentId() <= 0 || enrollment.getCourseId() <= 0) {
            throw new IllegalArgumentException("Valid student and course IDs required");
        }
        try {
            repo.save(enrollment);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Enrollment> getAllEnrollments() {
        try {
            return repo.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public void updateEnrollment(Enrollment enrollment) {
        try {
            repo.update(enrollment);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEnrollment(int id) {
        try {
            repo.deleteById(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}