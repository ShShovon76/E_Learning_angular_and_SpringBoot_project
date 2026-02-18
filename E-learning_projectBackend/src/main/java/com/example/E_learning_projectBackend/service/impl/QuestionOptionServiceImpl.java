package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.QuestionOptionDTO;
import com.example.E_learning_projectBackend.dto.QuestionOptionRequestDTO;
import com.example.E_learning_projectBackend.entity.Question;
import com.example.E_learning_projectBackend.entity.QuestionOption;
import com.example.E_learning_projectBackend.repository.QuestionOptionRepository;
import com.example.E_learning_projectBackend.repository.QuestionRepository;
import com.example.E_learning_projectBackend.service.QuestionOptionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionOptionServiceImpl implements QuestionOptionService {

    private final QuestionOptionRepository questionOptionRepository;
    private final QuestionRepository questionRepository;
    private final ModelMapper modelMapper;

    @Override
    public QuestionOptionDTO createOption(QuestionOptionRequestDTO optionRequestDTO, Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + questionId));

        QuestionOption option = modelMapper.map(optionRequestDTO, QuestionOption.class);
        option.setQuestions(question);

        QuestionOption savedOption = questionOptionRepository.save(option);
        return modelMapper.map(savedOption, QuestionOptionDTO.class);
    }

    @Override
    public List<QuestionOptionDTO> getOptionsByQuestion(Long questionId) {
        return questionOptionRepository.findByQuestionIdOrderByOrderAsc(questionId)
                .stream()
                .map(option -> modelMapper.map(option, QuestionOptionDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public QuestionOptionDTO updateOption(Long id, QuestionOptionRequestDTO optionRequestDTO) {
        QuestionOption existingOption = questionOptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question option not found with id: " + id));

        if (optionRequestDTO.getOptionText() != null) {
            existingOption.setOptionText(optionRequestDTO.getOptionText());
        }
        if (optionRequestDTO.getIsCorrect() != null) {
            existingOption.setIsCorrect(optionRequestDTO.getIsCorrect());
        }
        if (optionRequestDTO.getOrder() != null) {
            existingOption.setOrders(optionRequestDTO.getOrder());
        }

        QuestionOption updatedOption = questionOptionRepository.save(existingOption);
        return modelMapper.map(updatedOption, QuestionOptionDTO.class);
    }

    @Override
    public void deleteOption(Long id) {
        QuestionOption option = questionOptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question option not found with id: " + id));
        questionOptionRepository.delete(option);
    }

    @Override
    public void deleteOptionsByQuestion(Long questionId) {
        questionOptionRepository.deleteByQuestionId(questionId);
    }
}