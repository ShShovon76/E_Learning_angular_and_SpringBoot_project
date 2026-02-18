package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByQuizId(Long quizId);

    List<Question> findByQuizIdOrderByOrderAsc(Long quizId);

    void deleteByQuizId(Long quizId);
}
