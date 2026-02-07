package com.example.CourseManagement.repository;

import com.example.CourseManagement.models.Student;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class StudentRepo {
    Map<Integer, Student> studentDb = new HashMap<>();
    int idCounter = 1;

    public Student save(Student student){
//        if(studentDb.containsKey(student.getId())){
//            student.setId(id);
//            studentDb.put(student.getId(), student);
//            return student;
//        }
//        return null;
        student.setId(idCounter++);
        studentDb.put(student.getId(), student);
        return student;
    }

    public Student findByEmail(String email){
        for(Student student :studentDb.values()){
            if(student.getEmail().equals(email)){
                return student;
            }

        }
        return null;
    }
}
