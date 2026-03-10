package com.wipro.student.restapi.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wipro.student.restapi.dto.StudentDTO;
import com.wipro.student.restapi.dto.StudentCourseVO;
import com.wipro.student.restapi.entity.Student;
import com.wipro.student.restapi.dto.Course;
import com.wipro.student.restapi.service.IStudentService;

@RestController
@RequestMapping("/api/students")
public class StudentRestController {

    @Autowired
    IStudentService service;

    @PostMapping(value="/add", produces="application/json", consumes="application/json")
    public Student addStudent(@RequestBody StudentDTO studentDTO) {
        return service.addStudent(studentDTO);
    }

    @GetMapping("/get/{studentId}")
    public StudentDTO getStudentById(@PathVariable int studentId) {
        return service.getStudentById(studentId);
    }

    @GetMapping("/getall")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/get/student-course/{studentId}")
    public StudentCourseVO getStudentAndCourseById(@PathVariable int studentId) {
        return service.getStudentAndCourseById(studentId);
    }

    @PutMapping("/update/course-by-student")
    public String updateCourseByStudent(@RequestBody Course course) {

        service.updateCourseByStudent(course);

        return "course updated by student..";
    }
}