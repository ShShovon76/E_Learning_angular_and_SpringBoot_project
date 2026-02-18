package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.QuestionDTO;
import com.example.E_learning_projectBackend.dto.QuestionRequestDTO;
import com.example.E_learning_projectBackend.entity.Question;

import java.util.List;

public interface QuestionService {
    QuestionDTO createQuestion(QuestionRequestDTO questionRequestDTO, Long quizId);
    QuestionDTO getQuestionById(Long id);
    List<QuestionDTO> getQuestionsByQuiz(Long quizId);
    QuestionDTO updateQuestion(Long id, QuestionRequestDTO questionRequestDTO);
    void deleteQuestion(Long id);
    void deleteQuestionsByQuiz(Long quizId);
    Question getQuestionEntityById(Long id);
}
