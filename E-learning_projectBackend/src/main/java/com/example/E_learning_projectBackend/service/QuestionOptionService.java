package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.QuestionOptionDTO;
import com.example.E_learning_projectBackend.dto.QuestionOptionRequestDTO;

import java.util.List;

public interface QuestionOptionService {
    QuestionOptionDTO createOption(QuestionOptionRequestDTO optionRequestDTO, Long questionId);
    List<QuestionOptionDTO> getOptionsByQuestion(Long questionId);
    QuestionOptionDTO updateOption(Long id, QuestionOptionRequestDTO optionRequestDTO);
    void deleteOption(Long id);
    void deleteOptionsByQuestion(Long questionId);
}
