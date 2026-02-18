package com.example.E_learning_projectBackend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "certificates")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String certificateId; // Unique UUID
    private String studentName;
    private String courseName;
    private LocalDateTime issueDate;
    private LocalDateTime expiryDate;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    private String instructorName;
    private Integer completionPercentage;
    private String certificateUrl;
}
