package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.LessonCompletion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LessonCompletionRepository extends JpaRepository<LessonCompletion, Long> {

    List<LessonCompletion> findByEnrollmentId(Long enrollmentId);

    List<LessonCompletion> findByStudentId(Long studentId);

    List<LessonCompletion> findByLessonId(Long lessonId);

    Optional<LessonCompletion> findByEnrollmentIdAndLessonId(Long enrollmentId, Long lessonId);

    @Query("SELECT COUNT(lc) FROM LessonCompletion lc WHERE lc.enrollment.id = :enrollmentId")
    Long countCompletedLessonsByEnrollment(@Param("enrollmentId") Long enrollmentId);

    @Query("SELECT lc.lesson.id FROM LessonCompletion lc WHERE lc.enrollment.id = :enrollmentId")
    List<Long> findCompletedLessonIdsByEnrollment(@Param("enrollmentId") Long enrollmentId);

    @Query("SELECT COUNT(lc) FROM LessonCompletion lc WHERE lc.lesson.course.id = :courseId AND lc.student.id = :studentId")
    Long countCompletedLessonsByCourseAndStudent(@Param("courseId") Long courseId,
                                                 @Param("studentId") Long studentId);

    boolean existsByEnrollmentIdAndLessonId(Long enrollmentId, Long lessonId);
}
