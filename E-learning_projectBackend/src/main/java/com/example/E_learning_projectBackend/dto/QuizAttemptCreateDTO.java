package com.example.E_learning_projectBackend.dto;

import lombok.Data;

@Data
public class QuizAttemptCreateDTO {
    private Long quizId;
    private Long studentId;
}