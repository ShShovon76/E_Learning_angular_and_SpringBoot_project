package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    List<Answer> findByQuizAttemptId(Long quizAttemptId);

    List<Answer> findByQuestionId(Long questionId);

    List<Answer> findByQuizAttemptIdAndQuestionId(Long quizAttemptId, Long questionId);

    void deleteByQuizAttemptId(Long quizAttemptId);
}