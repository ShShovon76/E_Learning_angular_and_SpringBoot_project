package com.example.E_learning_projectBackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class AnswerSubmitDTO {
    private Long questionId;
    private String answerText;
    private List<Long> selectedOptionIds;
}
