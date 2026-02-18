package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.QuestionType;
import lombok.Data;

import java.util.List;

@Data
public class QuestionDTO {
    private Long id;
    private String questionText;
    private QuestionType type;
    private Integer points;
    private Integer order;
    private List<QuestionOptionDTO> options;
}
