package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.AssignmentDTO;
import com.example.E_learning_projectBackend.dto.AssignmentRequestDTO;
import com.example.E_learning_projectBackend.entity.Assignment;

import java.util.List;

public interface AssignmentService {
    AssignmentDTO createAssignment(AssignmentRequestDTO assignmentRequestDTO);
    AssignmentDTO getAssignmentById(Long id);
    List<AssignmentDTO> getAssignmentsByCourse(Long courseId);
    AssignmentDTO updateAssignment(Long id, AssignmentRequestDTO assignmentRequestDTO);
    void deleteAssignment(Long id);
    List<AssignmentDTO> getAssignmentsByInstructor(Long instructorId);
    Assignment getAssignmentEntityById(Long id);
}
