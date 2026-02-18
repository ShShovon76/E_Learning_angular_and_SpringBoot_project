package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.Level;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CourseDTO {
    private Long id;
    private String title;
    private String description;
    private UserDTO instructor;
    private Double price;
    private Double rating;
    private Integer students;
    private String thumbnail;
    private String category;
    private Level level;
    private Integer duration;
    private LocalDateTime createdDate;
    private Boolean isFeatured;
    private List<String> requirements;
    private List<String> learningObjectives;
}
