package org.srms.service;

import org.srms.model.Grade;
import org.srms.repository.GradeRepository;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class GradeService {
    private final GradeRepository repo = new GradeRepository();

    public void addGrade(Grade grade) {
        if (grade.getGradeValue() == null || grade.getGradeValue().isEmpty()) {
            throw new IllegalArgumentException("Grade value required");
        }
        try {
            repo.save(grade);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Grade> getAllGrades() {
        try {
            return repo.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public void updateGrade(Grade grade) {
        try {
            repo.update(grade);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteGrade(long id) {
        try {
            repo.deleteById(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}