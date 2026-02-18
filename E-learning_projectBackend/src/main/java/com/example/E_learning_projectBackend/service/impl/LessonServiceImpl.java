package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.LessonDTO;
import com.example.E_learning_projectBackend.dto.LessonRequestDTO;
import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.entity.eLessons;
import com.example.E_learning_projectBackend.repository.LessonRepository;
import com.example.E_learning_projectBackend.service.CourseService;
import com.example.E_learning_projectBackend.service.LessonService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final CourseService courseService;
    private final ModelMapper modelMapper;

    @Override
    public LessonDTO createLesson(LessonRequestDTO lessonRequestDTO) {
        Course course = courseService.getCourseEntityById(lessonRequestDTO.getCourseId());

        eLessons eLessons = modelMapper.map(lessonRequestDTO, eLessons.class);
        eLessons.setCourse(course);

        // Set default values
        if (eLessons.getIsFree() == null) {
            eLessons.setIsFree(false);
        }

        eLessons savedELessons = lessonRepository.save(eLessons);
        return modelMapper.map(savedELessons, LessonDTO.class);
    }

    @Override
    public List<LessonDTO> getAllLessons() {
        return lessonRepository.findAll()
                .stream()
                .map(lesson -> modelMapper.map(lesson, LessonDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public LessonDTO getLessonById(Long id) {
        eLessons eLessons = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + id));
        return modelMapper.map(eLessons, LessonDTO.class);
    }

    @Override
    public LessonDTO updateLesson(Long id, LessonRequestDTO lessonRequestDTO) {
        eLessons existingELessons = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + id));

        // Update only non-null fields
        if (lessonRequestDTO.getTitle() != null) {
            existingELessons.setTitles(lessonRequestDTO.getTitle());
        }
        if (lessonRequestDTO.getDescription() != null) {
            existingELessons.setDescription(lessonRequestDTO.getDescription());
        }
        if (lessonRequestDTO.getType() != null) {
            existingELessons.setTypes(lessonRequestDTO.getType());
        }
        if (lessonRequestDTO.getDuration() != null) {
            existingELessons.setDuration(lessonRequestDTO.getDuration());
        }
        if (lessonRequestDTO.getVideoUrl() != null) {
            existingELessons.setVideoUrl(lessonRequestDTO.getVideoUrl());
        }
        if (lessonRequestDTO.getContent() != null) {
            existingELessons.setContent(lessonRequestDTO.getContent());
        }
        if (lessonRequestDTO.getOrder() != null) {
            existingELessons.setOrder(lessonRequestDTO.getOrder());
        }
        if (lessonRequestDTO.getIsFree() != null) {
            existingELessons.setIsFree(lessonRequestDTO.getIsFree());
        }

        // Update course if changed
        if (lessonRequestDTO.getCourseId() != null &&
                !existingELessons.getCourse().getId().equals(lessonRequestDTO.getCourseId())) {
            Course newCourse = courseService.getCourseEntityById(lessonRequestDTO.getCourseId());
            existingELessons.setCourse(newCourse);
        }

        eLessons updatedELessons = lessonRepository.save(existingELessons);
        return modelMapper.map(updatedELessons, LessonDTO.class);
    }

    @Override
    public void deleteLesson(Long id) {
        eLessons eLessons = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + id));
        lessonRepository.delete(eLessons);
    }

    @Override
    public List<LessonDTO> getLessonsByCourse(Long courseId) {
        return lessonRepository.findByCourseIdOrderByOrderAsc(courseId)
                .stream()
                .map(lesson -> modelMapper.map(lesson, LessonDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void reorderLessons(Long courseId, List<Long> lessonIdsInOrder) {
        for (int i = 0; i < lessonIdsInOrder.size(); i++) {

            final Long lessonId = lessonIdsInOrder.get(i);  // <-- final variable

            eLessons eLessons = lessonRepository.findById(lessonId)
                    .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + lessonId));

            eLessons.setOrder(i + 1);
            lessonRepository.save(eLessons);
        }
    }

    @Override
    public eLessons getLessonEntityById(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found with id: " + id));
    }
}