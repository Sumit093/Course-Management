package com.example.CourseManagement.repository;

import com.example.CourseManagement.models.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CourseRepo {
    Map<Integer, Course> courseDb = new HashMap<>();
    int id = 1;

    public Course save(Course course){
        if(!courseDb.containsKey(course.getId())){
            course.setId(id);
            id++;
            courseDb.put(course.getId(), course);

            return course;
        }

        return null;
    }

    public List<Course> getAllCourses(){
        return new ArrayList<>(courseDb.values());
    }
}
