package com.example.CourseManagement.service;

import com.example.CourseManagement.models.Course;
import com.example.CourseManagement.repository.CourseRepo;
import com.example.CourseManagement.requestDto.CourseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    public Course createCourse(CourseDto courseDto){
        Course course = new Course();
        course.setName(courseDto.getName());
        course.setInstructor(courseDto.getInstructor());
        course.setDuration(courseDto.getDuration());
        course.setStatus(courseDto.getStatus());

        return courseRepo.save(course);
    }

    public List<Course> getAllCourses(){
        return courseRepo.getAllCourses();

    }
}
