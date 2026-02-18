package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.AssignmentSubmissionCreateDTO;
import com.example.E_learning_projectBackend.dto.AssignmentSubmissionDTO;
import com.example.E_learning_projectBackend.dto.GradeSubmissionDTO;
import com.example.E_learning_projectBackend.entity.Assignment;
import com.example.E_learning_projectBackend.entity.AssignmentSubmission;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.enums.SubmissionStatus;
import com.example.E_learning_projectBackend.repository.AssignmentRepository;
import com.example.E_learning_projectBackend.repository.AssignmentSubmissionRepository;
import com.example.E_learning_projectBackend.service.AssignmentSubmissionService;
import com.example.E_learning_projectBackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssignmentSubmissionServiceImpl implements AssignmentSubmissionService {

    private final AssignmentSubmissionRepository assignmentSubmissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Override
    public AssignmentSubmissionDTO submitAssignment(AssignmentSubmissionCreateDTO submissionCreateDTO) {
        Assignment assignment = assignmentRepository.findById(submissionCreateDTO.getAssignmentId())
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + submissionCreateDTO.getAssignmentId()));

        User student = userService.getEntityById(submissionCreateDTO.getStudentId());

        // Check if already submitted
        assignmentSubmissionRepository.findByAssignmentIdAndStudentId(
                        submissionCreateDTO.getAssignmentId(), submissionCreateDTO.getStudentId())
                .ifPresent(submission -> {
                    throw new RuntimeException("Assignment already submitted");
                });

        AssignmentSubmission submission = AssignmentSubmission.builder()
                .assignment(assignment)
                .student(student)
                .submissionText(submissionCreateDTO.getSubmissionText())
                .submittedAt(LocalDateTime.now())
                .status(SubmissionStatus.SUBMITTED)
                .build();

        AssignmentSubmission savedSubmission = assignmentSubmissionRepository.save(submission);
        return modelMapper.map(savedSubmission, AssignmentSubmissionDTO.class);
    }

    @Override
    public AssignmentSubmissionDTO getSubmissionById(Long id) {
        AssignmentSubmission submission = assignmentSubmissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment submission not found with id: " + id));
        return modelMapper.map(submission, AssignmentSubmissionDTO.class);
    }

    @Override
    public List<AssignmentSubmissionDTO> getSubmissionsByAssignment(Long assignmentId) {
        return assignmentSubmissionRepository.findByAssignmentId(assignmentId)
                .stream()
                .map(submission -> modelMapper.map(submission, AssignmentSubmissionDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<AssignmentSubmissionDTO> getSubmissionsByStudent(Long studentId) {
        return assignmentSubmissionRepository.findByStudentId(studentId)
                .stream()
                .map(submission -> modelMapper.map(submission, AssignmentSubmissionDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public AssignmentSubmissionDTO gradeSubmission(Long submissionId, GradeSubmissionDTO gradeDTO) {
        AssignmentSubmission submission = assignmentSubmissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Assignment submission not found with id: " + submissionId));

        submission.setPoints(gradeDTO.getPoints());
        submission.setFeedback(gradeDTO.getFeedback());
        submission.setGradedAt(LocalDateTime.now());
        submission.setStatus(SubmissionStatus.GRADED);

        AssignmentSubmission gradedSubmission = assignmentSubmissionRepository.save(submission);
        return modelMapper.map(gradedSubmission, AssignmentSubmissionDTO.class);
    }

    @Override
    public AssignmentSubmissionDTO getSubmissionByAssignmentAndStudent(Long assignmentId, Long studentId) {
        AssignmentSubmission submission = assignmentSubmissionRepository.findByAssignmentIdAndStudentId(assignmentId, studentId)
                .orElseThrow(() -> new RuntimeException("Assignment submission not found"));
        return modelMapper.map(submission, AssignmentSubmissionDTO.class);
    }
}
