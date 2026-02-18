package com.example.E_learning_projectBackend.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssignmentDTO {
    private Long id;
    private String title;
    private String description;
    private Long courseId;
    private LocalDateTime dueDate;
    private Integer maxPoints;
    private String submissionType;
}
