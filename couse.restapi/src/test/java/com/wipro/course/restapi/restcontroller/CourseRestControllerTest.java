package com.wipro.course.restapi.restcontroller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.hexaware.restapi.dto.CourseDTO;
import com.hexaware.restapi.entity.Course;

@SpringBootTest
class CourseRestControllerTest {

    @Autowired
    RestTemplate restTemplate;

    Logger logger = LoggerFactory.getLogger(CourseRestControllerTest.class);

    String baseURL = "http://localhost:8383/api/courses";

    @Test
    void testAddCourse() {

        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setCourseName("Java Full Stack");
        courseDTO.setCourseFee(15000);

        Course course = restTemplate.postForObject(
                baseURL + "/add",
                courseDTO,
                Course.class
        );

        logger.info("Course Added: " + course);
        assertNotNull(course);
    }

    @Test
    void testGetById() {

        int id = 1;

        ResponseEntity<Course> response =
                restTemplate.getForEntity(
                        baseURL + "/get/" + id,
                        Course.class
                );

        Course course = response.getBody();

        logger.info("Course : " + course);
        logger.info(response.getStatusCode().toString());
        logger.info("Response : " + response);

        assertTrue(course.getCourseId() > 0);

        Course course2 = restTemplate.getForObject(
                baseURL + "/get/" + id,
                Course.class
        );

        assertNotNull(course2);
        logger.info(course2.toString());
    }

    @Test
    void testGetAllCourses() {

        List<Course> list =
                restTemplate.getForObject(
                        baseURL + "/getall",
                        List.class
                );

        logger.info("List of Courses : " + list);
        assertNotNull(list);
    }
}