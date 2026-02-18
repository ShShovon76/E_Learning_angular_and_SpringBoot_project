package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.QuizAttemptCreateDTO;
import com.example.E_learning_projectBackend.dto.QuizAttemptDTO;
import com.example.E_learning_projectBackend.entity.QuizAttempt;

import java.util.List;

public interface QuizAttemptService {
    QuizAttemptDTO startAttempt(QuizAttemptCreateDTO attemptCreateDTO);
    QuizAttemptDTO submitAttempt(Long attemptId);
    QuizAttemptDTO getAttemptById(Long id);
    List<QuizAttemptDTO> getAttemptsByQuiz(Long quizId);
    List<QuizAttemptDTO> getAttemptsByStudent(Long studentId);
    List<QuizAttemptDTO> getAttemptsByQuizAndStudent(Long quizId, Long studentId);
    QuizAttemptDTO updateAttemptScore(Long attemptId, Double score);
    Integer getNextAttemptNumber(Long quizId, Long studentId);
    boolean canAttemptQuiz(Long quizId, Long studentId);
    QuizAttempt getQuizAttemptEntityById(Long id);
}
