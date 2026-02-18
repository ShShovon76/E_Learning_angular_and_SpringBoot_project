package com.example.E_learning_projectBackend.dto;

import lombok.Data;

@Data
public class QuestionOptionRequestDTO {
    private String optionText;
    private Boolean isCorrect;
    private Integer order;
}