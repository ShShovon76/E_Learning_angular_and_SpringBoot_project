package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.QuestionDTO;
import com.example.E_learning_projectBackend.dto.QuestionRequestDTO;
import com.example.E_learning_projectBackend.entity.Question;
import com.example.E_learning_projectBackend.entity.Quiz;
import com.example.E_learning_projectBackend.repository.QuestionRepository;
import com.example.E_learning_projectBackend.repository.QuizRepository;
import com.example.E_learning_projectBackend.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final QuizRepository quizRepository;
    private final ModelMapper modelMapper;

    @Override
    public QuestionDTO createQuestion(QuestionRequestDTO questionRequestDTO, Long quizId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + quizId));

        Question question = modelMapper.map(questionRequestDTO, Question.class);
        question.setQuiz(quiz);

        Question savedQuestion = questionRepository.save(question);
        return modelMapper.map(savedQuestion, QuestionDTO.class);
    }

    @Override
    public QuestionDTO getQuestionById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
        return modelMapper.map(question, QuestionDTO.class);
    }

    @Override
    public List<QuestionDTO> getQuestionsByQuiz(Long quizId) {
        return questionRepository.findByQuizIdOrderByOrderAsc(quizId)
                .stream()
                .map(question -> modelMapper.map(question, QuestionDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public QuestionDTO updateQuestion(Long id, QuestionRequestDTO questionRequestDTO) {
        Question existingQuestion = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));

        if (questionRequestDTO.getQuestionText() != null) {
            existingQuestion.setQuestionText(questionRequestDTO.getQuestionText());
        }
        if (questionRequestDTO.getType() != null) {
            existingQuestion.setType(questionRequestDTO.getType());
        }
        if (questionRequestDTO.getPoints() != null) {
            existingQuestion.setPoints(questionRequestDTO.getPoints());
        }
        if (questionRequestDTO.getOrder() != null) {
            existingQuestion.setOrders(questionRequestDTO.getOrder());
        }

        Question updatedQuestion = questionRepository.save(existingQuestion);
        return modelMapper.map(updatedQuestion, QuestionDTO.class);
    }

    @Override
    public void deleteQuestion(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
        questionRepository.delete(question);
    }

    @Override
    public void deleteQuestionsByQuiz(Long quizId) {
        questionRepository.deleteByQuizId(quizId);
    }

    @Override
    public Question getQuestionEntityById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }
}
