package com.wipro.student.restapi.dto;

public class StudentCourseVO {   // POJO / View Object / DTO

    private StudentDTO student;
    private Course course;

    public StudentCourseVO() {

    }

    public StudentCourseVO(StudentDTO student, Course course) {
        super();
        this.student = student;
        this.course = course;
    }

    public StudentDTO getStudent() {
        return student;
    }

    public void setStudent(StudentDTO student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}