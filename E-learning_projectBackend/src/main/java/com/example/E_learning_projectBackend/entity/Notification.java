package com.example.E_learning_projectBackend.entity;

import com.example.E_learning_projectBackend.enums.NotificationType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String title;
    private String message;
    private LocalDateTime createdAt;
    private Boolean isRead;

    @Enumerated(EnumType.STRING)
    private NotificationType type; // COURSE, SYSTEM, ASSIGNMENT, QUIZ

    private String relatedEntityType; // Course, Quiz, Assignment
    private Long relatedEntityId;
    private String actionUrl;
}