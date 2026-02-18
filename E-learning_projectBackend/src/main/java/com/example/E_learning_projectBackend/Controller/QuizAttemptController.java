package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.QuizAttemptCreateDTO;
import com.example.E_learning_projectBackend.dto.QuizAttemptDTO;
import com.example.E_learning_projectBackend.service.QuizAttemptService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz-attempts")
@RequiredArgsConstructor
public class QuizAttemptController {

    private final QuizAttemptService quizAttemptService;

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<QuizAttemptDTO>> getAttemptsByQuiz(@PathVariable Long quizId) {
        List<QuizAttemptDTO> attempts = quizAttemptService.getAttemptsByQuiz(quizId);
        return ResponseEntity.ok(attempts);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<QuizAttemptDTO>> getAttemptsByStudent(@PathVariable Long studentId) {
        List<QuizAttemptDTO> attempts = quizAttemptService.getAttemptsByStudent(studentId);
        return ResponseEntity.ok(attempts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizAttemptDTO> getAttemptById(@PathVariable Long id) {
        QuizAttemptDTO attempt = quizAttemptService.getAttemptById(id);
        return ResponseEntity.ok(attempt);
    }

    @PostMapping
    public ResponseEntity<QuizAttemptDTO> startAttempt(@RequestBody QuizAttemptCreateDTO attemptCreateDTO) {
        QuizAttemptDTO attempt = quizAttemptService.startAttempt(attemptCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(attempt);
    }

    @PutMapping("/{id}/submit")
    public ResponseEntity<QuizAttemptDTO> submitAttempt(@PathVariable Long id) {
        QuizAttemptDTO submittedAttempt = quizAttemptService.submitAttempt(id);
        return ResponseEntity.ok(submittedAttempt);
    }

    @PutMapping("/{id}/score")
    public ResponseEntity<QuizAttemptDTO> updateAttemptScore(
            @PathVariable Long id,
            @RequestParam Double score) {
        QuizAttemptDTO updatedAttempt = quizAttemptService.updateAttemptScore(id, score);
        return ResponseEntity.ok(updatedAttempt);
    }

    @GetMapping("/check-attempt")
    public ResponseEntity<Boolean> canAttemptQuiz(
            @RequestParam Long quizId,
            @RequestParam Long studentId) {
        boolean canAttempt = quizAttemptService.canAttemptQuiz(quizId, studentId);
        return ResponseEntity.ok(canAttempt);
    }
}