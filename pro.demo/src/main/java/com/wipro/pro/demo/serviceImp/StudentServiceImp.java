package com.wipro.pro.demo.serviceImp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.pro.demo.dao.StudentDao;
import com.wipro.pro.demo.entity.Student;
import com.wipro.pro.demo.service.StudentService;

@Service
public class StudentServiceImp implements StudentService {

 private StudentDao dao;

 @Autowired
 public StudentServiceImp(StudentDao dao){
  this.dao = dao;
 }

 @Override
 public void saveStudent(Student s){
  dao.save(s);
 }
}
