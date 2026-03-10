package com.wipro.course.restapi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.course.restapi.entity.Course;

@Repository

public interface CourseRepository extends JpaRepository<Course, Integer>{

}
