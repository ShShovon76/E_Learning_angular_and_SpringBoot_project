package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.LessonType;
import lombok.Data;

@Data
public class LessonDTO {
    private Long id;
    private String title;
    private String description;
    private LessonType type;
    private Integer duration;
    private String videoUrl;
    private String content;
    private Integer order;
    private Boolean isFree;
    private Long courseId;
}
