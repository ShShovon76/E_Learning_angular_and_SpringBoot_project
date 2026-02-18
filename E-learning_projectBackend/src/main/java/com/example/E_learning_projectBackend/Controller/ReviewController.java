package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.ReviewDTO;
import com.example.E_learning_projectBackend.dto.ReviewRequestDTO;
import com.example.E_learning_projectBackend.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByCourse(@PathVariable Long courseId) {
        List<ReviewDTO> reviews = reviewService.getReviewsByCourse(courseId);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByStudent(@PathVariable Long studentId) {
        List<ReviewDTO> reviews = reviewService.getReviewsByStudent(studentId);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewDTO> getReviewById(@PathVariable Long id) {
        ReviewDTO review = reviewService.getReviewById(id);
        return ResponseEntity.ok(review);
    }

    @GetMapping("/course/{courseId}/average-rating")
    public ResponseEntity<Double> getAverageRatingByCourse(@PathVariable Long courseId) {
        Double averageRating = reviewService.getAverageRatingByCourse(courseId);
        return ResponseEntity.ok(averageRating);
    }

    @PostMapping("/student/{studentId}")
    public ResponseEntity<ReviewDTO> createReview(
            @RequestBody ReviewRequestDTO reviewRequestDTO,
            @PathVariable Long studentId) {
        ReviewDTO createdReview = reviewService.createReview(reviewRequestDTO, studentId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReview);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewDTO> updateReview(
            @PathVariable Long id,
            @RequestBody ReviewRequestDTO reviewRequestDTO) {
        ReviewDTO updatedReview = reviewService.updateReview(id, reviewRequestDTO);
        return ResponseEntity.ok(updatedReview);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> hasStudentReviewedCourse(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {
        boolean hasReviewed = reviewService.hasStudentReviewedCourse(studentId, courseId);
        return ResponseEntity.ok(hasReviewed);
    }
}