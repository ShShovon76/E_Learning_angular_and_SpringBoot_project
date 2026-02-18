package com.example.E_learning_projectBackend.dto;


import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class EnrollmentDTO {
    private Long id;
    private UserDTO student;
    private CourseDTO course;
    private LocalDateTime enrolledDate;
    private Integer progress;
    private List<Long> completedLessons;
}