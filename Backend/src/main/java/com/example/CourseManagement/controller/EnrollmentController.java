package com.example.CourseManagement.controller;

import com.example.CourseManagement.models.Enrollment;
import com.example.CourseManagement.requestDto.EnrollmentDto;
import com.example.CourseManagement.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enrollment")
@CrossOrigin

public class EnrollmentController {

    @Autowired
    EnrollmentService enrollmentService;

    @PostMapping("/create")
    public Enrollment enrollStudent(@RequestBody EnrollmentDto enrollmentDto){
        return enrollmentService.enroll(enrollmentDto);

    }



}
