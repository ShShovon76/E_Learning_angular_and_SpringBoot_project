package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.SubmissionStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssignmentSubmissionDTO {
    private Long id;
    private String submissionText;
    private String attachedFileUrl;
    private LocalDateTime submittedAt;
    private Double points;
    private String feedback;
    private SubmissionStatus status;
}
