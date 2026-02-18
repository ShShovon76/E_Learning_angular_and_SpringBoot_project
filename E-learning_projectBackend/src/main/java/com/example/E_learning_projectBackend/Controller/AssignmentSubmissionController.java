package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.AssignmentSubmissionCreateDTO;
import com.example.E_learning_projectBackend.dto.AssignmentSubmissionDTO;
import com.example.E_learning_projectBackend.dto.GradeSubmissionDTO;
import com.example.E_learning_projectBackend.service.AssignmentSubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignment-submissions")
@RequiredArgsConstructor
public class AssignmentSubmissionController {

    private final AssignmentSubmissionService assignmentSubmissionService;

    @GetMapping("/assignment/{assignmentId}")
    public ResponseEntity<List<AssignmentSubmissionDTO>> getSubmissionsByAssignment(@PathVariable Long assignmentId) {
        List<AssignmentSubmissionDTO> submissions = assignmentSubmissionService.getSubmissionsByAssignment(assignmentId);
        return ResponseEntity.ok(submissions);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AssignmentSubmissionDTO>> getSubmissionsByStudent(@PathVariable Long studentId) {
        List<AssignmentSubmissionDTO> submissions = assignmentSubmissionService.getSubmissionsByStudent(studentId);
        return ResponseEntity.ok(submissions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentSubmissionDTO> getSubmissionById(@PathVariable Long id) {
        AssignmentSubmissionDTO submission = assignmentSubmissionService.getSubmissionById(id);
        return ResponseEntity.ok(submission);
    }

    @GetMapping
    public ResponseEntity<AssignmentSubmissionDTO> getSubmissionByAssignmentAndStudent(
            @RequestParam Long assignmentId,
            @RequestParam Long studentId) {
        AssignmentSubmissionDTO submission = assignmentSubmissionService.getSubmissionByAssignmentAndStudent(assignmentId, studentId);
        return ResponseEntity.ok(submission);
    }

    @PostMapping
    public ResponseEntity<AssignmentSubmissionDTO> submitAssignment(@RequestBody AssignmentSubmissionCreateDTO submissionCreateDTO) {
        AssignmentSubmissionDTO submission = assignmentSubmissionService.submitAssignment(submissionCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(submission);
    }

    @PutMapping("/{id}/grade")
    public ResponseEntity<AssignmentSubmissionDTO> gradeSubmission(
            @PathVariable Long id,
            @RequestBody GradeSubmissionDTO gradeDTO) {
        AssignmentSubmissionDTO gradedSubmission = assignmentSubmissionService.gradeSubmission(id, gradeDTO);
        return ResponseEntity.ok(gradedSubmission);
    }
}