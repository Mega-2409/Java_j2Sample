package com.wipro.pro.demo.daoImp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.wipro.pro.demo.dao.StudentDao;
import com.wipro.pro.demo.entity.Student;

@Repository
public class StudentDaoImp implements StudentDao {

 @Autowired
 private SessionFactory factory;

 @Override
 public void save(Student s) {

  Session session = factory.getCurrentSession();
  session.save(s);
 }
}
