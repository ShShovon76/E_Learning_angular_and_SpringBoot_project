package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.QuizAttempt;
import com.example.E_learning_projectBackend.enums.AttemptStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {

    List<QuizAttempt> findByQuizId(Long quizId);

    List<QuizAttempt> findByStudentId(Long studentId);

    List<QuizAttempt> findByQuizIdAndStudentId(Long quizId, Long studentId);

    Optional<QuizAttempt> findByQuizIdAndStudentIdAndAttemptNumber(Long quizId, Long studentId, Integer attemptNumber);

    List<QuizAttempt> findByStatus(AttemptStatus status);

    @Query("SELECT qa FROM QuizAttempt qa WHERE qa.quiz.id = :quizId ORDER BY qa.score DESC")
    List<QuizAttempt> findTopScoresByQuizId(@Param("quizId") Long quizId);

    @Query("SELECT MAX(qa.attemptNumber) FROM QuizAttempt qa WHERE qa.quiz.id = :quizId AND qa.student.id = :studentId")
    Integer findMaxAttemptNumberByQuizAndStudent(@Param("quizId") Long quizId, @Param("studentId") Long studentId);

    @Query("SELECT COUNT(qa) FROM QuizAttempt qa WHERE qa.quiz.id = :quizId AND qa.student.id = :studentId")
    Long countAttemptsByQuizAndStudent(@Param("quizId") Long quizId, @Param("studentId") Long studentId);

    @Query("SELECT AVG(qa.score) FROM QuizAttempt qa WHERE qa.quiz.id = :quizId")
    Double findAverageScoreByQuizId(@Param("quizId") Long quizId);

    boolean existsByQuizIdAndStudentIdAndStatus(Long quizId, Long studentId, AttemptStatus status);
}
