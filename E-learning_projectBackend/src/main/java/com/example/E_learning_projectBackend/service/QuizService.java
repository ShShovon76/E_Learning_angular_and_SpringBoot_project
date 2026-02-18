package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.QuizDTO;
import com.example.E_learning_projectBackend.dto.QuizRequestDTO;
import com.example.E_learning_projectBackend.entity.Quiz;

import java.util.List;

public interface QuizService {
    QuizDTO createQuiz(QuizRequestDTO quizRequestDTO);
    QuizDTO getQuizById(Long id);
    List<QuizDTO> getQuizzesByCourse(Long courseId);
    List<QuizDTO> getQuizzesByLesson(Long lessonId);
    QuizDTO updateQuiz(Long id, QuizRequestDTO quizRequestDTO);
    void deleteQuiz(Long id);
    QuizDTO publishQuiz(Long id);
    QuizDTO unpublishQuiz(Long id);
    List<QuizDTO> getPublishedQuizzes();
    Quiz getQuizEntityById(Long id);
}
