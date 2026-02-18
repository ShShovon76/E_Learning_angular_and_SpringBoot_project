package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {

    List<Quiz> findByCourseId(Long courseId);

    List<Quiz> findByLessonId(Long lessonId);

    List<Quiz> findByIsPublishedTrue();

    List<Quiz> findByCourseIdAndIsPublishedTrue(Long courseId);

    @Query("SELECT q FROM Quiz q WHERE q.course.id = :courseId AND (q.isPublished = true OR q.course.instructor.id = :instructorId)")
    List<Quiz> findPublishedOrInstructorQuizzesByCourseId(@Param("courseId") Long courseId,
                                                          @Param("instructorId") Long instructorId);

    @Query("SELECT COUNT(q) FROM Quiz q WHERE q.course.id = :courseId")
    Long countByCourseId(@Param("courseId") Long courseId);

    boolean existsByTitleAndCourseId(String title, Long courseId);
}