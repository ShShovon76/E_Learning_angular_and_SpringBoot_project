package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    Optional<Certificate> findByCertificateId(String certificateId);

    List<Certificate> findByStudentId(Long studentId);

    List<Certificate> findByCourseId(Long courseId);

    Optional<Certificate> findByStudentIdAndCourseId(Long studentId, Long courseId);

    @Query("SELECT c FROM Certificate c WHERE c.student.id = :studentId AND c.course.instructor.id = :instructorId")
    List<Certificate> findByStudentIdAndInstructorId(@Param("studentId") Long studentId,
                                                     @Param("instructorId") Long instructorId);

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}