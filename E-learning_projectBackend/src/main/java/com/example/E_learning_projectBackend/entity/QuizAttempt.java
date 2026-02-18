package com.example.E_learning_projectBackend.entity;

import com.example.E_learning_projectBackend.enums.AttemptStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "quiz_attempts")
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QuizAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    private Integer attemptNumber;
    private Double score;
    private Integer timeSpent; // in seconds
    private LocalDateTime startedAt;
    private LocalDateTime submittedAt;

    @Enumerated(EnumType.STRING)
    private AttemptStatus status; // IN_PROGRESS, SUBMITTED, GRADED

    @OneToMany(mappedBy = "quizAttempt", cascade = CascadeType.ALL)
    private List<Answer> answers;

    private String feedback;
    private Boolean passed;
}