package com.wipro.student.restapi.service;

import java.util.List;

import com.wipro.student.restapi.dto.StudentDTO;
import com.wipro.student.restapi.dto.StudentCourseVO;
import com.wipro.student.restapi.entity.Student;
import com.wipro.student.restapi.dto.Course;

public interface IStudentService {

    public Student addStudent(StudentDTO studentDTO);

    public StudentDTO getStudentById(int studentId);

    public List<Student> getAllStudents();

    public StudentCourseVO getStudentAndCourseById(int studentId);

    public void updateCourseByStudent(Course course);
}