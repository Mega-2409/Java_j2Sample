package com.wipro.studentdetails.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.wipro.studentdetails.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{
}
