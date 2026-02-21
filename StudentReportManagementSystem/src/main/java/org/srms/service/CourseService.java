package org.srms.service;

import org.srms.model.Course;
import org.srms.repository.CourseRepository;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class CourseService {
    private final CourseRepository repo = new CourseRepository();

    public void addCourse(Course course) {
        if (course.getCourseCode() == null || course.getCourseCode().isEmpty()) {
            throw new IllegalArgumentException("Course code required");
        }
        try {
            repo.save(course);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Course> getAllCourses() {
        try {
            return repo.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public void updateCourse(Course course) {
        try {
            repo.update(course);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCourse(String courseCode) {
        try {
            repo.deleteByCode(courseCode);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}