package com.example.CourseManagement.service;

import com.example.CourseManagement.models.Student;
import com.example.CourseManagement.repository.StudentRepo;
import com.example.CourseManagement.requestDto.LoginDto;
import com.example.CourseManagement.requestDto.StudentRegistrationDto;
import com.example.CourseManagement.respondDto.StudentResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public Student register(StudentRegistrationDto registrationDto) {
        Student student = new Student();
        student.setName(registrationDto.getName());
        student.setEmail(registrationDto.getEmail());
        student.setPassword((registrationDto.getPassword()));

        return  studentRepo.save(student);
    }

    public StudentResponseDto login(LoginDto loginDto){
        Student student = studentRepo.findByEmail(loginDto.getEmail());
        if(student == null){
            throw new RuntimeException("User id not in DB");
        }
        if(student.getPassword().equals(loginDto.getPassword())){
            StudentResponseDto responsaDto = new StudentResponseDto();
            responsaDto.setName(student.getName());
            responsaDto.setEmail(student.getEmail());

            return responsaDto;
        }
        return null;

    }
}
