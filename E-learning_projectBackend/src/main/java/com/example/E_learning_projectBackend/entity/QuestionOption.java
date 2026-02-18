package com.example.E_learning_projectBackend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "question_options")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class QuestionOption {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String optionText;
    private Boolean isCorrect;
    private Integer orders;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question questions;
}
