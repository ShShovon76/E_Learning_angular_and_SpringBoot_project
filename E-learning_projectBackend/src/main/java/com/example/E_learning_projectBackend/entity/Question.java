package com.example.E_learning_projectBackend.entity;

import com.example.E_learning_projectBackend.enums.QuestionType;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "questions")
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String questionText;

    @Enumerated(EnumType.STRING)
    private QuestionType type; // MULTIPLE_CHOICE, TRUE_FALSE, ESSAY

    private Integer points;
    private Integer orders;

    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    @OneToMany(mappedBy = "questions", cascade = CascadeType.ALL)
    private List<QuestionOption> options;

    @OneToMany(mappedBy = "questions", cascade = CascadeType.ALL)
    private List<Answer> answers;
}