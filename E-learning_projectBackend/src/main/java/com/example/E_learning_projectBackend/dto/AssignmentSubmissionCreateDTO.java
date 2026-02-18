package com.example.E_learning_projectBackend.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class AssignmentSubmissionCreateDTO {
    private Long assignmentId;
    private Long studentId;
    private String submissionText;
    private MultipartFile attachedFile;
}
