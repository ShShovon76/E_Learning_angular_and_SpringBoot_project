package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.QuizDTO;
import com.example.E_learning_projectBackend.dto.QuizRequestDTO;
import com.example.E_learning_projectBackend.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @GetMapping
    public ResponseEntity<List<QuizDTO>> getAllQuizzes() {
        List<QuizDTO> quizzes = quizService.getPublishedQuizzes();
        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizDTO> getQuizById(@PathVariable Long id) {
        QuizDTO quiz = quizService.getQuizById(id);
        return ResponseEntity.ok(quiz);
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<QuizDTO>> getQuizzesByCourse(@PathVariable Long courseId) {
        List<QuizDTO> quizzes = quizService.getQuizzesByCourse(courseId);
        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/lesson/{lessonId}")
    public ResponseEntity<List<QuizDTO>> getQuizzesByLesson(@PathVariable Long lessonId) {
        List<QuizDTO> quizzes = quizService.getQuizzesByLesson(lessonId);
        return ResponseEntity.ok(quizzes);
    }

    @PostMapping
    public ResponseEntity<QuizDTO> createQuiz(@RequestBody QuizRequestDTO quizRequestDTO) {
        QuizDTO createdQuiz = quizService.createQuiz(quizRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdQuiz);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuizDTO> updateQuiz(
            @PathVariable Long id,
            @RequestBody QuizRequestDTO quizRequestDTO) {
        QuizDTO updatedQuiz = quizService.updateQuiz(id, quizRequestDTO);
        return ResponseEntity.ok(updatedQuiz);
    }

    @PutMapping("/{id}/publish")
    public ResponseEntity<QuizDTO> publishQuiz(@PathVariable Long id) {
        QuizDTO publishedQuiz = quizService.publishQuiz(id);
        return ResponseEntity.ok(publishedQuiz);
    }

    @PutMapping("/{id}/unpublish")
    public ResponseEntity<QuizDTO> unpublishQuiz(@PathVariable Long id) {
        QuizDTO unpublishedQuiz = quizService.unpublishQuiz(id);
        return ResponseEntity.ok(unpublishedQuiz);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return ResponseEntity.noContent().build();
    }
}
