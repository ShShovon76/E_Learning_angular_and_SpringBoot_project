package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.Level;
import lombok.Data;

import java.util.List;

@Data
public class CourseRequestDTO {
    private String title;
    private String description;
    private Double price;
    private String thumbnail;
    private String category;
    private Level level;
    private Integer duration;
    private Boolean isFeatured;
    private List<String> requirements;
    private List<String> learningObjectives;
}
