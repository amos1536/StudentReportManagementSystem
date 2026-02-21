package org.srms.model;
public class Course {
    private long id;
    private String courseCode;
    private String courseTitle;
    private int credits;
    public Course(long id,String courseCode,String courseTitle,int credits){
        this.id=id;
        this.courseCode=courseCode;
        this.courseTitle=courseTitle;
        this.credits=credits;
    }
    public long getId() {
        return id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCredits() {
        return credits;
    }


    public void setId(long id) {
        this.id = id;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseTitle + " (" + credits + " credits)";
    }

}

