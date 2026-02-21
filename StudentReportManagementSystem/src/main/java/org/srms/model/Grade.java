package org.srms.model;



import java.time.LocalDate;

public class Grade {

    private long id;
    private long studentId;
    private long courseId;
    private String gradeValue;
    private LocalDate dateRecorded;

    public Grade(long id, long studentId, long courseId, String gradeValue, LocalDate dateRecorded) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.gradeValue = gradeValue;
        this.dateRecorded = dateRecorded;
    }

    public Grade(int id, long studentId, long courseId, int i) {
    }

    // --- Getters ---
    public long getId() {
        return id;
    }

    public long getStudentId() {
        return studentId;
    }

    public long getCourseId() {
        return courseId;
    }

    public String getGradeValue() {
        return gradeValue;
    }

    public LocalDate getDateRecorded() {
        return dateRecorded;
    }

    // --- Setters ---
    public void setId(long id) {
        this.id = id;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public void setGradeValue(String gradeValue) {
        this.gradeValue = gradeValue;
    }

    public void setDateRecorded(LocalDate dateRecorded) {
        this.dateRecorded = dateRecorded;
    }

    @Override
    public String toString() {
        return "Student " + studentId +
                " - Course " + courseId +
                " : " + gradeValue;
    }
}

