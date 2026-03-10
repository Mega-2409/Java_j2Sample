package com.wipro.student.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.wipro.student.restapi.entity.Student;
public interface StudentRespository extends JpaRepository<Student, Integer>{

}
