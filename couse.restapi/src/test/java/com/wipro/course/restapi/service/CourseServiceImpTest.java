package com.wipro.course.restapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.wipro.course.restapi.dto.CourseDTO;
import com.wipro.course.restapi.entity.Course;

@SpringBootTest
class CourseServiceImpTest {

    @Autowired
    ICourseService service;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
    }

    @Test
    void testAddCourse() {

        CourseDTO dto = new CourseDTO();
        dto.setCourseName("Spring Boot");
        dto.setCourseFee(12000);

        Course course = service.addCourse(dto);

        assertNotNull(course);
        assertEquals("Spring Boot", course.getCourseName());
    }

    @Test
    void testGetById() {
        // you can implement later when DB has data
    }

    @Test
    void testGetAllCourses() {
        // you can implement later
    }
}