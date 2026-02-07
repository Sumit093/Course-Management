package com.example.CourseManagement.requestDto;

public class EnrollmentDto {
    String studentEmail;
    int courseId;

    public EnrollmentDto(String studentEmail, int courseId) {
        this.studentEmail = studentEmail;
        this.courseId = courseId;
    }

    public EnrollmentDto(){

    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public int getCourseID() {
        return courseId;
    }

    public void setCourseID(int courseID) {
        this.courseId = courseID;
    }
}
