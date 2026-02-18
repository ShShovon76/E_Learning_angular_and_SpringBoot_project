package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.LessonDTO;
import com.example.E_learning_projectBackend.dto.LessonRequestDTO;
import com.example.E_learning_projectBackend.entity.eLessons;

import java.util.List;

public interface LessonService {
    LessonDTO createLesson(LessonRequestDTO lessonRequestDTO);
    List<LessonDTO> getAllLessons();
    LessonDTO getLessonById(Long id);
    LessonDTO updateLesson(Long id, LessonRequestDTO lessonRequestDTO);
    void deleteLesson(Long id);
    List<LessonDTO> getLessonsByCourse(Long courseId);
    void reorderLessons(Long courseId, List<Long> lessonIdsInOrder);
    eLessons getLessonEntityById(Long id);
}
