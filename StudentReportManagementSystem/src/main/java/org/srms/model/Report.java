package org.srms.model;

public class Report {
    private String registrationNumber;
    private String studentName;
    private String courseCode;
    private String courseTitle;
    private String grade;

    public Report(String registrationNumber, String studentName,
                  String courseCode, String courseTitle,
                  String grade) {
        this.registrationNumber = registrationNumber;
        this.studentName = studentName;
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.grade = grade;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public String getStudentName() {
        return studentName;
    }
    public String getCourseCode() {
        return courseCode;
    }
    public String getCourseTitle() {
        return courseTitle;
    }
    public String getGrade() {
        return grade;
    }
}