package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.AssignmentDTO;
import com.example.E_learning_projectBackend.dto.AssignmentRequestDTO;
import com.example.E_learning_projectBackend.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping
    public ResponseEntity<List<AssignmentDTO>> getAllAssignments() {
        List<AssignmentDTO> assignments = assignmentService.getAssignmentsByCourse(null);
        return ResponseEntity.ok(assignments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentDTO> getAssignmentById(@PathVariable Long id) {
        AssignmentDTO assignment = assignmentService.getAssignmentById(id);
        return ResponseEntity.ok(assignment);
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<AssignmentDTO>> getAssignmentsByCourse(@PathVariable Long courseId) {
        List<AssignmentDTO> assignments = assignmentService.getAssignmentsByCourse(courseId);
        return ResponseEntity.ok(assignments);
    }

    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<List<AssignmentDTO>> getAssignmentsByInstructor(@PathVariable Long instructorId) {
        List<AssignmentDTO> assignments = assignmentService.getAssignmentsByInstructor(instructorId);
        return ResponseEntity.ok(assignments);
    }

    @PostMapping
    public ResponseEntity<AssignmentDTO> createAssignment(@RequestBody AssignmentRequestDTO assignmentRequestDTO) {
        AssignmentDTO createdAssignment = assignmentService.createAssignment(assignmentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAssignment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssignmentDTO> updateAssignment(
            @PathVariable Long id,
            @RequestBody AssignmentRequestDTO assignmentRequestDTO) {
        AssignmentDTO updatedAssignment = assignmentService.updateAssignment(id, assignmentRequestDTO);
        return ResponseEntity.ok(updatedAssignment);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }
}