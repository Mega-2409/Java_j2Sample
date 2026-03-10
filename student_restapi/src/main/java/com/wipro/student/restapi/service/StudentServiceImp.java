package com.wipro.student.restapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.wipro.student.restapi.dto.StudentDTO;
import com.wipro.student.restapi.dto.StudentCourseVO;
import com.wipro.student.restapi.entity.Student;
import com.wipro.student.restapi.dto.Course;
import com.wipro.student.restapi.repository.StudentRepository;

@Service
public class StudentServiceImp implements IStudentService {

    @Autowired
    StudentRepository repo;

    @Autowired
    RestTemplate restTemplate;

    @Override
    public Student addStudent(StudentDTO studentDTO) {

        Student student = new Student();
        student.setStudentId(studentDTO.getStudentId());
        student.setStudentName(studentDTO.getStudentName());
        student.setDateOfBirth(studentDTO.getDateOfBirth());
        student.setCourseId(studentDTO.getCourseId());

        return repo.save(student);
    }

    @Override
    public StudentDTO getStudentById(int studentId) {

        Student student = repo.findById(studentId).orElse(null);

        StudentDTO dto = new StudentDTO();
        dto.setStudentId(student.getStudentId());
        dto.setStudentName(student.getStudentName());
        dto.setDateOfBirth(student.getDateOfBirth());
        dto.setCourseId(student.getCourseId());

        return dto;
    }

    @Override
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    @Override
    public StudentCourseVO getStudentAndCourseById(int studentId) {

        // step 1
        StudentDTO student = getStudentById(studentId);
        int cid = student.getCourseId();

        // step 2 call Course microservice
        Course course = restTemplate.getForObject(
                "http://localhost:8383/api/courses/get/" + cid,
                Course.class
        );

        StudentCourseVO vo = new StudentCourseVO();
        vo.setStudent(student);
        vo.setCourse(course);

        return vo;
    }

    @Override
    public void updateCourseByStudent(Course course) {

        restTemplate.put(
                "http://localhost:8383/api/courses/update",
                course
        );

        System.out.println("updated course from student MS");
    }
}