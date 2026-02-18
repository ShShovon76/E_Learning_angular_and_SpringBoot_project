package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.AttemptStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class QuizAttemptDTO {
    private Long id;
    private QuizDTO quiz;
    private UserDTO student;
    private Integer attemptNumber;
    private Double score;
    private Integer timeSpent;
    private LocalDateTime startedAt;
    private LocalDateTime submittedAt;
    private AttemptStatus status;
    private List<AnswerDTO> answers;
    private String feedback;
    private Boolean passed;
}
