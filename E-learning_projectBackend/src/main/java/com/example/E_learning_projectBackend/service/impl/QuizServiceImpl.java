package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.QuizDTO;
import com.example.E_learning_projectBackend.dto.QuizRequestDTO;
import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.entity.Quiz;
import com.example.E_learning_projectBackend.repository.CourseRepository;
import com.example.E_learning_projectBackend.repository.QuizRepository;
import com.example.E_learning_projectBackend.service.CourseService;
import com.example.E_learning_projectBackend.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements QuizService {

    private final QuizRepository quizRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    @Override
    public QuizDTO createQuiz(QuizRequestDTO quizRequestDTO) {
        Course course = courseRepository.findById(quizRequestDTO.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + quizRequestDTO.getCourseId()));

        Quiz quiz = modelMapper.map(quizRequestDTO, Quiz.class);
        quiz.setCourse(course);
        quiz.setIsPublished(false);

        Quiz savedQuiz = quizRepository.save(quiz);
        return modelMapper.map(savedQuiz, QuizDTO.class);
    }

    @Override
    public QuizDTO getQuizById(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
        return modelMapper.map(quiz, QuizDTO.class);
    }

    @Override
    public List<QuizDTO> getQuizzesByCourse(Long courseId) {
        return quizRepository.findByCourseId(courseId)
                .stream()
                .map(quiz -> modelMapper.map(quiz, QuizDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<QuizDTO> getQuizzesByLesson(Long lessonId) {
        return quizRepository.findByLessonId(lessonId)
                .stream()
                .map(quiz -> modelMapper.map(quiz, QuizDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public QuizDTO updateQuiz(Long id, QuizRequestDTO quizRequestDTO) {
        Quiz existingQuiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));

        if (quizRequestDTO.getTitle() != null) {
            existingQuiz.setTitle(quizRequestDTO.getTitle());
        }
        if (quizRequestDTO.getDescription() != null) {
            existingQuiz.setDescription(quizRequestDTO.getDescription());
        }
        if (quizRequestDTO.getTimeLimit() != null) {
            existingQuiz.setTimeLimit(quizRequestDTO.getTimeLimit());
        }
        if (quizRequestDTO.getMaxAttempts() != null) {
            existingQuiz.setMaxAttempts(quizRequestDTO.getMaxAttempts());
        }
        if (quizRequestDTO.getPassingScore() != null) {
            existingQuiz.setPassingScore(quizRequestDTO.getPassingScore());
        }

        if (quizRequestDTO.getCourseId() != null &&
                !existingQuiz.getCourse().getId().equals(quizRequestDTO.getCourseId())) {
            Course newCourse = courseRepository.findById(quizRequestDTO.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found with id: " + quizRequestDTO.getCourseId()));
            existingQuiz.setCourse(newCourse);
        }

        Quiz updatedQuiz = quizRepository.save(existingQuiz);
        return modelMapper.map(updatedQuiz, QuizDTO.class);
    }

    @Override
    public void deleteQuiz(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
        quizRepository.delete(quiz);
    }

    @Override
    public QuizDTO publishQuiz(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
        quiz.setIsPublished(true);
        Quiz publishedQuiz = quizRepository.save(quiz);
        return modelMapper.map(publishedQuiz, QuizDTO.class);
    }

    @Override
    public QuizDTO unpublishQuiz(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
        quiz.setIsPublished(false);
        Quiz unpublishedQuiz = quizRepository.save(quiz);
        return modelMapper.map(unpublishedQuiz, QuizDTO.class);
    }

    @Override
    public List<QuizDTO> getPublishedQuizzes() {
        return quizRepository.findByIsPublishedTrue()
                .stream()
                .map(quiz -> modelMapper.map(quiz, QuizDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public Quiz getQuizEntityById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
    }
}
