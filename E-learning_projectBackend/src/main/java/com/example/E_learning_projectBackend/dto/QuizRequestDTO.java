package com.example.E_learning_projectBackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuizRequestDTO {
    private String title;
    private String description;
    private Long courseId;
    private Long lessonId;
    private Integer timeLimit;
    private Integer maxAttempts;
    private Double passingScore;
    private List<QuestionRequestDTO> questions;
}
