package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.QuizAttemptCreateDTO;
import com.example.E_learning_projectBackend.dto.QuizAttemptDTO;
import com.example.E_learning_projectBackend.entity.Quiz;
import com.example.E_learning_projectBackend.entity.QuizAttempt;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.enums.AttemptStatus;
import com.example.E_learning_projectBackend.repository.QuizAttemptRepository;
import com.example.E_learning_projectBackend.repository.QuizRepository;
import com.example.E_learning_projectBackend.service.QuizAttemptService;
import com.example.E_learning_projectBackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizAttemptServiceImpl implements QuizAttemptService {

    private final QuizAttemptRepository quizAttemptRepository;
    private final QuizRepository quizRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Override
    public QuizAttemptDTO startAttempt(QuizAttemptCreateDTO attemptCreateDTO) {
        Quiz quiz = quizRepository.findById(attemptCreateDTO.getQuizId())
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + attemptCreateDTO.getQuizId()));

        User student = userService.getEntityById(attemptCreateDTO.getStudentId());

        if (!canAttemptQuiz(attemptCreateDTO.getQuizId(), attemptCreateDTO.getStudentId())) {
            throw new RuntimeException("Maximum attempts reached for this quiz");
        }

        Integer attemptNumber = getNextAttemptNumber(attemptCreateDTO.getQuizId(), attemptCreateDTO.getStudentId());

        QuizAttempt attempt = QuizAttempt.builder()
                .quiz(quiz)
                .student(student)
                .attemptNumber(attemptNumber)
                .startedAt(LocalDateTime.now())
                .status(AttemptStatus.IN_PROGRESS)
                .score(0.0)
                .timeSpent(0)
                .build();

        QuizAttempt savedAttempt = quizAttemptRepository.save(attempt);
        return modelMapper.map(savedAttempt, QuizAttemptDTO.class);
    }

    @Override
    public QuizAttemptDTO submitAttempt(Long attemptId) {
        QuizAttempt attempt = quizAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new RuntimeException("Quiz attempt not found with id: " + attemptId));

        attempt.setStatus(AttemptStatus.SUBMITTED);
        attempt.setSubmittedAt(LocalDateTime.now());

        // Calculate score based on answers (you'll need to implement this)
        // double score = calculateScore(attempt);
        // attempt.setScore(score);

        QuizAttempt submittedAttempt = quizAttemptRepository.save(attempt);
        return modelMapper.map(submittedAttempt, QuizAttemptDTO.class);
    }

    @Override
    public QuizAttemptDTO getAttemptById(Long id) {
        QuizAttempt attempt = quizAttemptRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz attempt not found with id: " + id));
        return modelMapper.map(attempt, QuizAttemptDTO.class);
    }

    @Override
    public List<QuizAttemptDTO> getAttemptsByQuiz(Long quizId) {
        return quizAttemptRepository.findByQuizId(quizId)
                .stream()
                .map(attempt -> modelMapper.map(attempt, QuizAttemptDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<QuizAttemptDTO> getAttemptsByStudent(Long studentId) {
        return quizAttemptRepository.findByStudentId(studentId)
                .stream()
                .map(attempt -> modelMapper.map(attempt, QuizAttemptDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<QuizAttemptDTO> getAttemptsByQuizAndStudent(Long quizId, Long studentId) {
        return quizAttemptRepository.findByQuizIdAndStudentId(quizId, studentId)
                .stream()
                .map(attempt -> modelMapper.map(attempt, QuizAttemptDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public QuizAttemptDTO updateAttemptScore(Long attemptId, Double score) {
        QuizAttempt attempt = quizAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new RuntimeException("Quiz attempt not found with id: " + attemptId));

        attempt.setScore(score);
        attempt.setStatus(AttemptStatus.GRADED);

        QuizAttempt updatedAttempt = quizAttemptRepository.save(attempt);
        return modelMapper.map(updatedAttempt, QuizAttemptDTO.class);
    }

    @Override
    public Integer getNextAttemptNumber(Long quizId, Long studentId) {
        Integer maxAttempt = quizAttemptRepository.findMaxAttemptNumberByQuizAndStudent(quizId, studentId);
        return maxAttempt == null ? 1 : maxAttempt + 1;
    }

    @Override
    public boolean canAttemptQuiz(Long quizId, Long studentId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + quizId));

        Long attemptCount = quizAttemptRepository.countAttemptsByQuizAndStudent(quizId, studentId);
        return attemptCount < quiz.getMaxAttempts();
    }

    @Override
    public QuizAttempt getQuizAttemptEntityById(Long id) {
        return quizAttemptRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz attempt not found with id: " + id));
    }
}
