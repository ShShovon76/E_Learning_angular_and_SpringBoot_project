package com.example.E_learning_projectBackend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    private Integer rating; // 1-5
    private String comment;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Boolean isVerifiedPurchase; // Only students who enrolled can review
}