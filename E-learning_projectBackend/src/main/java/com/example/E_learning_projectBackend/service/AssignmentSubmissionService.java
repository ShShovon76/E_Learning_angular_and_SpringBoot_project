package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.AssignmentSubmissionCreateDTO;
import com.example.E_learning_projectBackend.dto.AssignmentSubmissionDTO;
import com.example.E_learning_projectBackend.dto.GradeSubmissionDTO;

import java.util.List;

public interface AssignmentSubmissionService {
    AssignmentSubmissionDTO submitAssignment(AssignmentSubmissionCreateDTO submissionCreateDTO);
    AssignmentSubmissionDTO getSubmissionById(Long id);
    List<AssignmentSubmissionDTO> getSubmissionsByAssignment(Long assignmentId);
    List<AssignmentSubmissionDTO> getSubmissionsByStudent(Long studentId);
    AssignmentSubmissionDTO gradeSubmission(Long submissionId, GradeSubmissionDTO gradeDTO);
    AssignmentSubmissionDTO getSubmissionByAssignmentAndStudent(Long assignmentId, Long studentId);
}
