package com.wipro.student.restapi.dto;

import java.time.LocalDate;

public class StudentDTO {

    private int studentId;
    private String studentName;
    private LocalDate dateOfBirth;
    private int courseId;

    public StudentDTO() {
        super();
    }

    public StudentDTO(int studentId, String studentName, LocalDate dateOfBirth, int courseId) {
        super();
        this.studentId = studentId;
        this.studentName = studentName;
        this.dateOfBirth = dateOfBirth;
        this.courseId = courseId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
}