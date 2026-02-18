package com.example.E_learning_projectBackend.dto;

import lombok.Data;

@Data
public class ReviewRequestDTO {
    private Integer rating;
    private String comment;
    private Long courseId;

}
