package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.AssignmentDTO;
import com.example.E_learning_projectBackend.dto.AssignmentRequestDTO;
import com.example.E_learning_projectBackend.entity.Assignment;
import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.repository.AssignmentRepository;
import com.example.E_learning_projectBackend.repository.CourseRepository;
import com.example.E_learning_projectBackend.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    @Override
    public AssignmentDTO createAssignment(AssignmentRequestDTO assignmentRequestDTO) {
        Course course = courseRepository.findById(assignmentRequestDTO.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + assignmentRequestDTO.getCourseId()));

        Assignment assignment = modelMapper.map(assignmentRequestDTO, Assignment.class);
        assignment.setCourse(course);

        Assignment savedAssignment = assignmentRepository.save(assignment);
        return modelMapper.map(savedAssignment, AssignmentDTO.class);
    }

    @Override
    public AssignmentDTO getAssignmentById(Long id) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + id));
        return modelMapper.map(assignment, AssignmentDTO.class);
    }

    @Override
    public List<AssignmentDTO> getAssignmentsByCourse(Long courseId) {
        return assignmentRepository.findByCourseId(courseId)
                .stream()
                .map(assignment -> modelMapper.map(assignment, AssignmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public AssignmentDTO updateAssignment(Long id, AssignmentRequestDTO assignmentRequestDTO) {
        Assignment existingAssignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + id));

        if (assignmentRequestDTO.getTitle() != null) {
            existingAssignment.setTitle(assignmentRequestDTO.getTitle());
        }
        if (assignmentRequestDTO.getDescription() != null) {
            existingAssignment.setDescription(assignmentRequestDTO.getDescription());
        }
        if (assignmentRequestDTO.getDueDate() != null) {
            existingAssignment.setDueDate(assignmentRequestDTO.getDueDate());
        }
        if (assignmentRequestDTO.getMaxPoints() != null) {
            existingAssignment.setMaxPoints(assignmentRequestDTO.getMaxPoints());
        }
        if (assignmentRequestDTO.getSubmissionType() != null) {
            existingAssignment.setSubmissionType(assignmentRequestDTO.getSubmissionType());
        }

        if (assignmentRequestDTO.getCourseId() != null &&
                !existingAssignment.getCourse().getId().equals(assignmentRequestDTO.getCourseId())) {
            Course newCourse = courseRepository.findById(assignmentRequestDTO.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found with id: " + assignmentRequestDTO.getCourseId()));
            existingAssignment.setCourse(newCourse);
        }

        Assignment updatedAssignment = assignmentRepository.save(existingAssignment);
        return modelMapper.map(updatedAssignment, AssignmentDTO.class);
    }

    @Override
    public void deleteAssignment(Long id) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + id));
        assignmentRepository.delete(assignment);
    }

    @Override
    public List<AssignmentDTO> getAssignmentsByInstructor(Long instructorId) {
        return assignmentRepository.findByInstructorId(instructorId)
                .stream()
                .map(assignment -> modelMapper.map(assignment, AssignmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public Assignment getAssignmentEntityById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found with id: " + id));
    }
}
