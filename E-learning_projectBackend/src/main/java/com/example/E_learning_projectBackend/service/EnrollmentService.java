package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.EnrollmentDTO;

import java.util.List;

public interface EnrollmentService {
    EnrollmentDTO enrollStudent(Long studentId, Long courseId);
    List<EnrollmentDTO> getAllEnrollments();
    EnrollmentDTO getEnrollmentById(Long id);
    void unenrollStudent(Long enrollmentId);
    List<EnrollmentDTO> getEnrollmentsByStudent(Long studentId);
    List<EnrollmentDTO> getEnrollmentsByCourse(Long courseId);
    EnrollmentDTO updateProgress(Long enrollmentId, Long lessonId, boolean completed);
    boolean isStudentEnrolled(Long studentId, Long courseId);
    Integer getCourseProgress(Long enrollmentId);
}