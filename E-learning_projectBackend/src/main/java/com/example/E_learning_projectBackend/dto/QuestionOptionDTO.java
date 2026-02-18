package com.example.E_learning_projectBackend.dto;

import lombok.Data;

@Data
public class QuestionOptionDTO {
    private Long id;
    private String optionText;
    private Boolean isCorrect;
    private Integer order;
}
