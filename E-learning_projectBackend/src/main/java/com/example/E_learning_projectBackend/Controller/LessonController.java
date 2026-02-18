package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.LessonDTO;
import com.example.E_learning_projectBackend.dto.LessonRequestDTO;
import com.example.E_learning_projectBackend.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    @GetMapping
    public ResponseEntity<List<LessonDTO>> getAllLessons() {
        List<LessonDTO> lessons = lessonService.getAllLessons();
        return ResponseEntity.ok(lessons);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LessonDTO> getLessonById(@PathVariable Long id) {
        LessonDTO lesson = lessonService.getLessonById(id);
        return ResponseEntity.ok(lesson);
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<LessonDTO>> getLessonsByCourse(@PathVariable Long courseId) {
        List<LessonDTO> lessons = lessonService.getLessonsByCourse(courseId);
        return ResponseEntity.ok(lessons);
    }

    @PostMapping
    public ResponseEntity<LessonDTO> createLesson(@RequestBody LessonRequestDTO lessonRequestDTO) {
        LessonDTO createdLesson = lessonService.createLesson(lessonRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLesson);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LessonDTO> updateLesson(
            @PathVariable Long id,
            @RequestBody LessonRequestDTO lessonRequestDTO) {
        LessonDTO updatedLesson = lessonService.updateLesson(id, lessonRequestDTO);
        return ResponseEntity.ok(updatedLesson);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLesson(@PathVariable Long id) {
        lessonService.deleteLesson(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/course/{courseId}/reorder")
    public ResponseEntity<Void> reorderLessons(
            @PathVariable Long courseId,
            @RequestBody List<Long> lessonIdsInOrder) {
        lessonService.reorderLessons(courseId, lessonIdsInOrder);
        return ResponseEntity.ok().build();
    }
}
