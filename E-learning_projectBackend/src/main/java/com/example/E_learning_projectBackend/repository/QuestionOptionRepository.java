package com.example.E_learning_projectBackend.repository;

import com.example.E_learning_projectBackend.entity.QuestionOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionOptionRepository extends JpaRepository<QuestionOption, Long> {

    List<QuestionOption> findByQuestionId(Long questionId);

    List<QuestionOption> findByQuestionIdOrderByOrderAsc(Long questionId);

    List<QuestionOption> findByQuestionIdAndIsCorrectTrue(Long questionId);

    void deleteByQuestionId(Long questionId);
}