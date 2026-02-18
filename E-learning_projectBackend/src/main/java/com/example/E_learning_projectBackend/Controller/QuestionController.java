package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.QuestionDTO;
import com.example.E_learning_projectBackend.dto.QuestionRequestDTO;
import com.example.E_learning_projectBackend.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<QuestionDTO>> getQuestionsByQuiz(@PathVariable Long quizId) {
        List<QuestionDTO> questions = questionService.getQuestionsByQuiz(quizId);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionDTO> getQuestionById(@PathVariable Long id) {
        QuestionDTO question = questionService.getQuestionById(id);
        return ResponseEntity.ok(question);
    }

    @PostMapping("/quiz/{quizId}")
    public ResponseEntity<QuestionDTO> createQuestion(
            @RequestBody QuestionRequestDTO questionRequestDTO,
            @PathVariable Long quizId) {
        QuestionDTO createdQuestion = questionService.createQuestion(questionRequestDTO, quizId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdQuestion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionDTO> updateQuestion(
            @PathVariable Long id,
            @RequestBody QuestionRequestDTO questionRequestDTO) {
        QuestionDTO updatedQuestion = questionService.updateQuestion(id, questionRequestDTO);
        return ResponseEntity.ok(updatedQuestion);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/quiz/{quizId}")
    public ResponseEntity<Void> deleteQuestionsByQuiz(@PathVariable Long quizId) {
        questionService.deleteQuestionsByQuiz(quizId);
        return ResponseEntity.noContent().build();
    }
}