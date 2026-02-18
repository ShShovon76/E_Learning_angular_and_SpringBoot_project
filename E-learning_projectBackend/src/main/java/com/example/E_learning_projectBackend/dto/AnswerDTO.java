package com.example.E_learning_projectBackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class AnswerDTO {
    private Long id;
    private Long questionId;
    private String answerText;
    private List<Long> selectedOptionIds;
    private Boolean isCorrect;
    private Double pointsAwarded;
    private String teacherFeedback;
}
