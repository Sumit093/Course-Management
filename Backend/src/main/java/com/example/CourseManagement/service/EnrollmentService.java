package com.example.CourseManagement.service;

import com.example.CourseManagement.models.Enrollment;
import com.example.CourseManagement.models.Student;
import com.example.CourseManagement.repository.EnrollmentRepo;
import com.example.CourseManagement.repository.StudentRepo;
import com.example.CourseManagement.requestDto.EnrollmentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EnrollmentService {

    @Autowired
    StudentRepo studentRepo;
    @Autowired
    EnrollmentRepo enrollmentRepo;

    public Enrollment enroll(EnrollmentDto enrollmentDto){
        Student student = studentRepo.findByEmail(enrollmentDto.getStudentEmail());
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(student.getId());
        enrollment.setCourseId(enrollmentDto.getCourseID());
        enrollment.setEnrolledDate(LocalDate.now());

        return enrollmentRepo.save(enrollment);




    }
}
