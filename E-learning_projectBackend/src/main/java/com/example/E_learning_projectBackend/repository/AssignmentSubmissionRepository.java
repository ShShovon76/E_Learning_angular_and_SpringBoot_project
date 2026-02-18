package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.AssignmentSubmission;
import com.example.E_learning_projectBackend.enums.SubmissionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssignmentSubmissionRepository extends JpaRepository<AssignmentSubmission, Long> {

    List<AssignmentSubmission> findByAssignmentId(Long assignmentId);

    List<AssignmentSubmission> findByStudentId(Long studentId);

    Optional<AssignmentSubmission> findByAssignmentIdAndStudentId(Long assignmentId, Long studentId);

    List<AssignmentSubmission> findByStatus(SubmissionStatus status);

    @Query("SELECT s FROM AssignmentSubmission s WHERE s.assignment.course.instructor.id = :instructorId")
    List<AssignmentSubmission> findByInstructorId(@Param("instructorId") Long instructorId);

    @Query("SELECT COUNT(s) FROM AssignmentSubmission s WHERE s.assignment.id = :assignmentId")
    Long countByAssignmentId(@Param("assignmentId") Long assignmentId);

    @Query("SELECT COUNT(s) FROM AssignmentSubmission s WHERE s.assignment.id = :assignmentId AND s.status = 'SUBMITTED'")
    Long countSubmittedByAssignmentId(@Param("assignmentId") Long assignmentId);

    boolean existsByAssignmentIdAndStudentId(Long assignmentId, Long studentId);
}