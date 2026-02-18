package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.QuestionOptionDTO;
import com.example.E_learning_projectBackend.dto.QuestionOptionRequestDTO;
import com.example.E_learning_projectBackend.service.QuestionOptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/question-options")
@RequiredArgsConstructor
public class QuestionOptionController {

    private final QuestionOptionService questionOptionService;

    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<QuestionOptionDTO>> getOptionsByQuestion(@PathVariable Long questionId) {
        List<QuestionOptionDTO> options = questionOptionService.getOptionsByQuestion(questionId);
        return ResponseEntity.ok(options);
    }

    @PostMapping("/question/{questionId}")
    public ResponseEntity<QuestionOptionDTO> createOption(
            @RequestBody QuestionOptionRequestDTO optionRequestDTO,
            @PathVariable Long questionId) {
        QuestionOptionDTO createdOption = questionOptionService.createOption(optionRequestDTO, questionId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdOption);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionOptionDTO> updateOption(
            @PathVariable Long id,
            @RequestBody QuestionOptionRequestDTO optionRequestDTO) {
        QuestionOptionDTO updatedOption = questionOptionService.updateOption(id, optionRequestDTO);
        return ResponseEntity.ok(updatedOption);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOption(@PathVariable Long id) {
        questionOptionService.deleteOption(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/question/{questionId}")
    public ResponseEntity<Void> deleteOptionsByQuestion(@PathVariable Long questionId) {
        questionOptionService.deleteOptionsByQuestion(questionId);
        return ResponseEntity.noContent().build();
    }
}