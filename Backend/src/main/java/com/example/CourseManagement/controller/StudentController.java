package com.example.CourseManagement.controller;

import com.example.CourseManagement.models.Student;

import com.example.CourseManagement.requestDto.LoginDto;
import com.example.CourseManagement.requestDto.StudentRegistrationDto;
import com.example.CourseManagement.respondDto.StudentResponseDto;
import com.example.CourseManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService studentService;
    @PostMapping("/register")
    public Student studentRegistration(@RequestBody StudentRegistrationDto dto) {
        Student student = studentService.register(dto);
        System.out.println("STUDENT FROM SERVICE = " + student);
        return student;
    }

    @PostMapping("/login")
    public StudentResponseDto studentLogin(@RequestBody LoginDto loginDto){
        return studentService.login(loginDto);
    }
}
