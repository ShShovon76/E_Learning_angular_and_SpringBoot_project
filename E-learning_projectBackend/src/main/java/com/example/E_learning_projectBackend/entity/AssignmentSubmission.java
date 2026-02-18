package com.example.E_learning_projectBackend.entity;

import com.example.E_learning_projectBackend.enums.SubmissionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "assignment_submissions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class AssignmentSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    @Column(columnDefinition = "TEXT")
    private String submissionText;

    private String attachedFileUrl;
    private LocalDateTime submittedAt;
    private Double points;
    private String feedback;
    private LocalDateTime gradedAt;

    @Enumerated(EnumType.STRING)
    private SubmissionStatus status; // SUBMITTED, GRADED, LATE
}
