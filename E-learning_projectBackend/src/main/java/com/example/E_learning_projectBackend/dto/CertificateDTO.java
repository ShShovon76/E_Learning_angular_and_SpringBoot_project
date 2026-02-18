package com.example.E_learning_projectBackend.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CertificateDTO {
    private Long id;
    private String certificateId;
    private String studentName;
    private String courseName;
    private LocalDateTime issueDate;
    private LocalDateTime expiryDate;
    private UserDTO student;
    private CourseDTO course;
    private String instructorName;
    private Integer completionPercentage;
    private String certificateUrl;
}
