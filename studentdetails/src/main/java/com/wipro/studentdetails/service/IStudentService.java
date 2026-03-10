package com.wipro.studentdetails.service;

import java.util.List;
import com.wipro.studentdetails.dto.StudentDTO;
import com.wipro.studentdetails.entity.Student;

public interface IStudentService {

 Student addStudent(StudentDTO dto);
 Student getStudent(int id);
 List<Student> getAll();
 Student updateStudent(int id,StudentDTO dto);
 void deleteStudent(int id);
}
